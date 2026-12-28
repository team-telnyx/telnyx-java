#!/usr/bin/env python3
"""Fleet release-workflow hardening regression tests."""
from __future__ import annotations

import unittest
from pathlib import Path

from release_pr_auto_merge import GateError, GateConfig, require_version_only_change


class ReleaseWorkflowHardeningTests(unittest.TestCase):
    def test_mixed_manifests_allow_only_the_expected_version_field(self):
        cases: list[tuple[str, str, str, str]] = [
            ("toml-version", "version = \"4.179.0\"\ndependencies = [\"safe\"]\n", "version = \"4.178.0\"\ndependencies = [\"safe\"]\n", "4.179.0"),
            ("json-version", '{\n  "version": "7.20.0",\n  "dependencies": {}\n}\n', '{\n  "version": "7.19.0",\n  "dependencies": {}\n}\n', "7.20.0"),
            ("gradle-version", 'version = "6.92.0" // x-release-please-version\ndependencies {}\n', 'version = "6.91.0" // x-release-please-version\ndependencies {}\n', "6.92.0"),
        ]
        for kind, head, next_text, version in cases:
            with self.subTest(kind=kind):
                require_version_only_change(kind, head, next_text, version)
                with self.assertRaisesRegex(GateError, "changed outside its marked version field"):
                    require_version_only_change(kind, self._drift(kind, head), next_text, version)

    @staticmethod
    def _drift(kind: str, text: str) -> str:
        if kind == "toml-version":
            return text.replace("safe", "stale")
        if kind == "json-version":
            return text.replace('"dependencies": {}', '"dependencies": {"standardwebhooks": "^1.0.0"}')
        return text.replace("dependencies {}", 'dependencies { implementation("stale:dependency:1") }')

    def test_fleet_manifest_policy_is_fail_closed(self):
        expected: dict[str, tuple[dict[str, str], set[str]]] = {
            "team-telnyx/telnyx-python": ({"pyproject.toml": "toml-version"}, set()),
            "team-telnyx/telnyx-node": ({"package.json": "json-version"}, {"pnpm-lock.yaml"}),
            "team-telnyx/telnyx-java": ({"build.gradle.kts": "gradle-version"}, set()),
            "team-telnyx/telnyx-ruby": ({}, {"telnyx.gemspec"}),
            "team-telnyx/telnyx-php": ({}, {"composer.json", "composer.lock"}),
            "team-telnyx/telnyx-go": ({}, set()),
            "team-telnyx/telnyx-cli": ({}, set()),
        }
        for repository, (semantic, exact) in expected.items():
            with self.subTest(repository=repository):
                config = GateConfig.for_repository(repository)
                self.assertEqual(dict(config.version_only_files), semantic)
                for path in exact:
                    self.assertNotIn(path, config.release_files)

    def test_release_workflow_uses_verified_exact_tool_and_singleton_pr(self):
        workflow = Path(".github/workflows/release-please.yml").read_text()
        self.assertIn(".github/scripts/install_release_please.sh", workflow)
        self.assertNotIn("release-please@17\n", workflow)
        self.assertIn("expected exactly one open Release Please PR", workflow)
        self.assertIn('[ "$open_prs" -ne 1 ]', workflow)
        self.assertIn("Refusing to synchronize with $release_pr_count open Release Please PRs", workflow)
        self.assertNotIn('[ "$open_prs" -gt 0 ]', workflow)
        installer = Path(".github/scripts/install_release_please.sh").read_text()
        self.assertIn("17.11.2", installer)
        self.assertIn("we0+NgyHjvczxrilD6aujnRNuASd65Jem0dY5evevxSZvz8BnKnB/QRN3UzGA229fcV09lKCYbqeE9HgkXzGmA==", installer)
        self.assertIn("persist-credentials: false", workflow)
        self.assertIn("gh auth setup-git", workflow)
        self.assertIn("--force-with-lease", workflow)
        self.assertNotIn("git push --force origin", workflow)

    def test_release_doctor_does_not_receive_publishing_secrets(self):
        workflow = Path(".github/workflows/release-doctor.yml").read_text()
        script = Path("bin/check-release-environment").read_text()
        self.assertNotIn("secrets.", workflow)
        for secret_name in (
            "SONATYPE_USERNAME",
            "SONATYPE_PASSWORD",
            "GPG_SIGNING_KEY",
            "GPG_SIGNING_PASSWORD",
        ):
            self.assertNotIn(secret_name, workflow)
            self.assertNotIn(secret_name, script)

    def test_auto_merge_workflow_can_only_attest(self):
        workflow = Path(".github/workflows/release-pr-auto-merge.yml").read_text()
        self.assertIn("--dry-run", workflow)
        self.assertNotIn('DRY_RUN="false"', workflow)
        self.assertNotIn("INPUT_DRY_RUN", workflow)
        self.assertNotIn("Attest exact head and merge normally", workflow)

    def test_auto_merge_gate_rejects_fork_heads_before_the_job_starts(self):
        workflow = Path(".github/workflows/release-pr-auto-merge.yml").read_text()
        gate = workflow.split("\n  gate:\n", 1)[1].split("\n    runs-on:", 1)[0]
        self.assertIn(
            "github.event.pull_request.head.repo.full_name == github.repository",
            gate,
        )



