import json
import os
import subprocess
import tempfile
import time
import unittest
from pathlib import Path
from textwrap import dedent
from zipfile import ZipFile


class Pair(unittest.TestCase):
    def setUp(self):
        temp = tempfile.TemporaryDirectory(dir=Path.cwd())
        self.addCleanup(temp.cleanup)
        self.root = Path(temp.name)
        self.sarif = self.root / 'benchmark-results/java.sarif'
        self.sarif.parent.mkdir()
        self.archive = self.root / 'benchmark-db/java/src.zip'
        self.archive.parent.mkdir(parents=True)
        self.workflow = Path('.github/workflows/codeql-pair.yml').read_text()
        self.collect, self.compare = self.workflow.split('- id: inventory')[1].split('  compare:')
        self.rows = [dict(ruleId='PRIVATE/rule', level='warning', message={'text': 'PRIVATE'},
                          locations=[{'physicalLocation': {'artifactLocation': {'uri': 'PRIVATE.java'},
                                                           'region': {'startLine': n}}}]) for n in (1, 2)]
        self.doc = {'version': '2.1.0', 'runs': [{'tool': {'driver': {'name': 'CodeQL'}},
                                               'results': self.rows}]}
        self.sources = subprocess.check_output(['git', 'ls-tree', '-rz', '--name-only', 'HEAD']).decode().split('\0')
        self.sources = [x for x in self.sources if x.endswith(('.java', '.kt'))]
        self.cover(self.sources)

    def cover(self, names):
        with ZipFile(self.archive, 'w') as archive:
            for name in names:
                archive.writestr(str(Path.cwd() / name).lstrip('/'), '')

    def shell(self, step, **env):
        script = dedent(step.split('run: |')[1])
        proc = subprocess.run(['bash', '-ec', script], capture_output=True,
                              env=dict(PATH=os.environ['PATH'], **env))
        self.assertNotIn(b'PRIVATE', proc.stdout + proc.stderr)
        return proc.returncode

    def produce(self, mode, ok=True):
        output, summary = self.root / 'output', self.root / 'summary'
        output.write_text('')
        summary.write_text('')
        status = self.shell(self.collect, MODE=mode, RUNNER_TEMP=str(self.root), START=str(int(time.time())),
                            GITHUB_OUTPUT=str(output), GITHUB_STEP_SUMMARY=str(summary))
        self.assertNotIn('PRIVATE', output.read_text() + summary.read_text())
        self.assertEqual(status == 0, ok)
        if not ok:
            self.assertEqual(output.read_text() + summary.read_text(), '')
            return
        self.assertRegex(output.read_text(), rf'^{mode}=[1-9][0-9]*:[a-f0-9]{{64}}:[0-9]+:[a-f0-9]{{64}}$')
        return output.read_text().strip().split('=')[1]

    def emit(self, mode):
        self.sarif.write_text(json.dumps(self.doc))
        return self.produce(mode)

    def test_pair(self):
        auto = self.emit('autobuild')
        self.assertEqual(auto.split(':')[2], '2')
        self.rows.reverse()
        self.assertEqual(self.shell(self.compare, AUTO=auto, MANUAL=self.emit('manual')), 0)
        self.rows[0]['locations'][0]['physicalLocation']['region']['startLine'] = 3
        self.assertNotEqual(self.shell(self.compare, AUTO=auto, MANUAL=self.emit('manual')), 0)

    def test_invalid_reports(self):
        self.produce('manual', False)
        for raw in ['PRIVATE', '{}', json.dumps(self.doc).replace('"results":', '"results": [], "results":'),
                    json.dumps(self.doc).replace('"ruleId"', '"PRIVATE"')]:
            with self.subTest(case=len(raw)):
                self.sarif.write_text(raw)
                self.produce('manual', False)
        self.sarif.write_text(json.dumps(self.doc))
        self.sarif.with_name('PRIVATE.sarif').write_text(json.dumps(self.doc))
        self.produce('manual', False)

    def test_empty_results_and_coverage(self):
        self.rows.clear()
        auto = self.emit('autobuild')
        self.assertEqual(auto.split(':')[2], '0')
        self.assertEqual(self.shell(self.compare, AUTO=auto, MANUAL=self.emit('manual')), 0)
        for broken in ['', auto.rsplit(':', 2)[0], 'bad']:
            self.assertNotEqual(self.shell(self.compare, AUTO=broken, MANUAL=broken), 0)
        self.cover(self.sources + ['PRIVATE.kt'])
        self.assertNotEqual(self.shell(self.compare, AUTO=auto, MANUAL=self.emit('manual')), 0)
        self.cover(self.sources[1:])
        self.produce('manual', False)

    def test_duplicates(self):
        auto = self.emit('autobuild')
        self.rows.append(self.rows[0])
        self.assertNotEqual(self.shell(self.compare, AUTO=auto, MANUAL=self.emit('manual')), 0)
