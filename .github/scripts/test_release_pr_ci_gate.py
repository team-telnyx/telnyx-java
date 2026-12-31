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


class R8TimeoutTests(unittest.TestCase):
    def setUp(self):
        self.workflow = (ROOT / ".github/workflows/release-pr-readiness.yml").read_text()
        self.assertIn("  recover-r8:", self.workflow.splitlines())
        self.job = self.workflow.split("  recover-r8:\n")[1].split("\n  resolve:")[0]
        repo = {"full_name": "team-telnyx/telnyx-java", "id": 9}
        head = {"sha": "a" * 40, "ref": "ci/example", "repo": repo}
        self.pr = dict(number=4, state="open", head=head, base=dict(ref="master", sha="b" * 40, repo=repo))
        self.run = dict(id=10, run_attempt=1, status="completed", conclusion="cancelled",
                        repository=repo, head_repository=repo, head_sha=head["sha"], head_branch=head["ref"],
                        workflow_id=7, event="pull_request", path=".github/workflows/ci.yml",
                        pull_requests=[self.pr])
        self.jobs = [dict(id=i, run_id=10, run_attempt=1, head_sha=head["sha"], status="completed",
                          name=name, conclusion="success", steps=[])
                     for i, name in enumerate(("classify production CI", "lint", "build", "test-shard (sdk)",
                                               "test-shard (proguard)", "test-shard (r8)", "test"), 1)]
        self.r8 = self.jobs[-2]
        for job in self.jobs:
            job["check_run_url"] = f"https://api.github.com/repos/team-telnyx/telnyx-java/check-runs/{job['id']}"
        self.r8.update(conclusion="cancelled", started_at="2026-01-01T10:00:00Z", completed_at="2026-01-01T11:05:00Z",
                       steps=[dict(name="Run r8 tests", started_at="2026-01-01T10:00:16Z", completed_at=None,
                                   status="in_progress", conclusion=None)])
        self.jobs[-1].update(conclusion="failure", steps=[dict(name="Verify all test shards passed", conclusion="failure")])
        self.annotations = [dict(path=".github", annotation_level="failure", title="",
                                 message="The job has exceeded the maximum execution time of 1h0m0s")]
        self.latest = self.run.copy()
        self.live = self.run.copy()

    def replay(self, annotation_pages=None, job_pages=None, target=None, pr_reads=None, run_reads=None):
        import json
        import textwrap
        from unittest.mock import patch

        reads = {
            f"actions/runs/10/attempts/{self.run['run_attempt']}/jobs?per_page=100": dict(total_count=7, jobs=self.jobs),
            "check-runs/6/annotations?per_page=100": self.annotations,
            "pulls/4": self.pr,
            "actions/workflows/ci.yml/runs?event=pull_request&head_sha=" + "a" * 40 + "&per_page=1":
                dict(workflow_runs=[self.latest]),
            "actions/runs/10": self.live,
        }
        prefix = "repos/team-telnyx/telnyx-java/"
        with tempfile.TemporaryDirectory() as tmp:
            event, summary = Path(tmp, "event"), Path(tmp, "summary")
            event.write_text(json.dumps(dict(pull_request=target) if target else dict(workflow_run=self.run)))
            env = dict(GITHUB_EVENT_PATH=str(event), GITHUB_STEP_SUMMARY=str(summary),
                       GITHUB_EVENT_NAME="pull_request_target" if target else "workflow_run",
                       GITHUB_REPOSITORY="team-telnyx/telnyx-java")
            def get(args, **kwargs):
                self.assertEqual(args[:2], ["gh", "api"])
                self.assertTrue(args[2].startswith(prefix))
                if job_pages is not None and "/jobs?" in args[2]:
                    return json.dumps(next(job_pages))
                if annotation_pages is not None and "/annotations?" in args[2]:
                    return json.dumps(next(annotation_pages))
                key = args[2][len(prefix):]
                if key == "pulls/4" and pr_reads is not None:
                    return json.dumps(next(pr_reads, self.pr))
                if key.startswith("actions/workflows/") and run_reads is not None:
                    return json.dumps(dict(workflow_runs=next(run_reads, [self.latest])))
                return json.dumps(reads[key])
            script = textwrap.dedent(self.job.split("run: |\n")[1])
            with patch.dict(os.environ, env, clear=True), patch("subprocess.check_output", get), \
                    patch("time.sleep"), patch("subprocess.run") as post:
                exec(script, {"__name__": "__main__"})
            self.report = summary.read_text() if summary.exists() else ""
            return [call.args[0] for call in post.call_args_list]

    def interrupted(self):
        # CI 52403268282 attempt 1: a failed worker, not a job deadline.
        for run in (self.run, self.latest, self.live):
            run.update(conclusion="failure")
        self.r8.update(conclusion="failure", completed_at="2026-01-01T10:10:10Z")
        self.r8["steps"][0].update(status="completed", conclusion="cancelled",
                                   completed_at="2026-01-01T10:10:08Z")
        self.annotations = [dict(path=".github", title="", annotation_level=level, message=message)
                            for level, message in [("warning", "Node.js 20 is deprecated."),
                                                   ("failure", "The operation was canceled.")]]

    def test_interrupted_worker_only(self):
        self.interrupted()
        self.assertEqual(self.replay(), [["gh", "api", "--method", "POST",
                                          "repos/team-telnyx/telnyx-java/actions/jobs/6/rerun"]])
        self.assertIn("github.event.workflow_run.conclusion == 'failure'", self.job)

    def test_interruption_pending_not_green_or_terminal(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        self.interrupted()
        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__):
            with self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)
            for record, change in [(self.r8["steps"][0], dict(conclusion="failure")),
                                   (self.annotations[-1], dict(message="Gradle failed")),
                                   (self.jobs[3], dict(conclusion="failure"))]:
                with patch.dict(record, change):
                    self.assertEqual(self.replay(), [])
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)

    def test_target_rechecks_pr_while_ci_appears(self):
        self.interrupted()
        runs = [[], [dict(self.latest, status="queued", conclusion=None)], [self.latest]]
        sequence = iter(runs)
        self.assertEqual(self.replay(target=self.pr, run_reads=sequence),
                         [["gh", "api", "--method", "POST",
                           "repos/team-telnyx/telnyx-java/actions/jobs/6/rerun"]])
        self.assertEqual(list(sequence), [])
        for ref in ("head", "base"):
            moved = {**self.pr, ref: dict(self.pr[ref], sha="f" * 40)}
            sequence = iter(runs)
            self.assertEqual(self.replay(target=self.pr, pr_reads=iter([self.pr, moved]),
                                         run_reads=sequence), [])
            self.assertEqual(list(sequence), runs[1:])

    def test_ambiguous_interruption_and_second_attempt_are_terminal(self):
        from unittest.mock import patch
        from release_pr_auto_merge import GateError

        for case in ("duplicate step", "duplicate failure", "full page", "second attempt"):
            with self.subTest(case=case):
                self.setUp()
                self.interrupted()
                if case == "duplicate step":
                    self.r8["steps"].append(self.r8["steps"][0].copy())
                elif case == "duplicate failure":
                    self.annotations.append(self.annotations[-1].copy())
                elif case == "full page":
                    self.annotations.extend([self.annotations[0]] * 98)
                else:
                    for record in [self.run, self.latest, self.live, *self.jobs]:
                        record["run_attempt"] = 2
                self.assertEqual(self.replay(), [])
                gate, snapshot, _, reads, repo, sha = self.release_fixture()
                if case == "second attempt":
                    prefix = f"repos/{repo}/actions/runs/10"
                    page = reads.pop(prefix + "/attempts/1/jobs?per_page=100")
                    reads[prefix + "/attempts/2/jobs?per_page=100"] = page
                    reads[prefix + "/jobs?filter=all&per_page=100"] = page
                with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)

    def test_target_requires_current_bound_run(self):
        from unittest.mock import patch

        self.interrupted()
        self.assertEqual(self.replay(target=self.pr), self.replay())
        for record, change in [(self.latest, dict(pull_requests=[])), (self.live, dict(run_attempt=2)),
                               (self.latest, dict(head_branch="other")), (self.latest, dict(status="queued")),
                               (self.latest, dict(head_repository=dict(full_name="outside/fork"))),
                               (self.pr, dict(state="closed"))]:
            with self.subTest(change=change), patch.dict(record, change):
                self.assertEqual(self.replay(target=self.pr), [])

    def test_annotation_propagation_is_bounded(self):
        from unittest.mock import patch
        with patch("time.sleep"):
            self.assertEqual(len(self.replay(iter([[], self.annotations]))), 1)
            self.assertEqual(self.replay(iter([[], [], []])), [])
            self.assertEqual(self.replay(iter([[dict(message="Cancelled by user")]])), [])
            self.pr["state"] = "closed"
            self.assertEqual(self.replay(iter([[], self.annotations])), [])

    def test_timeout_without_logs_retries_only_the_worker(self):
        self.assertEqual(self.replay(), [["gh", "api", "--method", "POST",
                                          "repos/team-telnyx/telnyx-java/actions/jobs/6/rerun"]])
        for item in ("3900", "Run r8 tests", "a" * 40, "1h0m0s"):
            self.assertIn(item, self.report)


    def test_refuse_recovery_with_unfinished_sibling(self):
        from unittest.mock import patch

        for job in self.jobs:
            if job["name"] in ("lint", "build"):
                with patch.dict(job, status="in_progress", conclusion=None):
                    self.assertEqual(self.replay(), [])

    def test_failed_prerequisite_steps_prevent_recovery_even_before_reread(self):
        from unittest.mock import patch

        complete = dict(total_count=7, jobs=self.jobs)
        for job in self.jobs[:-1]:
            with self.subTest(name=job["name"]):
                failed = dict(name="Unexpected failure", status="completed", conclusion="failure")
                with patch.dict(job, steps=[failed, *job["steps"]]):
                    self.assertEqual(self.replay(), [])
                delayed = dict(job, status="in_progress", conclusion=None, steps=[failed])
                partial = dict(total_count=7, jobs=[delayed if j is job else j for j in self.jobs])
                self.assertEqual(self.replay(job_pages=iter([partial, complete])), [])

    def test_recovery_never_rereads_past_an_unexpected_aggregate_failure(self):
        complete = dict(total_count=7, jobs=self.jobs)
        failed = dict(name="Checkout", status="completed", conclusion="failure")
        for job in self.jobs:
            for failures in ([failed], [*self.jobs[-1]["steps"], failed], self.jobs[-1]["steps"] * 2):
                rows = [dict(j, status="in_progress", conclusion=None) if j is job else j for j in self.jobs]
                rows[-1] = dict(rows[-1], steps=failures)
                with self.subTest(lag=job["name"], failures=failures):
                    partial = dict(total_count=7, jobs=rows)
                    self.assertEqual(self.replay(job_pages=iter([partial, complete])), [])

    def test_refuse_non_timeout_or_stale_recovery(self):
        for case in ("manual", "short", "failure", "other failure", "other step", "annotation conflict",
                     "attempt", "queued", "superseded", "closed", "moved", "fork", "duplicate", "missing"):
            with self.subTest(case=case):
                self.setUp()
                if case == "manual": self.annotations.clear()
                if case == "short": self.r8.update(completed_at="2026-01-01T10:59:59Z")
                if case == "failure": self.r8["steps"][0].update(conclusion="failure")
                if case == "other failure": self.jobs[3].update(conclusion="failure")
                if case == "other step": self.r8["steps"][0].update(name="Checkout")
                if case == "annotation conflict": self.annotations.append(dict(message="test failed"))
                if case == "attempt": self.live.update(run_attempt=2)
                if case == "queued": self.live.update(status="queued")
                if case == "superseded": self.latest.update(id=11)
                if case == "closed": self.pr.update(state="closed")
                if case == "moved": self.pr["head"].update(sha="c" * 40)
                if case == "fork": self.run.update(head_repository=dict(full_name="outside/fork"))
                if case == "duplicate": self.jobs.append(self.r8)
                if case == "missing": self.jobs.pop(0)
                self.assertEqual(self.replay(), [])

    def test_second_timeout_exhausts_budget_even_when_live_run_matches(self):
        for record in [self.run, self.latest, self.live, *self.jobs]:
            record["run_attempt"] = 2
        self.assertEqual(self.replay(), [])
        self.assertIn("Retry budget exhausted", self.report)

    def test_unbound_worker_check_cannot_authorize_retry(self):
        self.r8["check_run_url"] = "https://api.github.com/repos/other/repo/check-runs/6"
        self.assertEqual(self.replay(), [])

    def release_fixture(self):
        from release_pr_auto_merge import GateConfig, GitHubClient, ReleasePRAutoMergeGate

        repo = self.run["head_repository"]["full_name"]
        sha = self.run["head_sha"]
        self.pr["head"]["ref"] = "release-please--example"
        for run in (self.run, self.latest, self.live):
            run["head_branch"] = self.pr["head"]["ref"]
        config = GateConfig.for_repository(repo)
        client = GitHubClient(config, "unused")
        gate = ReleasePRAutoMergeGate(config, client)
        checks = {name: dict(name=name, head_sha=sha, app=dict(slug=app), status="completed", conclusion="success")
                  for name, app in config.expected_checks.items()}
        for job in self.jobs:
            if job["name"] in checks:
                checks[job["name"]].update(id=job["id"], conclusion=job["conclusion"])
        snapshot = dict(pr=self.pr, required_contexts=[], checks=list(checks.values()))
        reads = {
            f"repos/{repo}/actions/workflows/ci.yml/runs?event=pull_request&head_sha={sha}&per_page=1":
                dict(workflow_runs=[self.latest]),
            f"repos/{repo}/actions/runs/10/attempts/1/jobs?per_page=100": dict(total_count=7, jobs=self.jobs),
            f"repos/{repo}/check-runs/6/annotations?per_page=100": self.annotations,
        }
        return gate, snapshot, checks, reads, repo, sha

    def test_current_siblings_override_stale_green(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        self.latest.update(conclusion="success")
        self.jobs[-1].update(conclusion="success", steps=[])
        self.r8.update(conclusion="success", steps=[])
        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__) as api:
            gate._attest_checks(snapshot, sha)
            self.assertEqual(api.call_count, 2)
            for job in self.jobs[1:3]:
                name = job["name"]
                current = checks[name]
                snapshot["checks"].append(dict(current, id=100 + job["id"]))
                for order in range(2):
                    snapshot["checks"].reverse()
                    with self.subTest(name=name, order=order), patch.dict(job, conclusion="failure"), \
                            patch.dict(current, conclusion="failure"), patch.dict(self.latest, conclusion="failure"):
                        with self.assertRaisesRegex(GateError, "failed: " + name):
                            gate._attest_checks(snapshot, sha)
                        with patch.dict(checks["test"], status="queued", conclusion=None), \
                                self.assertRaisesRegex(GateError, "failed: " + name):
                            gate._attest_checks(snapshot, sha)
                for record in (job, current):
                    with self.subTest(lag=name), patch.dict(record, status="queued", conclusion=None):
                        with self.assertRaises(ChecksPending):
                            gate._attest_checks(snapshot, sha)
                        other = job if record is current else current
                        with patch.dict(other, conclusion="failure"), self.assertRaisesRegex(GateError, "failed: " + name):
                            gate._attest_checks(snapshot, sha)
                for change in (dict(id=99), dict(app=dict(slug="other")), dict(head_sha="f" * 40)):
                    with self.subTest(change=change), patch.dict(current, change), self.assertRaises(ChecksPending):
                        gate._attest_checks(snapshot, sha)
                for change in (dict(run_attempt=True), dict(run_id=11), dict(head_sha="f" * 40), dict(check_run_url="")):
                    with self.subTest(change=change), patch.dict(job, change), self.assertRaisesRegex(GateError, "binding"):
                        gate._attest_checks(snapshot, sha)
                with self.subTest(skipped=name), patch.dict(job, conclusion="skipped"), patch.dict(current, conclusion="skipped"), self.assertRaises(ChecksPending):
                    gate._attest_checks(snapshot, sha)
                with self.subTest(duplicate=name), patch.dict(snapshot, checks=snapshot["checks"] + [current]), self.assertRaisesRegex(GateError, "ambiguous"):
                    gate._attest_checks(snapshot, sha)
            with patch.dict(self.latest, repository=dict(full_name="other/repo")), self.assertRaises(GateError):
                gate._attest_checks(snapshot, sha)

    def test_full_rerun_reconciles_every_execution(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        self.latest.update(run_attempt=2, conclusion="success")
        current = [dict(job, run_attempt=2, conclusion="success", steps=[]) for job in self.jobs]
        history = [job.copy() for job in reversed(current)]
        checks["test"].update(conclusion="success")
        prefix = f"repos/{repo}/actions/runs/10"
        reads[prefix + "/attempts/2/jobs?per_page=100"] = dict(jobs=current, total_count=len(current))
        reads[prefix + "/jobs?filter=all&per_page=100"] = dict(jobs=history, total_count=len(history))
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__):
            gate._attest_checks(snapshot, sha)
            for view, jobs in (("attempt", current), ("history", history)):
                for job in jobs:
                    with self.subTest(view=view, name=job["name"]), patch.dict(
                        job, status="in_progress", conclusion=None
                    ):
                        with self.assertRaises(ChecksPending):
                            gate._attest_checks(snapshot, sha)
                        with patch.dict(job, steps=[dict(conclusion="failure")]), self.assertRaisesRegex(
                            GateError, "failed:"
                        ):
                            gate._attest_checks(snapshot, sha)

    def test_selective_rerun_requires_latest_same_run_evidence(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        self.latest.update(run_attempt=3, conclusion="success")
        prefix = f"repos/{repo}/actions/runs/10"

        def rerun(job, attempt, number):
            return dict(job, id=number, run_attempt=attempt, conclusion="success", steps=[],
                        check_run_url=f"https://api.github.com/repos/{repo}/check-runs/{number}")

        lint = rerun(self.jobs[1], 2, 8)
        worker = rerun(self.r8, 3, 9)
        aggregate = rerun(self.jobs[-1], 3, 10)
        current = dict(jobs=[worker, aggregate], total_count=2)
        rows = [lint, *self.jobs, worker.copy(), aggregate.copy()]
        history = dict(jobs=rows, total_count=len(rows))
        reads[prefix + "/attempts/3/jobs?per_page=100"] = current
        reads[prefix + "/jobs?filter=all&per_page=100"] = history
        latest = dict(checks["lint"], id=8)
        snapshot["checks"].extend([latest, dict(checks["test"], id=10, conclusion="success")])
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__) as api:
            with self.subTest(case="retained siblings"):
                gate._attest_checks(snapshot, sha)
                self.assertEqual(api.call_count, 3)
            for row in (*rows[-2:], worker, aggregate):
                with self.subTest(failed_step=row["name"]), patch.dict(row, steps=[dict(conclusion="failure")]):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
                with self.subTest(lag=row["name"]), patch.dict(row, status="in_progress", conclusion=None), self.assertRaises(ChecksPending):
                    gate._attest_checks(snapshot, sha)
            with patch.dict(lint, steps=[dict(conclusion="failure")]), self.assertRaisesRegex(GateError, "failed: lint"):
                gate._attest_checks(snapshot, sha)
            with patch.dict(lint, conclusion="failure"), self.assertRaisesRegex(GateError, "failed: lint"):
                gate._attest_checks(snapshot, sha)
            with patch.dict(latest, conclusion="failure"), self.assertRaisesRegex(GateError, "failed: lint"):
                gate._attest_checks(snapshot, sha)
            with patch.dict(latest, id=99), self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)
            for change in (dict(run_id=11), dict(run_attempt=4), dict(head_sha="f" * 40),
                           dict(check_run_url=""), dict(run_attempt=3)):
                with self.subTest(change=change), patch.dict(lint, change), self.assertRaises(GateError):
                    gate._attest_checks(snapshot, sha)
            for invalid in (rows[:-1], rows[:3] + rows[4:], rows + [lint],
                            rows + [rerun(lint, 2, 11)], rows + [rerun(worker, 1, 8)]):
                with self.subTest(ids=[j["id"] for j in invalid]), patch.dict(
                    history, jobs=invalid, total_count=len(invalid)
                ), self.assertRaises(GateError):
                    gate._attest_checks(snapshot, sha)
            with patch.dict(history, total_count=101), self.assertRaises(GateError):
                gate._attest_checks(snapshot, sha)
            for row in rows[-2:]:
                with self.subTest(history_failure=row["name"]), patch.dict(row, conclusion="failure"):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
            with patch.dict(current, jobs=[worker], total_count=1), self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)
            with patch.dict(current, jobs=[worker], total_count=1), patch.dict(
                rows[-1], steps=[dict(conclusion="failure")]
            ), self.assertRaisesRegex(GateError, "failed: test"):
                gate._attest_checks(snapshot, sha)
            with patch.dict(self.latest, conclusion="failure"), self.assertRaises(GateError):
                gate._attest_checks(snapshot, sha)
            replacement = rerun(lint, 3, 11)
            current.update(jobs=[worker, aggregate, replacement], total_count=3)
            history.update(jobs=rows + [replacement], total_count=len(rows) + 1)
            with self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)
            snapshot["checks"].append(dict(latest, id=11))
            with patch.dict(latest, conclusion="failure"), patch.dict(lint, conclusion="failure"):
                gate._attest_checks(snapshot, sha)

    def test_release_waits_across_recovery_until_fresh_aggregate(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        client = gate.client
        aggregate = checks["test"]
        with patch.object(client, "_api_json", side_effect=reads.__getitem__):
            annotation_path = f"repos/{repo}/check-runs/6/annotations?per_page=100"
            with patch.dict(reads, {annotation_path: []}):
                with self.assertRaises(ChecksPending):
                    gate._attest_checks(snapshot, sha)
                with patch.dict(self.jobs[-2], conclusion="failure"):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
            with self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)  # schedule beats recovery
            unexpected = dict(name="Checkout", conclusion="failure")
            for job in self.jobs:
                with self.subTest(lagging_failure=job["name"]), patch.dict(
                    self.jobs[-1], status="in_progress", conclusion=None
                ), patch.dict(job, steps=[unexpected]), self.assertRaisesRegex(GateError, "failed:"):
                    gate._attest_checks(snapshot, sha)

            jobs = {job["name"]: job for job in self.jobs}
            for name, other in (("lint", "build"), ("build", "lint")):
                for status in ("queued", "in_progress"):
                    with self.subTest(sibling=name, status=status), patch.dict(jobs[name], status=status, conclusion=None):
                        with patch.dict(self.latest, status="in_progress", conclusion=None), self.assertRaises(ChecksPending):
                            gate._attest_checks(snapshot, sha)
                        for failed in (other, "test-shard (r8)"):
                            with patch.dict(jobs[failed], conclusion="failure"), self.assertRaisesRegex(GateError, "failed: test"):
                                gate._attest_checks(snapshot, sha)

            for status in ("queued", "in_progress"):
                for source, record in (("checks", aggregate), ("jobs", self.jobs[-1])):
                    with self.subTest(lag=source, status=status), patch.dict(record, status=status, conclusion=None):
                        with self.assertRaises(ChecksPending):
                            gate._attest_checks(snapshot, sha)
                with patch.dict(aggregate, status=status, conclusion=None), patch.dict(
                    self.annotations[0], message="Cancelled by user"
                ):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
            for conflict in ("success", "cancelled", "skipped"):
                with self.subTest(conflict=conflict), patch.dict(aggregate, conclusion=conflict):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
            with patch.dict(aggregate, id=1, conclusion="success"):
                with self.assertRaises(ChecksPending):
                    gate._attest_checks(snapshot, sha)  # original check not visible yet
            checks["lint"]["conclusion"] = "failure"
            with self.assertRaisesRegex(GateError, "failed: lint"):
                gate._attest_checks(snapshot, sha)
            checks["lint"]["conclusion"] = "success"
            with patch.dict(self.annotations[0], message="Cancelled by user"):
                with self.assertRaisesRegex(GateError, "failed: test"):
                    gate._attest_checks(snapshot, sha)
            self.assertEqual(len(self.replay()), 1)
            stale = dict(aggregate, id=1, conclusion="success")
            snapshot["checks"].append(stale)
            self.latest.update(run_attempt=2, status="in_progress", conclusion=None)
            page = dict(total_count=0, jobs=[])
            reads[f"repos/{repo}/actions/runs/10/jobs?filter=all&per_page=100"] = page
            reads[f"repos/{repo}/actions/runs/10/attempts/2/jobs?per_page=100"] = page
            with self.subTest(case="queued"), self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)  # replacement not yet scheduled
            replacement = dict(self.jobs[-1], id=8, run_attempt=2,
                               check_run_url=f"https://api.github.com/repos/{repo}/check-runs/8")
            page.update(total_count=1, jobs=[replacement])
            current = dict(aggregate, id=8)
            snapshot["checks"].append(current)
            for order in range(2):
                snapshot["checks"].reverse()
                with self.subTest(order=order), self.assertRaisesRegex(GateError, "failed: test"):
                    gate._attest_checks(snapshot, sha)
            for source, record in (("checks", current), ("jobs", replacement)):
                with self.subTest(retry_lag=source), patch.dict(record, status="in_progress", conclusion=None):
                    with self.assertRaisesRegex(GateError, "failed: test"):
                        gate._attest_checks(snapshot, sha)
            with patch.dict(current, status="in_progress", conclusion=None), patch.dict(
                replacement, status="in_progress", conclusion=None
            ), self.assertRaisesRegex(GateError, "failed: test"):
                gate._attest_checks(snapshot, sha)
            replacement.update(conclusion="success", steps=[])
            snapshot["checks"].remove(current)
            with self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)
            current.update(conclusion="success")
            snapshot["checks"].append(current)
            with patch.dict(replacement, status="in_progress", conclusion=None):
                with self.assertRaises(ChecksPending):
                    gate._attest_checks(snapshot, sha)
            for change in (dict(run_attempt=1), dict(run_id=11), dict(head_sha="f" * 40),
                           dict(check_run_url="https://api.github.com/repos/other/repo/check-runs/8")):
                with self.subTest(change=change), patch.dict(replacement, change):
                    with self.assertRaisesRegex(GateError, "binding"):
                        gate._attest_checks(snapshot, sha)
            stale.update(conclusion="skipped")
            with self.assertRaises(ChecksPending):  # incomplete rerun cannot inherit siblings
                gate._attest_checks(snapshot, sha)

    def test_all_prerequisites_can_lag_but_cannot_hide_failures(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__):
            for job in self.jobs[:-1]:
                for status in ("requested", "pending", "queued", "waiting", "in_progress"):
                    with self.subTest(job=job["name"], status=status), patch.dict(
                        job, status=status, conclusion=None, completed_at=None
                    ):
                        with self.assertRaises(ChecksPending):
                            gate._attest_checks(snapshot, sha)
                        for other in self.jobs[:-1]:
                            if other is not job:
                                with patch.dict(other, conclusion="failure"), self.assertRaisesRegex(GateError, "failed: test"):
                                    gate._attest_checks(snapshot, sha)
                        with patch.dict(job, run_id=11), self.assertRaisesRegex(GateError, "binding"):
                            gate._attest_checks(snapshot, sha)
                        with patch.dict(job, steps=[dict(conclusion="failure")]), self.assertRaisesRegex(GateError, "failed: test"):
                            gate._attest_checks(snapshot, sha)
            with self.assertRaises(ChecksPending):
                gate._attest_checks(snapshot, sha)

    def test_green_aggregate_requires_successful_prerequisites(self):
        from unittest.mock import patch
        from release_pr_auto_merge import ChecksPending, GateError

        self.latest.update(conclusion="success")
        self.jobs[-1].update(conclusion="success", steps=[])
        self.r8.update(conclusion="success", steps=[])
        gate, snapshot, checks, reads, repo, sha = self.release_fixture()
        with patch.object(gate.client, "_api_json", side_effect=reads.__getitem__):
            for job in self.jobs[:-1]:
                with self.subTest(name=job["name"]):
                    with patch.dict(job, status="in_progress", conclusion=None), self.assertRaises(ChecksPending):
                        gate._attest_checks(snapshot, sha)
                    with patch.dict(job, conclusion="failure"), self.assertRaisesRegex(GateError, "failed:"):
                        gate._attest_checks(snapshot, sha)
            for job in self.jobs:
                with self.subTest(failed_step=job["name"]), patch.dict(job, steps=[dict(conclusion="failure")]):
                    with self.assertRaisesRegex(GateError, "failed:"):
                        gate._attest_checks(snapshot, sha)
            gate._attest_checks(snapshot, sha)

    def test_recovery_rereads_only_incomplete_jobs_before_live_checks(self):
        complete = dict(total_count=7, jobs=self.jobs)
        for job in self.jobs:
            delayed = dict(job, conclusion=None, status="in_progress", completed_at=None)
            partial = dict(total_count=7, jobs=[delayed if j is job else j for j in self.jobs])
            with self.subTest(name=job["name"]):
                self.assertEqual(len(self.replay(job_pages=iter([partial, partial, complete]))), 1)
                self.assertEqual(self.replay(job_pages=iter([partial] * 3)), [])
        missing = dict(total_count=6, jobs=self.jobs[1:])
        self.assertEqual(len(self.replay(job_pages=iter([missing, complete]))), 1)
        self.pr["state"] = "closed"
        self.assertEqual(self.replay(job_pages=iter([missing, complete])), [])

    def test_privilege_isolation(self):
        self.assertNotIn("uses:", self.job)
        self.assertNotIn("statuses: write", self.job)
        self.assertEqual(self.workflow.count("actions: write"), 1)
        self.assertIn("github.event_name == 'workflow_run'", self.job)
        self.assertIn("github.ref == 'refs/heads/master'", self.job)
        self.assertIn("startsWith(github.event.workflow_run.head_branch, 'release-please--')",
                      self.workflow.split("  resolve:")[1])