class SingleHeadTests(unittest.TestCase):
    def test_only_local_planning(self):
        workflow = Path('.github/workflows/release-please.yml').read_text()
        self.assertTrue('manifest.buildPullRequests()' in workflow)
        self.assertNotIn('createPullRequests(', workflow)
        self.assertNotIn('insteadOf', workflow)
        self.assertEqual(workflow.count('git push origin'), 1)

    def test_invalid_pull_pages(self):
        import subprocess, textwrap
        workflow = Path('.github/workflows/release-please.yml').read_text()
        gate = textwrap.dedent(workflow.split('release_prs() {', 1)[1].split('prs=$(release_prs)', 1)[0])
        script = 'gh() { /bin/cat; }\nREPO=org/sdk BASE_BRANCH=main\nrelease_prs() {' + gate + 'release_prs'
        for pages in ('', '{}', '[{}]', '[null]', '[] {}', '[{"head":{"ref":"release-please--main"}}]'):
            with self.subTest(pages=pages):
                result = subprocess.run(['bash', '-eo', 'pipefail', '-c', script], input=pages,
                                        capture_output=True, text=True)
                self.assertNotEqual(result.returncode, 0)
        self.assertEqual(subprocess.check_output(['bash', '-ec', script], input='[]', text=True).strip(), '[]')

    def test_release_base_ancestry(self):
        import json, os, subprocess, tempfile, textwrap
        workflow = Path('.github/workflows/release-please.yml').read_text()
        gate = textwrap.dedent(workflow.split("REMOTE_SHA=''", 1)[1].split('git checkout -f --detach', 1)[0])
        with tempfile.TemporaryDirectory() as repo:
            def git(*args):
                return subprocess.check_output(['git', *args], cwd=repo, text=True).strip()
            git('init', '-q')
            tree = git('write-tree')
            def commit(label, *args):
                return git('-c', 'user.name=CI', '-c', 'user.email=ci@example.org',
                           'commit-tree', tree, '-m', label, *args)
            old = commit('old')
            current = commit('master', '-p', old)
            unrelated = commit('unrelated')
            for parent, valid in [(old, True), (current, True), (unrelated, False),
                                  (commit('sibling', '-p', old), False),
                                  ('0' * 40, False), ('master', False), (None, False)]:
                with self.subTest(parent=parent):
                    pr = dict(author='ankitTelnyx', id=253082483, repo='org/sdk', branch='release',
                              base='master', sha='a' * 40, parent=parent)
                    env = dict(os.environ, REPO='org/sdk', PR_BRANCH='release', BASE_BRANCH='master',
                               RELEASE_BASE=current, release_pr_count='1', prs=json.dumps([pr]))
                    result = subprocess.run(['bash', '-ec', gate + '\necho "$REMOTE_SHA"'],
                                            cwd=repo, env=env, text=True, capture_output=True)
                    self.assertEqual(result.returncode == 0, valid, result.stderr)
                    if valid:
                        self.assertEqual(result.stdout.strip(), pr['sha'])

    def test_create_refresh_stale(self):
        """Set RP_MODULES to the absolute node_modules from install_release_please.sh."""
        import os
        import json
        import shutil
        import subprocess
        import tempfile
        import textwrap

        workflow = Path('.github/workflows/release-please.yml').read_text()
        script = textwrap.dedent(workflow.split('id: release-pr', 1)[1].split('run: |\n', 1)[1].split('\n      - ', 1)[0])
        if not os.getenv('RP_MODULES'):
            self.skipTest('set RP_MODULES to replay the pinned library offline')
        self.assertTrue('manifest.buildPullRequests()' in script)
        with tempfile.TemporaryDirectory() as d:
            home = Path(d)
            repo = home / 'work'
            repo.mkdir()
            remote = home / 'bare'
            env = dict(PATH=d + os.pathsep + os.environ['PATH'], HOME=d, GIT_ALLOW_PROTOCOL='file',
                       NODE_PATH=os.environ['RP_MODULES'], NODE_OPTIONS=f'--require={home}/offline.cjs',
                       BASE_BRANCH='master', REPO='team-telnyx/telnyx-java', GH_TOKEN='offline')

            def git(*args):
                return subprocess.check_output(['git', *args], cwd=repo, env=env, text=True).strip()

            git('init', '-q', '--bare', str(remote))
            git('init', '-q', '-b', 'next')
            git('config', 'user.name', 'test')
            git('config', 'user.email', 'test@example.org')
            git('remote', 'add', 'origin', str(remote))
            for path in ['release-please-config.json', '.release-please-manifest.json', 'README.md',
                         'build.gradle.kts']:
                (repo / path).parent.mkdir(parents=True, exist_ok=True)
                shutil.copyfile(path, repo / path)
            shutil.copytree('.github/scripts', repo / '.github/scripts')
            (repo / 'CHANGELOG.md').write_text('# Changelog\n\n## previous\n')
            (repo / 'obsolete').touch()
            git('add', '.')
            git('commit', '-qm', 'chore: base')
            base = git('rev-parse', 'HEAD')
            git('push', '-q', 'origin', 'HEAD:refs/heads/master')
            (home / 'offline.cjs').write_text("""
global.Date = class extends Date {
  constructor(...args) { super(...(args.length ? args : [process.env.TEST_CLOCK])); }
};
require('net').Socket.prototype.connect = () => {throw Error('offline')};
require('release-please').GitHub.create = async options => ({
  repository: {...options, defaultBranch: process.env.BASE_BRANCH},
  async *releaseIterator() {}, async *pullRequestIterator() {}
});
""")
            for name, body in {'gh': """
case "$1 $2" in
 'api user') printf '%s' '{"login":"ankitTelnyx","id":253082483}' ;;
 'api --paginate') cat "$HOME/prs" ;;
 'auth setup-git') exit 0 ;;
 'api -X')
   if [ "$3" = PATCH ]; then
     tee "$HOME/payload" | jq -ej '.body' > "$HOME/body" || exit 98
     if [ -f "$HOME/interrupt" ]; then exit 75; fi
   fi
   printf '%s\\n' "$*" >> "$HOME/actions" ;;
 'pr create')
   args="$*"
   while [ "$1" != --body-file ]; do shift; done
   cp "$2" "$HOME/body" || exit 98
   if [ -f "$HOME/interrupt" ]; then exit 75; fi
   printf '%s\\n' "$args" >> "$HOME/actions" ;;
 *) exit 99 ;;
esac
""", 'hook': """
set -e
read -r old new branch
printf '%s %s %s\\n' "$old" "$new" "$branch" >> "$HOME/events"
if [ -f "$HOME/race" ]; then
  case $(cat "$HOME/race") in
    next) git update-ref refs/heads/next "$new^" ;;
    release) git update-ref "$branch" "$new^" ;;
    *) git update-ref "refs/heads/$(cat "$HOME/race")" "$new" ;;
  esac
fi
"""}.items():
                path = remote / 'hooks/post-receive' if name == 'hook' else home / name
                path.write_text('#!/bin/sh\n' + body + '\n')
                path.chmod(0o755)
            prs = []
            for index, action in enumerate(['create', 'edit', 'stale'], 1):
                git('checkout', '-qf', 'next')
                (repo / 'obsolete').unlink(missing_ok=True)
                (repo / 'generated').write_text(action)
                git('add', '-A')
                env.update(GIT_COMMITTER_DATE='2024-02-29T23:30:00-05:00', TEST_CLOCK='2030-01-01T23:59:59Z')
                git('commit', '-qm', 'feat: promote from staging ' + action)
                del env['GIT_COMMITTER_DATE']
                git('push', '-q', 'origin', 'next')
                (home / 'events').write_text('')
                noise = [dict(head=dict(ref='release-please--fork', repo=dict(full_name='fork/sdk')),
                              base=dict(ref=env['BASE_BRANCH'])),
                         dict(head=dict(ref='release-please--other', repo=dict(full_name=env['REPO'])),
                              base=dict(ref='other'))]
                (home / 'prs').write_text(json.dumps(noise + prs))
                env.update(GITHUB_SHA=git('rev-parse', 'HEAD'), RELEASE_AS=f'99.0.{index}')
                if action == 'stale':
                    git('--git-dir=' + str(remote), 'update-ref', ref, base)
                def replay() -> subprocess.CompletedProcess[str]:
                    git('checkout', '-qf', 'next')
                    return subprocess.run(['bash', '-c', script], cwd=repo, env=env, capture_output=True, text=True)

                if action == 'create':
                    bad = dict(noise[1], base=noise[0]['base'], user=dict(login='ankitTelnyx', id=1))
                    (home / 'prs').write_text(json.dumps([bad]))
                    denied = replay()
                    self.assertNotEqual(denied.returncode, 0)
                    self.assertIn('untrusted release writer', denied.stderr)
                    self.assertFalse((home / 'events').read_text())
                    (home / 'prs').write_text(json.dumps(noise))
                    for target in ('next', env['BASE_BRANCH'], 'release'):
                        (home / 'race').write_text(target)
                        failed = replay()
                        self.assertNotEqual(failed.returncode, 0, target)
                        self.assertFalse((home / 'actions').exists())
                        self.assertTrue((home / 'events').read_text(), failed.stderr)
                        _, pushed, branch = (home / 'events').read_text().split()
                        bare = '--git-dir=' + str(remote)
                        git(bare, 'update-ref', '-d', branch)
                        git(bare, 'update-ref', 'refs/heads/next', env['GITHUB_SHA'])
                        git(bare, 'update-ref', 'refs/heads/' + env['BASE_BRANCH'], base)
                        (home / 'events').write_text('')
                    (home / 'race').unlink()
                    # Same tree and parent but not the expected commit: never adopt it.
                    impostor = git('commit-tree', pushed + '^{tree}', '-p', base, '-m', 'foreign')
                    git('push', '-q', 'origin', impostor + ':' + branch)
                    (home / 'events').write_text('')
                    self.assertNotEqual(replay().returncode, 0)
                    self.assertEqual(git(bare, 'rev-parse', branch), impostor)
                    self.assertFalse((home / 'actions').exists())
                    git(bare, 'update-ref', '-d', branch)
                if action == 'edit':
                    # Push succeeds, but the edit fails before changing PR metadata.
                    (home / 'interrupt').touch()
                    self.assertEqual(replay().returncode, 75)
                    (home / 'interrupt').unlink()
                    expected_body = (home / 'body').read_bytes()
                    (home / 'body').unlink()
                    prs[0]['head']['sha'] = git(bare, 'rev-parse', ref)
                    (home / 'prs').write_text(json.dumps(noise + prs))
                    env['TEST_CLOCK'] = '2030-01-02T00:00:01Z'
                result = replay()
                events = (home / 'events').read_text().splitlines()
                actions = (home / 'actions').read_text().splitlines() if (home / 'actions').exists() else []
                if action == 'stale':
                    self.assertNotEqual(result.returncode, 0)
                    self.assertIn('stale info', result.stderr)
                    self.assertEqual(events, [])
                    self.assertEqual(len(actions), 3)
                    self.assertEqual(git('--git-dir=' + str(remote), 'rev-parse', ref), base)
                    continue
                self.assertEqual(result.returncode, 0, result.stdout + result.stderr)
                self.assertEqual(len(events), 1)
                old, head, ref = events[0].split()
                self.assertEqual(old, previous_head if prs else '0' * 40)
                previous_head = head
                self.assertEqual(git('show', '-s', '--format=%P', head), base)
                self.assertEqual(git('show', head + ':generated'), action)
                self.assertNotIn('obsolete', git('ls-tree', '--name-only', head).splitlines())
                self.assertIn('## previous', git('show', head + ':CHANGELOG.md'))
                self.assertIn(env['RELEASE_AS'], git('show', head + ':CHANGELOG.md'))
                self.assertEqual(json.loads(git('show', head + ':.release-please-manifest.json'))['.'], env['RELEASE_AS'])
                if action == 'create':
                    self.assertEqual(len(actions), 1)
                    self.assertTrue(actions[0].startswith('pr create '))
                    self.assertIn('release: ' + env['RELEASE_AS'], actions[0])
                    self.assertIn('autorelease: pending', actions[0])
                if action == 'edit':
                    self.assertEqual(head, prs[0]['head']['sha'])
                    self.assertEqual(len(actions), 3)
                    self.assertEqual(actions[1], f"api -X PATCH repos/{env['REPO']}/pulls/42 --input -")
                    self.assertEqual(actions[2], f"api -X POST repos/{env['REPO']}/issues/42/labels -f labels[]=autorelease: pending")
                    self.assertEqual(json.loads((home / 'payload').read_text()),
                                     dict(title='release: ' + env['RELEASE_AS'], body=expected_body.decode()))
                    self.assertTrue(expected_body)
                    self.assertEqual((home / 'body').read_bytes(), expected_body)
                prs = [dict(number=42, user=dict(login='ankitTelnyx', id=253082483), base=dict(ref=env['BASE_BRANCH'], sha=base),
                            head=dict(ref=ref[11:], sha=head, repo=dict(full_name=env['REPO'])))]
                if action == 'create':
                    # Simulate interruption between push and create across UTC midnight.
                    (home / 'actions').unlink()
                    (home / 'events').write_text('')
                    env['TEST_CLOCK'] = '2030-01-02T00:00:01Z'
                    (home / 'prs').write_text(json.dumps(noise))
                    retried = replay()
                    self.assertEqual(retried.returncode, 0, retried.stderr)
                    self.assertFalse((home / 'events').read_text())
                    self.assertIn('(2024-03-01)', git('show', head + ':CHANGELOG.md'))
                    self.assertEqual((home / 'actions').read_text().splitlines()[0].split("--body-file")[0],
                                     actions[0].split("--body-file")[0])
                    self.assertEqual(len((home / 'actions').read_text().splitlines()), 1)



