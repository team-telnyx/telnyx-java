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
    return textwrap.dedent(body)


class CodeQLTraceTests(unittest.TestCase):
    def test_baseline_requires_trusted_preview_and_opt_in(self):
        preview, rest = WORKFLOW.split('\n  benchmark:')
        benchmark, active = rest.split('\n  analyze:')
        gate = preview.split('  preview:\n', 1)[1].split('    name:', 1)[0]
        self.assertEqual(' '.join(benchmark.split('    name:', 1)[0].split()),
                         "if: >- vars.JAVA_CODEQL_BENCHMARK == 'true' && " +
                         ' '.join(gate.split()).removeprefix('if: >- '))
        self.assertIn('    steps: *scan', benchmark)
        self.assertNotIn('permissions:', benchmark)
        self.assertNotIn('BENCHMARK', active)
        self.assertIn("github.job == 'benchmark' && 'baseline' || 'optimized'", preview)
        self.assertIn("if: github.job == 'preview' || github.job == 'benchmark'", preview)
        self.assertIn('trap-caching: false', preview)
        self.assertIn('dependency-caching: false', preview)

    def test_profiles_force_full_compilation_and_propagate_failures(self):
        script = step('Trace fresh JVM')
        with tempfile.TemporaryDirectory() as tmp:
            wrapper = Path(tmp, 'gradlew')
            wrapper.write_text('printf "%s\\n" "$@"\nexit "$STATUS"\n')
            wrapper.chmod(0o755)
            for profile in ('baseline', 'optimized'):
                for status in (0, 7):
                    env = dict(os.environ, PROFILE=profile, STATUS=str(status), GITHUB_SHA='abc',
                               GITHUB_OUTPUT=tmp + '/output', GITHUB_STEP_SUMMARY=tmp + '/summary')
                    result = subprocess.run(['bash', '-e', '-c', script], cwd=tmp, env=env,
                                            capture_output=True, text=True)
                    self.assertEqual(result.returncode, status, result.stderr)
                    args = result.stdout.splitlines()
                    for arg in ('--no-daemon', '--no-build-cache', '--no-configuration-cache',
                                '--rerun-tasks', 'classes', 'testClasses',
                                '-Pkotlin.compiler.execution.strategy=in-process'):
                        self.assertIn(arg, args)
                    for arg in ('--no-parallel', '--max-workers=2', '-Pkotlin.incremental=false',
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
            env = dict(os.environ, RUNNER_TEMP=tmp, TRACE_END='1', GITHUB_STEP_SUMMARY=tmp + '/summary')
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