class PendingRecoveryTests(unittest.TestCase):
    def setUp(self):
        # Reuse the status API fixture and execute the actual workflow shells.
        from test_release_pr_auto_merge import ReadinessEvents, WORKFLOW
        self.events = ReadinessEvents()
        self.addCleanup(self.events.doCleanups)
        self.events.setUp()
        self.workflow = WORKFLOW

    def test_duplicate_pending_event_preserves_deadline_and_single_result(self):
        path = self.events.dir / 'statuses'
        self.events.status('pending', 21500)
        original = path.read_bytes()
        for _ in range(2):
            self.events.step('Mark release provenance pending', EVENT_NAME='pull_request_target')
            self.assertEqual(path.read_bytes(), original)
        self.events.step('Publish exact-head release provenance result', RESULT='ready', OUTCOME='success')
        self.assertFalse(self.recover())
        self.assertEqual(self.events.posts.read_text(), 'success\n')


    def recover(self, rc=0, **env):
        self.assertIn('PREFLIGHT: *validate_head', self.workflow)
        return self.events.step('Attest exact release head without merging', rc=rc,
                                GITHUB_EVENT_NAME='pull_request_target', **env)

    def test_stale_after_wait_stops_before_second_attempt(self):
        gh = self.events.dir / 'gh'
        gh.write_text(gh.read_text().replace('set -eu', 'set -eu\nif [ -f moved ]; then PAGES="[[]]"; fi'))
        for tool, body in [('sleep', 'touch moved'), ('python3', 'echo call >> calls; exit 75')]:
            path = self.events.dir / tool
            path.write_text('#!/bin/bash -e\n' + body + '\n')
            path.chmod(0o755)
        self.events.step('Attest exact release head without merging', GITHUB_EVENT_NAME='pull_request_target')
        self.assertEqual(len((self.events.dir / 'calls').read_text().splitlines()), 1)

    def test_deadline_crossed_during_validation_cannot_return_ready(self):
        for tool, body in [('date', 'if [ -f late ]; then echo 4102444800; else /bin/date +%s; fi'),
                           ('python3', 'touch late')]:
            path = self.events.dir / tool
            path.write_text('#!/bin/bash -e\n' + body + '\n')
            path.chmod(0o755)
        self.assertNotEqual(self.recover().get('state'), 'ready')
        self.events.step('Publish exact-head release provenance result', RESULT='ready', OUTCOME='success', rc=1)
        self.assertEqual(self.events.posts.read_text(), 'failure\n')

    def test_short_remaining_window_caps_validation_and_keeps_pending(self):
        self.events.status('pending', 21500)
        for tool, body in [('sleep', 'exit 98'), ('python3', 'exit 75')]:
            path = self.events.dir / tool
            path.write_text('#!/bin/bash -e\n' + body + '\n')
            path.chmod(0o755)
        self.assertEqual(self.recover(), {'state': 'waiting'})
        limits = (self.events.dir / 'limits').read_text().splitlines()
        self.assertIn('30 gh', limits)
        self.assertEqual(limits[-1].split()[1], 'python3')
        self.assertLessEqual(int(limits[-1].split()[0]), 95)
        self.events.step('Publish exact-head release provenance result', RESULT='waiting', OUTCOME='success')
        self.assertEqual(self.events.posts.read_text(), '')

    def test_replacement_pending_cannot_extend_original_window(self):
        self.events.status('pending', 21000)
        original = self.events.step('Validate pending release head')['expires']
        self.events.status('pending')
        self.assertFalse(self.recover(EXPIRES=original))
        self.events.step('Publish exact-head release provenance result', EXPIRES=original,
                         RESULT='ready', OUTCOME='success')
        self.assertEqual(self.events.posts.read_text(), '')

    def test_ready_after_two_hours_without_completion_event(self):
        import time
        start = int(time.time())
        clock = self.events.dir / 'clock'
        clock.write_text(str(start))
        for tool, body in [('date', 'cat clock'),
                           ('sleep', 'test "$1" = 300; echo $(( $(cat clock) + $1 )) > clock'),
                           ('python3', '(( $(cat clock) >= READY_AT )) || exit 75')]:
            path = self.events.dir / tool
            path.write_text('#!/bin/bash -e\n' + body + '\n')
            path.chmod(0o755)
        ready = start + 125 * 60
        result = self.recover(READY_AT=str(ready))
        self.assertEqual(result, {'state': 'ready'})
        self.assertEqual(int(clock.read_text()), ready)
        self.events.step('Publish exact-head release provenance result', RESULT=result['state'], OUTCOME='success')
        self.assertEqual(self.events.posts.read_text(), 'success\n')

    def test_delayed_ready_without_completion_event(self):
        for tool, body in [('sleep', ':'), ('python3', '''
            test "$*" = ".github/scripts/release_pr_auto_merge.py --pr-number 42 --expected-head $HEAD_SHA --dry-run --once"
            if [ ! -f called ]; then touch called; exit 75; fi
            exit "$FINAL"''')]:
            path = self.events.dir / tool
            path.write_text('#!/bin/bash -e\n' + body + '\n')
            path.chmod(0o755)
        self.assertEqual(self.recover(FINAL='1', rc=1), {})
        (self.events.dir / 'called').unlink()
        self.assertEqual(self.recover(FINAL='0'), {'state': 'ready'})
        self.events.step('Publish exact-head release provenance result', RESULT='ready', OUTCOME='success')
        self.assertEqual(self.events.posts.read_text(), 'success\n')

    def test_recovery_stops_before_validator_on_stale_terminal_or_expired_head(self):
        for state, age in [('failure', 0), ('success', 0), ('pending', 21600), (None, 0)]:
            self.events.status(state, age)
            self.assertFalse(self.recover())
        self.events.status('pending')
        self.events.pr['head']['sha'] = 'b' * 40
        self.assertFalse(self.recover())
        self.assertEqual(self.events.posts.read_text(), '')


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
            "test_codeql_trace.py",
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

    def test_ci_setup_avoids_redundant_work(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        classifier, workers = ci.split("\n  lint:\n", 1)
        self.assertIn("sparse-checkout: .github/scripts/classify_production_ci.py", classifier)
        self.assertIn("sparse-checkout-cone-mode: false", classifier)
        self.assertNotIn("sparse-checkout", workers)
        self.assertNotIn("cache: gradle", workers)
        self.assertNotIn("gradle/gradle-build-action", workers)
        self.assertEqual(workers.count("uses: gradle/actions/setup-gradle@"), 3)

    def test_only_r8_samples_resources_and_preserves_gradle_status(self):
        ci = (ROOT / ".github/workflows/ci.yml").read_text(encoding="utf-8")
        shard = ci.split("  test-shard:\n", 1)[1].split("\n  test:\n", 1)[0]
        self.assertIn("timeout-minutes: 60\n", shard)
        script = shard.split("Run ${{ matrix.name }} tests", 1)[1].split("run: |\n", 1)[1]
        for name, status in (("r8", 19), ("r8", 0), ("sdk", 0), ("proguard", 0)):
            with self.subTest(name=name, status=status), tempfile.TemporaryDirectory() as tmp:
                task = shard.split(f"- name: {name}\n", 1)[1].split("tasks: ", 1)[1].splitlines()[0]
                shell = script.replace("${{ matrix.name }}", name).replace("${{ matrix.tasks }}", task)
                import textwrap
                shell = textwrap.dedent(shell)
                if status:
                    shell = shell.replace("idle_seconds=300", "idle_seconds=0.05")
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
                self.assertEqual(result.stdout.count("gradle " + task), 1)
                self.assertEqual(result.stderr.count("R8: no Gradle output"), int(bool(status)))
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
        self.assertIn("ref: refs/heads/master", workflow)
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