class CodeQLPolicyTests(unittest.TestCase):
    workflow = Path(__file__).resolve().parents[1] / 'workflows/codeql.yml'

    def test_scanning_triggers_and_upload_boundary(self):
        self.assertTrue(self.workflow.is_file(), 'missing production CodeQL workflow')
        text = self.workflow.read_text()
        for required in ('push:\n    branches: [master]', 'pull_request:\n    branches: [master]',
                         'schedule:', 'cron:', 'language: actions', 'language: java-kotlin',
                         'mode: manual', 'mode: none', 'runs-on: ubuntu-latest',
                         'persist-credentials: false', 'category: /language:${{ matrix.language }}',
                         "vars.JAVA_CODEQL_ADVANCED == 'true'", "'always' || 'never'",
                         'security-events: write', 'Analyze', 'Preview'):
            self.assertIn(required, text)
        self.assertNotRegex(text, r'pull_request_target|paths-ignore|continue-on-error|secrets\.|self-hosted')
        self.assertEqual(text.count('security-events: write'), 1)


    def test_preview_is_isolated_from_managed_completions(self):
        text = self.workflow.read_text()
        self.assertEqual(text.splitlines()[0], 'name: Java CodeQL Advanced')
        before, active = text.split('\n  analyze:')
        self.assertEqual(before.split('permissions:', 1)[1].split('jobs:')[0].strip(), 'contents: read')
        self.assertNotIn('permissions:', before.split('jobs:')[1])
        self.assertIn("upload: ${{ github.job == 'analyze' && 'always' || 'never' }}", before)
        self.assertIn('upload-database: false', before)
        self.assertTrue(active.strip().startswith("if: vars.JAVA_CODEQL_ADVANCED == 'true'\n"))

    def test_preview_requires_same_repository_and_branch(self):
        preview = self.workflow.read_text().split('  preview:\n', 1)[1].split('    name:', 1)[0]
        self.assertEqual(' '.join(preview.split()), (
            "if: >- vars.JAVA_CODEQL_ADVANCED != 'true' && github.event_name == 'pull_request' && "
            "github.event.pull_request.head.repo.full_name == github.repository && "
            "github.head_ref == 'ci/java-codeql-production'"))

    def test_activated_job_reuses_preview_matrix_and_scan(self):
        preview, active = self.workflow.read_text().split('\n  analyze:')
        self.assertIn('    strategy: &languages\n', preview)
        self.assertIn('    steps: &scan\n', preview)
        self.assertEqual(active.splitlines()[-2:], ['    strategy: *languages', '    steps: *scan'])

    def test_java_build_is_traced_and_uncached(self):
        text = self.workflow.read_text()
        self.assertIn('classes testClasses', text)
        self.assertLess(text.index('codeql-action/init@'), text.index('./gradlew'))
        self.assertLess(text.index('./gradlew'), text.index('codeql-action/analyze@'))
        for flag in ('--no-build-cache', '--rerun-tasks', '-Xmx12g',
                     '-Pkotlin.compiler.execution.strategy=in-process', "java-version: '21'"):
            self.assertIn(flag, text)


    def test_codeql_is_required_in_next(self):
        from validate_next_provenance import PRODUCTION_POLICY_PATHS
        self.assertIn('.github/workflows/codeql.yml', PRODUCTION_POLICY_PATHS)


    def test_preview_requires_evidence(self):
        import subprocess
        import tempfile
        import textwrap
        import json
        import os

        text = self.workflow.read_text()
        self.assertIn('SARIF_DIR:', text)
        script = textwrap.dedent(text.split('SARIF_DIR:', 1)[1].split('run: |', 1)[1].split('\n  analyze:', 1)[0])
        with tempfile.TemporaryDirectory() as tmp:
            def run():
                return subprocess.run(['bash', '-ec', script], env=dict(os.environ, SARIF_DIR=tmp),
                                      text=True, capture_output=True)
            self.assertNotEqual(run().returncode, 0)
            path = Path(tmp) / 'java.sarif'
            path.write_text(json.dumps({'runs': []}))
            self.assertNotEqual(run().returncode, 0)
            data = {'tool': {'driver': {'name': 'CodeQL', 'rules': [{'id': 'example'}]}},
                    'results': [{'ruleId': 'example', 'locations': [{'physicalLocation': {
                        'artifactLocation': {'uri': 'sensitive'}, 'region': {'startLine': line}}}]}
                                for line in (7, 2, 7)]}
            path.write_text(json.dumps({'runs': [data]}))
            result = run()
            self.assertEqual(result.returncode, 0, result.stderr)
            import hashlib
            expected = sorted('finding=' + hashlib.sha256(json.dumps(
                ['example', 'sensitive', line, None, None, None]).encode()).hexdigest()
                              for line in (2, 7, 7))
            self.assertEqual(result.stdout.splitlines()[1:], expected)
            hashes = [line.split('=', 1)[1] for line in expected]
            digest = hashlib.sha256(json.dumps(hashes).encode()).hexdigest()
            self.assertTrue(result.stdout.splitlines()[0].endswith(f' findings=3 digest={digest}'))
            data['results'][0]['locations'] = []
            path.write_text(json.dumps({'runs': [data]}))
            self.assertNotEqual(run().returncode, 0)
            self.assertNotIn('sensitive', result.stdout)


    def test_inactive_job_does_not_claim_managed_check_name(self):
        self.assertIn("vars.JAVA_CODEQL_ADVANCED == 'true' && 'Analyze' || 'Inactive'",
                      self.workflow.read_text())


