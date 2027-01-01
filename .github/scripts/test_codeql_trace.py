import json
import time
import os
from pathlib import Path
import subprocess
import tempfile
import textwrap
import unittest
import zipfile


WORKFLOW = (Path(__file__).resolve().parents[1] / 'workflows/codeql.yml').read_text()


def step(name):
    body = WORKFLOW.split(name, 1)[1].split('run: |', 1)[1].split('\n      - ', 1)[0]
    return textwrap.dedent(body.split('\n  benchmark:', 1)[0])


class CodeQLTraceTests(unittest.TestCase):
    def test_baseline_requires_trusted_preview_and_opt_in(self):
        preview, rest = WORKFLOW.split('\n  benchmark:')
        benchmark, active = rest.split('\n  analyze:')
        baseline, experiment = benchmark.split('  experiment:')
        self.assertTrue(' '.join(baseline.split()).startswith(
            "if: >- vars.JAVA_CODEQL_ADVANCED != 'true' && github.event_name == 'pull_request' && "
            "github.event.pull_request.head.repo.full_name == github.repository && "
            "((github.head_ref == 'ci/java-codeql-fleet-20261231' && vars.JAVA_CODEQL_BENCHMARK == 'true') || "
            "(github.head_ref == 'ci/java-codeql-experiments' && "))
        self.assertIn("needs: benchmark", experiment)
        self.assertIn("needs.benchmark.result == 'success' && github.head_ref == 'ci/java-codeql-experiments'", experiment)
        self.assertIn("BASELINE: ${{ needs.benchmark.outputs.parity }}", experiment)
        runner = ' '.join(experiment.split('runs-on: >-')[1].split('timeout-minutes')[0].split())
        self.assertEqual(runner, "${{ github.event.pull_request.title == 'CodeQL benchmark: runner' && "
                         "contains(github.event.pull_request.labels.*.name, 'codeql-larger-runner') && "
                         "'ubuntu-24.04-8core' || 'ubuntu-latest' }}")
        self.assertEqual(benchmark.count('    steps: *scan'), 2)
        self.assertNotIn('permissions:', benchmark)
        self.assertNotIn('BENCHMARK', active)
        self.assertNotIn('actions/cache', WORKFLOW)
        self.assertIn("github.job == 'benchmark' && 'baseline' || github.job == 'experiment' && env.EXPERIMENT_PROFILE || 'optimized'", preview)
        self.assertIn('trap-caching: false', preview)
        self.assertIn('dependency-caching: false', preview)

    def test_profiles_force_full_compilation_and_propagate_failures(self):
        script = step('Trace fresh JVM')
        with tempfile.TemporaryDirectory() as tmp:
            wrapper = Path(tmp, 'gradlew')
            wrapper.write_text('printf "%s\\n" "$@"\nexit "$STATUS"\n')
            wrapper.chmod(0o755)
            for profile in ('baseline', 'runner', 'dependencies', 'kotlin', 'workers', 'memory', 'optimized'):
                for status in (0, 7):
                    env = dict(os.environ, PROFILE=profile, STATUS=str(status), GITHUB_SHA='abc',
                               GITHUB_OUTPUT=tmp + '/output', GITHUB_STEP_SUMMARY=tmp + '/summary')
                    result = subprocess.run(['bash', '-e', '-c', script], cwd=tmp, env=env,
                                            capture_output=True, text=True)
                    self.assertEqual(result.returncode, status, result.stderr)
                    args = result.stdout.splitlines()
                    for arg in ('--no-daemon', '--no-build-cache', '--no-configuration-cache',
                                '--rerun-tasks', 'classes', 'testClasses',
                                '-Pkotlin.compiler.execution.strategy=' + ('daemon' if profile == 'kotlin' else 'in-process')):
                        self.assertIn(arg, args)
                    self.assertEqual('--max-workers=2' in args, profile in ('workers', 'optimized'))
                    self.assertEqual('-Pkotlin.daemon.useFallbackStrategy=false' in args, profile == 'kotlin')
                    self.assertIn('-Xmx8g' if profile == 'memory' else '-Xmx12g', result.stdout)
                    for arg in ('--no-parallel', '-Pkotlin.incremental=false',
                                '-XX:ActiveProcessorCount=2', '-XX:TieredStopAtLevel=1',
                                '-XX:ReservedCodeCacheSize=1G'):
                        self.assertEqual(arg in result.stdout, profile == 'optimized')
                    self.assertEqual('trace_seconds=' in result.stdout, status == 0)

    def test_archive_requires_every_tracked_source_without_disclosing_paths(self):
        script = step('Measure JVM analysis')
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp).resolve()
            subprocess.run(['git', 'init', '-q'], cwd=root, check=True)
            files = [root / f'telnyx-core/src/{scope}/{lang}/Private.{ext}'
                     for scope in ('main', 'test') for lang, ext in (('kotlin', 'kt'), ('java', 'java'))]
            for path in files:
                path.parent.mkdir(parents=True)
                path.touch()
            subprocess.run(['git', 'add', 'telnyx-core'], cwd=root, check=True)
            archive = root / 'codeql-db/java/src.zip'
            archive.parent.mkdir(parents=True)
            env = dict(os.environ, RUNNER_TEMP=tmp, TRACE_END='1', GITHUB_OUTPUT=tmp + '/output', GITHUB_STEP_SUMMARY=tmp + '/summary')
            for missing in [None, *files]:
                with zipfile.ZipFile(archive, 'w') as bundle:
                    for path in files:
                        if path != missing:
                            bundle.write(path, path.relative_to(root) if path.suffix == '.java' else None)
                result = subprocess.run(['bash', '-eo', 'pipefail', '-c', script], cwd=root,
                                        env=env, capture_output=True, text=True)
                self.assertEqual(result.returncode == 0, missing is None, result.stderr)
                self.assertNotIn('Private', result.stdout + result.stderr)
                if missing is None:
                    self.assertIn('analysis_seconds=', result.stdout)
                    for scope in ('main', 'test'):
                        self.assertIn(f'{scope} archived=2/2 digest=', result.stdout)

    def test_comparison_requires_same_run_sources_rules_and_findings(self):
        script = step('Summarize preview')
        with tempfile.TemporaryDirectory() as tmp:
            report = Path(tmp, 'java.sarif')
            output = Path(tmp, 'output')
            summary = Path(tmp, 'summary')
            env = dict(os.environ, GITHUB_JOB='benchmark', SARIF_DIR=tmp, GITHUB_SHA='abc',
                       GITHUB_RUN_ID='1', GITHUB_RUN_ATTEMPT='1', MAIN='main', TEST='test',
                       GITHUB_OUTPUT=str(output), GITHUB_STEP_SUMMARY=str(summary), START=str(int(time.time())))

            def run(**changes):
                summary.write_text('')
                result = subprocess.run(['bash', '-ec', script], env={**env, **changes}, text=True,
                                        capture_output=True)
                self.assertNotIn('Private.kt', result.stdout + result.stderr)
                return result.returncode

            rules = [{'id': 'example'}]
            location = {'artifactLocation': {'uri': 'Private.kt'}, 'region': {'startLine': 2}}
            finding = {'ruleId': 'example', 'locations': [{'physicalLocation': location}]}
            data = {'tool': {'driver': {'name': 'CodeQL', 'rules': rules}}, 'results': [finding, finding]}
            report.write_text(json.dumps({'runs': [data]}))
            self.assertEqual(run(), 0)
            env.update(GITHUB_JOB='experiment', BASELINE=output.read_text().strip().split('=')[1])
            self.assertEqual(run(), 0)
            self.assertIn('under_30m=True', summary.read_text())
            self.assertEqual(run(START='1'), 0)
            self.assertIn('under_30m=False', summary.read_text())
            for key in ('BASELINE', 'GITHUB_SHA', 'GITHUB_RUN_ID', 'GITHUB_RUN_ATTEMPT', 'MAIN', 'TEST'):
                self.assertNotEqual(run(**{key: 'different'}), 0)
                self.assertEqual(summary.read_text(), '')
            for collection, item in ((rules, {'id': 'new'}), (data['results'], finding)):
                collection.append(item)
                report.write_text(json.dumps({'runs': [data]}))
                self.assertNotEqual(run(), 0)
                collection.pop()
            data['invocations'] = [{'executionSuccessful': False}]
            report.write_text(json.dumps({'runs': [data]}))
            self.assertNotEqual(run(), 0)
            del data['invocations']
            location['region']['startLine'] = 3
            report.write_text(json.dumps({'runs': [data]}))
            self.assertNotEqual(run(), 0)

    def test_profile_selection_rejects_untrusted_title_content(self):
        script = step('Record benchmark environment').split('echo "epoch=', 1)[0]
        with tempfile.TemporaryDirectory() as tmp:
            output = Path(tmp, 'output')
            for profile in ('runner', 'dependencies', 'workers', 'memory', 'kotlin', 'optimized', 'self-hosted', 'runner\nx=y'):
                title = 'CodeQL benchmark: ' + profile
                env = dict(os.environ, GITHUB_JOB='benchmark', GITHUB_HEAD_REF='ci/java-codeql-experiments',
                           TITLE=title, GITHUB_OUTPUT=str(output))
                output.write_text('')
                result = subprocess.run(['bash', '-ec', script], env=env)
                allowed = profile not in ('self-hosted', 'runner\nx=y')
                self.assertEqual(result.returncode == 0, allowed)
                self.assertEqual(output.read_text(), 'profile=' + profile + '\n' if allowed else '')
                if allowed:
                    self.assertIn(title, WORKFLOW)
                    output.write_text('')
                    env.update(TITLE=title.upper(), GITHUB_HEAD_REF='CI/JAVA-CODEQL-EXPERIMENTS')
                    subprocess.run(['bash', '-ec', script], env=env, check=True)
                    self.assertEqual(output.read_text(), 'profile=' + profile + '\n')

    def test_seed_transfers_only_modules_and_fails_closed(self):
        script = step('Seed only Gradle')
        self.assertIn('module.tasks.register("resolveBenchmarkDependencies")', script)
        self.assertIn('module.configurations.findByName(name)', script)
        self.assertIn('-I "$seed/resolve.gradle" resolveBenchmarkDependencies', script)
        self.assertLess(WORKFLOW.index('Seed only Gradle'), WORKFLOW.index('codeql-action/init@'))
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            git = root / 'git'
            git.write_text('#!/bin/sh\ntar -cf - gradlew\n')
            git.chmod(0o755)
            wrapper = root / 'gradlew'
            wrapper.write_text("""#!/bin/bash
set -e
mkdir -p "$GRADLE_USER_HOME"
cd "$GRADLE_USER_HOME/.."
mkdir -p home/caches/{unused,modules-2/files-2.1}
touch home/caches/modules-2/{gc.properties,foo.lock,files-2.1/library.jar}
exit "$STATUS"
""")
            wrapper.chmod(0o755)
            home = root / 'trace'
            for status in (7, 0):
                env = dict(os.environ, PATH=tmp + ':' + os.environ['PATH'], RUNNER_TEMP=tmp,
                           GRADLE_USER_HOME=str(home), STATUS=str(status))
                result = subprocess.run(['bash', '-ec', script], cwd=root, env=env, capture_output=True)
                self.assertEqual(result.returncode, status, result.stderr)
                self.assertEqual(list(root.glob('seed.*')), [])
                files = [str(p.relative_to(home)) for p in home.rglob('*') if p.is_file()]
                self.assertEqual(files, [] if status else ['caches/modules-2/files-2.1/library.jar'])
