import subprocess
import tempfile
import textwrap
import unittest
from pathlib import Path


class ManualBenchmark(unittest.TestCase):
    def run_step(self, status):
        workflow = (Path(__file__).resolve().parents[1] / 'workflows/codeql-pair.yml').read_text()
        step = workflow.split("- if: matrix.mode == 'manual'", 1)[1].split('\n      #', 1)[0]
        script = textwrap.dedent(step.split('run:', 1)[1].strip().removeprefix('|').lstrip('\n'))
        with tempfile.TemporaryDirectory() as directory:
            stub = Path(directory) / 'gradlew'
            stub.write_text(f'#!/bin/sh\nprintf "%s\\n" "$@" > args\nexit {status}\n')
            stub.chmod(0o700)
            result = subprocess.run(['bash', '-ec', script], cwd=directory, timeout=8,
                                    capture_output=True, text=True)
            self.assertEqual(result.returncode, status, result.stderr)
            return (Path(directory) / 'args').read_text().splitlines(), result.stdout

    def test_manual_cold_build(self):
        args, _ = self.run_step(0)
        self.assertEqual(args, [
            '--no-daemon', '--no-build-cache', '--rerun-tasks', 'classes', 'testClasses',
            '-Dorg.gradle.jvmargs=-Xmx12g -XX:MaxMetaspaceSize=1g -Dfile.encoding=UTF-8',
            '-Pkotlin.compiler.execution.strategy=in-process',
        ])

    def test_diagnostics_preserve_failure(self):
        _, output = self.run_step(37)
        self.assertIn('memory-sample', output)
        self.assertIn('java_rss_kib', output)