class CodeQLBenchmarkTests(unittest.TestCase):
    workflow = Path(__file__).resolve().parents[1] / "workflows/codeql-pair.yml"

    def test_incomplete_archives_fail_even_when_identical(self):
        import subprocess
        import sys
        from tempfile import TemporaryDirectory
        from zipfile import ZipFile
        with TemporaryDirectory() as tmp:
            root = Path(tmp).resolve()
            paths = ['module/src/main/java/A.java', 'module/src/test/kotlin/B.kt']
            subprocess.run(['git', 'init', '-q'], cwd=root, check=True)
            for path in paths:
                (root / path).parent.mkdir(parents=True)
                (root / path).touch()
            subprocess.run(['git', 'add', '.'], cwd=root, check=True)
            subprocess.run(['git', '-c', 'user.name=Test', '-c', 'user.email=test@example.com',
                            'commit', '-qm', 'fixture'], cwd=root, check=True)
            for subset, missing in [(paths[:1], 'test=1'), (paths[1:], 'main=1'), (paths, '')]:
                with ZipFile(root / 'src.zip', 'w') as archive:
                    for path in subset:
                        archive.writestr(str(root / path), '')
                result = subprocess.run([sys.executable, str(Path(__file__).resolve().with_name('codeql_inventory.py')), 'src.zip'],
                                        cwd=root, capture_output=True, text=True)
                self.assertEqual(result.returncode == 0, not missing, result.stderr)
                self.assertIn(missing, result.stderr)

    def test_both_legs_disable_gradle_caches(self):
        setup = self.workflow.read_text().split('      - name: Start benchmark clock')[0]
        for prop in ('org.gradle.caching=false', 'org.gradle.configuration-cache=false'):
            self.assertIn(prop, setup)
        self.assertIn('GRADLE_USER_HOME', setup)
        self.assertNotIn('matrix.mode ==', setup)

    def test_isolated_draft_only(self):
        self.assertTrue(self.workflow.is_file())
        text = self.workflow.read_text()
        self.assertIn("on:\n  pull_request:\n    branches: [master]", text)
        self.assertIn("github.event.pull_request.draft == true &&", text)
        self.assertIn("github.event.pull_request.head.repo.full_name == github.repository &&", text)
        self.assertIn("github.head_ref == 'ci/java-codeql-benchmark'", text)
        self.assertIn("permissions:\n  contents: read", text)
        self.assertNotRegex(text, r"push:|schedule:|workflow_dispatch|pull_request_target|write|secrets\.|upload-artifact|self-hosted")


    def test_cold_pair_without_uploads(self):
        text = self.workflow.read_text()
        for setting in ("mode: [autobuild, manual]", "fail-fast: false", "languages: java-kotlin",
                        "build-mode: ${{ matrix.mode }}", "if: matrix.mode == 'manual'",
                        "./gradlew --no-daemon --no-build-cache --rerun-tasks classes testClasses",
                        "ref: ${{ github.event.pull_request.head.sha }}", "persist-credentials: false",
                        "upload: never", "upload-database: false", "add-snippets: false",
                        "trap-caching: false", "dependency-caching: false", "runs-on: ubuntu-latest"):
            self.assertIn(setting, text)
        self.assertNotRegex(text, r"actions/cache|setup-gradle|cache: gradle")
        self.assertLess(text.index("codeql-action/init@"), text.index("./gradlew"))
        self.assertLess(text.index("./gradlew"), text.index("codeql-action/analyze@"))


    def test_inventory_uses_only_relative_source_names(self):
        from tempfile import TemporaryDirectory
        from zipfile import ZipFile
        from codeql_inventory import inventory

        with TemporaryDirectory() as tmp:
            archive = Path(tmp) / "src.zip"

            def measure(names, body):
                with ZipFile(archive, "w") as z:
                    for name in names:
                        z.writestr(name, body)
                return inventory(archive, Path("/work/repo"))

            paths = ["work/repo/src/main/A.kt", "work/repo/src/test/B.java"]
            result = measure(paths, "private")
            self.assertEqual(result, measure(list(reversed(paths)) + ["outside/X.kt", "work/repo/x.txt"], "changed"))
            self.assertNotEqual(result, measure([paths[0], "work/repo/src/test/C.java"], "private"))
            self.assertNotIn("private", str(result))


    def test_empty_extraction_cannot_match(self):
        from tempfile import TemporaryDirectory
        from zipfile import ZipFile
        from codeql_inventory import inventory

        with TemporaryDirectory() as tmp:
            archive = Path(tmp) / "src.zip"
            with ZipFile(archive, "w") as z:
                z.writestr("external/lib.java", "")
            with self.assertRaises(ValueError):
                inventory(archive, Path("/work/repo"))


    def test_comparison_rejects_missing_or_different_inventories(self):
        import subprocess
        from textwrap import dedent

        text = self.workflow.read_text()
        for required in ("codeql_inventory.py", "needs: benchmark", "needs.benchmark.outputs.autobuild",
                         "needs.benchmark.outputs.manual", "GITHUB_STEP_SUMMARY", "elapsed"):
            self.assertIn(required, text)
        script = dedent(text.rsplit("run: |", 1)[1])
        valid = '1:' + 'a' * 64 + ':0:' + 'b' * 64
        for auto, manual, ok in [("", "", False), (valid, valid.replace('a', 'c'), False),
                                 ('1:a', '1:a', False), (valid, valid, True)]:
            result = subprocess.run(["bash", "-ec", script], env={"AUTO": auto, "MANUAL": manual})
            self.assertEqual(result.returncode == 0, ok)


if __name__ == "__main__":
    unittest.main()
