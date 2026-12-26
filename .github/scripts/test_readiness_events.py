import json
import os
import re
import subprocess
import tempfile
import textwrap
import time
import unittest
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path


WORKFLOW = Path('.github/workflows/release-pr-readiness.yml').read_text()
HEAD = 'a' * 40
REPO = 'team-telnyx/telnyx-java'
RESOLVE = 'Resolve immutable candidate'
PUBLISH = 'Publish exact-head release provenance result'


class ReadinessEvents(unittest.TestCase):
    def setUp(self):
        tmp = tempfile.TemporaryDirectory()
        self.addCleanup(tmp.cleanup)
        self.dir = Path(tmp.name)
        self.pr = dict(number=42, state='open', base=dict(ref='master'), title='release: 1.2.3',
                       head=dict(sha=HEAD, ref='release-please--master', repo=dict(full_name=REPO)))
        self.posts = self.dir / 'posts'
        self.posts.touch()
        gh = self.dir / 'gh'
        gh.write_text("""#!/bin/bash
set -eu
case "$*" in
  *'/pulls?'*) printf '[[%s]]' "$PR" ;;
  *'/pulls/42') printf '%s' "$PR" ;;
  *"/commits/$HEAD_SHA/statuses?"*)
    case "$*" in
      *'--paginate --slurp'*) jq '[range(0; length; 100) as $i | .[$i:$i+100]]' statuses ;;
      *) jq '.[:100]' statuses ;;
    esac ;;
  *"/statuses/$HEAD_SHA --method POST"*)
    for arg in "$@"; do
      case "$arg" in state=*)
        echo "${arg#state=}" >> posts
        jq -n --arg state "${arg#state=}" '[{context:"release-provenance", state:$state, created_at:(now|todateiso8601)}]' > statuses
        ;; esac
    done ;;
  *) echo "unexpected gh: $*" >&2; exit 99 ;;
esac
""")
        gh.chmod(0o755)
        self.status('pending')

    def status(self, state, age=0):
        created = time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime(time.time() - age))
        rows = [dict(context='release-provenance', state=state, created_at=created)] if state else []
        (self.dir / 'statuses').write_text(json.dumps(rows))

    def step(self, name, rc=0, **env):
        block = WORKFLOW.split('      - name: ' + name, 1)[1].split('        run: |\n', 1)[1]
        script = textwrap.dedent(re.split(r'\n(?= {0,9}\S)', block)[0])
        output = self.dir / (name + env.get('EVENT_NAME', 'workflow_run'))
        output.write_text('')
        settings = dict(PATH=f"{self.dir}:{os.environ['PATH']}", GITHUB_OUTPUT=str(output),
                        GITHUB_REPOSITORY=REPO, GITHUB_REF='refs/heads/master', PR=json.dumps(self.pr),
                        PR_NUMBER='42', HEAD_SHA=HEAD, RUN_HEAD=HEAD, EVENT_NAME='workflow_run')
        result = subprocess.run(['bash', '-eo', 'pipefail', '-c', script], cwd=self.dir,
                                env={**settings, **env}, text=True, capture_output=True)
        self.assertEqual(result.returncode, rc, result.stderr)
        return dict(line.split('=', 1) for line in output.read_text().splitlines())

    def test_pending_beyond_first_page_preserves_expiry(self):
        self.status('pending', 21601)
        path = self.dir / 'statuses'
        rows = [dict(context='other', state='success')] * 101 + json.loads(path.read_text())
        path.write_text(json.dumps(rows))
        for event in ('workflow_run', 'schedule'):
            self.assertTrue(self.step(RESOLVE, EVENT_NAME=event))
        self.step('Mark release provenance pending')
        self.assertEqual(self.posts.read_text(), '')
        self.step(PUBLISH, OUTCOME='success', RESULT='ready', rc=1)
        self.assertEqual(self.posts.read_text().splitlines(), ['failure'])

    def test_completion_requires_exact_live_head(self):
        self.assertEqual(self.step(RESOLVE)['pr_number'], '42')
        for sha in ('b' * 40, ''):
            with self.subTest(sha=sha):
                self.assertFalse(self.step(RESOLVE, RUN_HEAD=sha))
        self.assertEqual(self.posts.read_text(), '')

    def test_only_master_can_admit_dispatch(self):
        dispatch = dict(EVENT_NAME='workflow_dispatch', INPUT_PR_NUMBER='42', INPUT_EXPECTED_HEAD=HEAD)
        self.assertEqual(self.step(RESOLVE, **dispatch)['head_sha'], HEAD)
        self.assertFalse(self.step(RESOLVE, GITHUB_REF='refs/heads/next', **dispatch))
        self.pr['head']['sha'] = 'b' * 40
        self.assertFalse(self.step(RESOLVE, **dispatch))

    def test_completion_cannot_replace_or_restart_initial_pending(self):
        self.status(None)
        initial = self.step(RESOLVE, EVENT_NAME='pull_request_target', EVENT_HEAD_SHA=HEAD,
                            EVENT_HEAD_REPOSITORY=REPO, EVENT_HEAD_REF=self.pr['head']['ref'],
                            EVENT_PR_NUMBER='42', EVENT_TITLE=self.pr['title'])
        self.assertEqual(initial['candidate'], 'true')
        for event in ('workflow_run', 'schedule'):
            self.assertFalse(self.step(RESOLVE, EVENT_NAME=event))
        seed = 'Mark release provenance pending'
        self.step(seed)
        self.status('pending', 21500)
        self.step(seed)
        self.assertEqual(self.posts.read_text().splitlines(), ['pending'])
        # A workflow-level lock could evict the initializer before any shell runs.
        self.assertNotRegex(WORKFLOW, r'(?m)^concurrency:')
        admission, writer = WORKFLOW.split('  release-provenance:\n')
        self.assertIn(seed, admission)
        self.assertIn('group: release-pr-readiness-${{ needs.resolve.outputs.pr_number }}', writer)
        self.assertIn(PUBLISH, writer)

    def test_overlapping_wakeups_cannot_overwrite_terminal_failure(self):
        # Both resolve before either gets the per-PR writer slot.
        with ThreadPoolExecutor(2) as pool:
            scheduled = pool.submit(self.step, RESOLVE, EVENT_NAME='schedule', RUN_HEAD='')
            second = self.step(RESOLVE)
            first = scheduled.result()
        self.assertEqual(first['pr_number'], second['pr_number'])
        self.step(PUBLISH, OUTCOME='failure', RESULT='', rc=1)
        self.step(PUBLISH, OUTCOME='success', RESULT='ready')
        self.assertEqual(self.posts.read_text().splitlines(), ['failure'])

    def test_expiry_during_attestation_is_terminal_even_if_ready(self):
        self.assertTrue(self.step(RESOLVE))
        self.status('pending', 21600)
        self.step(PUBLISH, OUTCOME='success', RESULT='ready', rc=1)
        self.assertEqual(self.posts.read_text().splitlines(), ['failure'])

    def test_head_advancing_after_resolution_blocks_publication(self):
        self.assertEqual(self.step(RESOLVE)['head_sha'], HEAD)
        self.pr['head']['sha'] = 'b' * 40
        self.step(PUBLISH, OUTCOME='success', RESULT='ready')
        self.assertEqual(self.posts.read_text(), '')

    def test_waiting_then_ready_publishes_once(self):
        self.step(PUBLISH, OUTCOME='success', RESULT='waiting')
        self.assertEqual(self.posts.read_text(), '')
        self.step(PUBLISH, OUTCOME='success', RESULT='ready')
        self.step(PUBLISH, OUTCOME='failure', RESULT='')
        self.assertEqual(self.posts.read_text().splitlines(), ['success'])

    def test_stale_non_release_payload_cannot_bypass_live_release(self):
        resolved = self.step(RESOLVE, EVENT_NAME='pull_request_target', EVENT_HEAD_SHA=HEAD,
                             EVENT_HEAD_REPOSITORY=REPO, EVENT_HEAD_REF=self.pr['head']['ref'],
                             EVENT_PR_NUMBER='42', EVENT_TITLE='draft')
        self.assertNotEqual(resolved.get('candidate'), 'false')
