#!/usr/bin/env python3
"""Static contracts for DOT-2061 Java phase 2."""
import os
import subprocess
import tempfile
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


class CITriggerTests(unittest.TestCase):
    def test_only_development_ci_branches_defer_to_pr_checks(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        push, pr = ci.split("  pull_request:\n", 1)
        patterns = [line.strip()[3:-1] for line in push.splitlines()
                    if line.strip().startswith("- '")]
        self.assertEqual(patterns[-2:], ["!ci/*", "ci/readiness-control"])
        self.assertEqual(patterns[0], "**")
        self.assertIn("codegen/stl/**", patterns)
        self.assertEqual(pr.split("\n\n", 1)[0].split("branches-ignore:\n")[1].splitlines(),
                         ["      - 'stl-preview-head/**'", "      - 'stl-preview-base/**'"])


class JavaReleasePRGateTests(unittest.TestCase):
    def test_classifier_owns_every_full_ci_job(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        self.assertIn("name: classify production CI", ci)
        self.assertIn("classify_production_ci.py --event-path", ci)
        self.assertNotIn('>> "$GITHUB_OUTPUT"', ci)
        self.assertEqual(ci.count("needs: classify-production-ci"), 3)
        self.assertEqual(ci.count("needs: [classify-production-ci, test-shard]"), 1)
        self.assertEqual(
            ci.count("needs.classify-production-ci.outputs.run_full == 'true'"), 4
        )
        for test in (
            "test_release_pr_auto_merge.py",
            "test_release_pr_ci_gate.py",
            "test_classify_production_ci.py",
            "test_validate_next_provenance.py",
            "test_maven_publication_guard.py",
        ):
            self.assertIn(test, ci)
        self.assertIn("-Dorg.gradle.jvmargs=\"-Xmx12g", ci)
        self.assertIn("-Pkotlin.compiler.execution.strategy=in-process", ci)
        self.assertNotIn("-Dorg.gradle.jvmargs=\"-Xmx8g", ci)

    def test_all_shards_use_build_jvm_profile(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        shard = ci.split("  test-shard:\n", 1)[1].split("\n  test:\n", 1)[0]
        for task in ("test -x :telnyx-proguard-test:test", ":telnyx-proguard-test:testProGuard", ":telnyx-proguard-test:testR8"):
            self.assertIn("tasks: " + task + "\n", shard)
        self.assertIn("./gradlew ${{ matrix.tasks }}", shard)
        self.assertIn('-Dorg.gradle.jvmargs="-Xmx12g -XX:MaxMetaspaceSize=1g -Dfile.encoding=UTF-8"', shard)
        self.assertIn("-Pkotlin.compiler.execution.strategy=in-process", shard)

    def test_only_r8_samples_resources_and_preserves_gradle_status(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        shard = ci.split("  test-shard:\n", 1)[1].split("\n  test:\n", 1)[0]
        self.assertIn("timeout-minutes: 60\n", shard)
        script = shard.split("Run ${{ matrix.name }} tests", 1)[1].split("run: |\n", 1)[1]
        for name, status in (("r8", 19), ("r8", 0), ("sdk", 0), ("proguard", 0)):
            with self.subTest(name=name, status=status), tempfile.TemporaryDirectory() as tmp:
                task = shard.split(f"- name: {name}\n", 1)[1].split("tasks: ", 1)[1].splitlines()[0]
                shell = script.replace("${{ matrix.name }}", name).replace("${{ matrix.tasks }}", task)
                sampler = Path(tmp, "vmstat")
                sampler.write_text('#!/bin/sh\necho "sample $*"\nexec sleep 8\n')
                sampler.chmod(0o755)
                gradle = Path(tmp, "gradlew")
                gradle.write_text(
                    '#!/bin/bash\necho "gradle $*"\n'
                    'if [[ $1 == *testR8 ]]; then\n'
                    '  sleep 0.3\n'
                    'fi\n'
                    f'exit {status}\n'
                )
                gradle.chmod(0o755)
                # A leaked sampler holds the output pipe beyond this deadline.
                result = subprocess.run(
                    ["bash", "-e", "-c", shell], cwd=tmp, capture_output=True, text=True,
                    env={"PATH": tmp + os.pathsep + os.defpath}, timeout=5,
                )
                self.assertEqual(result.returncode, status, result.stderr)
                self.assertIn("gradle " + task, result.stdout)
                self.assertEqual("sample -w -t -y 30" in result.stdout, name == "r8")
                self.assertEqual("--console=plain" in result.stdout, name == "r8")

    def test_next_readiness_is_lightweight_and_fail_closed(self):
        workflow = (ROOT / ".github/workflows/next-readiness.yml").read_text(encoding="utf-8")
        self.assertIn("branches: [next]", workflow)
        self.assertIn("name: next-readiness", workflow)
        self.assertIn("validate_next_provenance.py", workflow)
        self.assertIn("--expected-next", workflow)
        self.assertIn("MERGE_TOKEN: ${{ secrets.SDK_WRITE_TOKEN }}", workflow)
        self.assertIn("persist-credentials: false", workflow)
        self.assertNotIn("./scripts/build", workflow)
        self.assertNotIn("./gradlew", workflow)

    def test_publication_workflow_verifies_exact_maven_inventory(self):
        workflow = (ROOT / ".github/workflows/publish-sonatype.yml").read_text(encoding="utf-8")
        guard = (ROOT / ".github/scripts/maven_publication_guard.py").read_text(encoding="utf-8")
        self.assertIn("maven_publication_guard.py preflight", workflow)
        self.assertIn("maven_publication_guard.py postflight", workflow)
        self.assertIn("Verify complete Maven Central publication", workflow)
        self.assertIn('MAVEN_BASE = "https://repo1.maven.org/maven2/com/telnyx/sdk"', guard)
        for module in ("telnyx", "telnyx-client-okhttp", "telnyx-core", "telnyx-lib", "telnyx-websocket"):
            self.assertIn(f'"{module}"', guard)

    def test_readiness_remains_trusted_dry_run(self):
        workflow = (ROOT / ".github/workflows/release-pr-readiness.yml").read_text(encoding="utf-8")
        self.assertIn("pull_request_target:", workflow)
        self.assertIn("default_branch || 'master'", workflow)
        self.assertIn("persist-credentials: false", workflow)
        self.assertIn("--expected-head", workflow)
        self.assertIn("--dry-run", workflow)
        self.assertNotIn("--merge", workflow)

    def test_release_please_does_not_dispatch_disabled_auto_merge(self):
        workflow = (ROOT / ".github/workflows/release-please.yml").read_text(encoding="utf-8")
        self.assertNotIn("release-pr-auto-merge.yml", workflow)
        self.assertNotIn("Dispatch exact-head release PR gate", workflow)


if __name__ == "__main__":
    unittest.main()
