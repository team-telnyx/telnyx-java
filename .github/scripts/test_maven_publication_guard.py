import sys
import subprocess
import base64
import contextlib
import io
import json
import os
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from unittest.mock import patch
import tempfile
import zipfile
import unittest
from pathlib import Path

SCRIPT_DIR = Path(__file__).resolve().parent
REPOSITORY_ROOT = SCRIPT_DIR.parents[1]
PUBLISH_WORKFLOW = REPOSITORY_ROOT / ".github/workflows/publish-sonatype.yml"
sys.path.insert(0, str(SCRIPT_DIR))

import maven_publication_guard as guard


class PortalBoundaryTest(unittest.TestCase):
    deployment_id = '28570f16-da32-4c14-bd2e-c1acc0782365'

    @contextlib.contextmanager
    def portal(self, replies):
        requests = []
        test = self

        class Handler(BaseHTTPRequestHandler):
            def do_POST(self):
                body = self.rfile.read(int(self.headers.get('Content-Length', 0)))
                requests.append((self.path, dict(self.headers), body))
                code, payload = replies.pop(0)
                self.send_response(code)
                self.send_header('Location', '/credential-leak')
                self.end_headers()
                self.wfile.write(payload)

            def log_message(self, *_args):
                pass

        server = ThreadingHTTPServer(('127.0.0.1', 0), Handler)
        worker = threading.Thread(target=server.serve_forever, daemon=True)
        worker.start()
        try:
            with patch.object(guard, 'PORTAL_BASE', f'http://127.0.0.1:{server.server_port}', create=True):
                yield requests
        finally:
            server.shutdown()
            server.server_close()
            worker.join()

    def status(self, state, **extra):
        return 200, json.dumps(dict(deploymentId=self.deployment_id, deploymentState=state, **extra)).encode()

    def deploy(self, tmp):
        bundle = Path(tmp) / 'bundle.zip'
        bundle.write_bytes(b'local-fixture-zip')
        receipt = Path(tmp) / 'receipt.json'
        output = io.StringIO()
        with patch.dict(os.environ, {'SONATYPE_USERNAME': 'fixture-user', 'SONATYPE_PASSWORD': 'fixture-password'}), contextlib.redirect_stdout(output):
            result = guard.main(['deploy', str(bundle), '--receipt', str(receipt), '--timeout-seconds', '2', '--interval-seconds', '0'])
        return result, json.loads(receipt.read_text()), output.getvalue()

    def test_existing_receipt_prevents_another_upload(self):
        with tempfile.TemporaryDirectory() as tmp, self.portal([]) as requests:
            (Path(tmp) / 'receipt.json').write_text('{}')
            with self.assertRaisesRegex(guard.GuardError, 'receipt'):
                self.deploy(tmp)
            self.assertEqual([], requests)

    def test_receipt_write_failure_still_logs_id_without_retry(self):
        replies = [(201, self.deployment_id.encode())]
        with tempfile.TemporaryDirectory() as tmp, self.portal(replies) as requests:
            output = io.StringIO()
            with patch.object(Path, 'write_text', side_effect=OSError('disk failure')), contextlib.redirect_stdout(output):
                with self.assertRaisesRegex(guard.GuardError, 'receipt'):
                    bundle = Path(tmp) / 'bundle.zip'
                    bundle.write_bytes(b'fixture')
                    with patch.dict(os.environ, {'SONATYPE_USERNAME': 'fixture-user', 'SONATYPE_PASSWORD': 'fixture-password'}):
                        guard.deploy_bundle(bundle, Path(tmp) / 'receipt.json', 2, 0)
            self.assertIn(self.deployment_id, output.getvalue())
            self.assertEqual(1, len(requests))

    def test_malformed_http_cannot_expose_credentials(self):
        import http.client
        for error in (http.client.BadStatusLine('fixture-password'), http.client.IncompleteRead(b'fixture-password')):
            with tempfile.TemporaryDirectory() as tmp:
                with patch('urllib.request.OpenerDirector.open', side_effect=error):
                    with self.assertRaises(guard.GuardError) as caught:
                        self.deploy(tmp)
                    self.assertNotIn('fixture-password', str(caught.exception))

    def test_receipt_destination_is_checked_before_upload(self):
        with tempfile.TemporaryDirectory() as tmp, self.portal([]) as requests:
            bundle = Path(tmp) / 'bundle.zip'
            bundle.write_bytes(b'fixture')
            with patch.dict(os.environ, {'SONATYPE_USERNAME': 'fixture-user', 'SONATYPE_PASSWORD': 'fixture-password'}):
                with self.assertRaisesRegex(guard.GuardError, 'receipt'):
                    guard.deploy_bundle(bundle, Path(tmp) / 'missing' / 'receipt.json', 2, 0)
            self.assertEqual([], requests)

    def test_transport_failure_never_retries_upload(self):
        with tempfile.TemporaryDirectory() as tmp:
            with patch('urllib.request.OpenerDirector.open', side_effect=TimeoutError('fixture-password')) as request:
                with self.assertRaisesRegex(guard.GuardError, 'do not re-upload'):
                    self.deploy(tmp)
                self.assertEqual(1, request.call_count)

    def test_terminal_failures_are_safe_and_preserve_receipt(self):
        token = base64.b64encode(b'fixture-user:fixture-password').decode()
        for state in ('FAILED', 'VALIDATED', 'SURPRISE'):
            with self.subTest(state=state):
                errors = {'component': ['bad signature fixture-password ' + token + '\n::error::injected']}
                replies = [(201, self.deployment_id.encode()), self.status(state, errors=errors)]
                with self.portal(replies) as requests, tempfile.TemporaryDirectory() as tmp:
                    with self.assertRaises(guard.GuardError) as caught:
                        self.deploy(tmp)
                    receipt = (Path(tmp) / 'receipt.json').read_text()
                    self.assertIn(self.deployment_id, receipt)
                    self.assertIn(state if state != 'SURPRISE' else 'UPLOADED', receipt)
                    if state == 'FAILED':
                        self.assertIn('bad signature', receipt)
                    for forbidden in ('fixture-password', token, '\n::error::injected'):
                        self.assertNotIn(forbidden, receipt + str(caught.exception))
                    self.assertEqual(2, len(requests))

    def test_invalid_upload_or_status_responses_fail_without_retry(self):
        cases = [
            [(401, b'fixture-password')],
            [(302, b'redirect')],
            [(500, b'fixture-password')],
            [(201, b'not-an-id')],
            [(201, self.deployment_id.encode()), (200, b'<html>fixture-password</html>')],
            [(201, self.deployment_id.encode()), (200, b'[]')],
            [(201, self.deployment_id.encode()), (200, b'{}')],
            [(201, self.deployment_id.encode()), (200, json.dumps({'deploymentId': 'wrong', 'deploymentState': 'PUBLISHED'}).encode())],
        ]
        for replies in cases:
            with self.subTest(replies=replies), self.portal(replies.copy()) as requests, tempfile.TemporaryDirectory() as tmp:
                with self.assertRaises(guard.GuardError) as caught:
                    self.deploy(tmp)
                self.assertNotIn('fixture-password', str(caught.exception))
                self.assertEqual(1, sum(path.startswith('/upload') for path, _, _ in requests))
                self.assertFalse(any('credential-leak' in path for path, _, _ in requests))

    def test_upload_receipt_and_polling_use_actual_http_contract(self):
        self.assertTrue(hasattr(guard, 'PORTAL_BASE'), 'Portal upload/status support missing')
        replies = [(201, self.deployment_id.encode()), self.status('PENDING'), self.status('PUBLISHING'), self.status('PUBLISHED')]
        with self.portal(replies) as requests, tempfile.TemporaryDirectory() as tmp:
            result, receipt, output = self.deploy(tmp)
        self.assertEqual(0, result)
        self.assertEqual(self.deployment_id, receipt['deploymentId'])
        self.assertEqual('PUBLISHED', receipt['deploymentState'])
        self.assertEqual('/upload?publishingType=AUTOMATIC', requests[0][0])
        self.assertIn(b'name="bundle"; filename="bundle.zip"', requests[0][2])
        self.assertIn(b'local-fixture-zip', requests[0][2])
        for path, headers, body in requests[1:]:
            self.assertEqual('/status?id=' + self.deployment_id, path)
            self.assertEqual(b'', body)
            self.assertEqual('Bearer ' + base64.b64encode(b'fixture-user:fixture-password').decode(), headers['Authorization'])
        self.assertIn(self.deployment_id, output)
        self.assertNotIn('fixture-password', output)


class GradleBoundaryTest(unittest.TestCase):
    @unittest.skipUnless(os.environ.get('JAVA_PUBLICATION_GRADLE_TEST') == '1', 'opt-in offline integration (requires cached pinned plugins/wrapper, JDK and GPG)')
    def test_pinned_plugin_stages_signed_artifacts_without_central_tasks(self):
        with tempfile.TemporaryDirectory() as tmp, contextlib.ExitStack() as cleanup:
            root = Path(tmp)
            publication = root / 'publication'
            guard.main(['prepare', str(publication)])
            home = root / 'gnupg'
            home.mkdir(mode=0o700)
            # Do not pass real publication credentials or Actions OIDC tokens.
            env = {name: os.environ[name] for name in
                   ('PATH', 'HOME', 'JAVA_HOME', 'GRADLE_USER_HOME', 'TMPDIR', 'SYSTEMROOT')
                   if name in os.environ}
            env.update(GNUPGHOME=str(home), PUBLICATION_DIRECTORY=str(publication))
            cleanup.callback(subprocess.run, ['gpgconf', '--homedir', str(home), '--kill', 'gpg-agent'],
                             env=env, capture_output=True, timeout=30)
            generated = subprocess.run(['gpg', '--batch', '--pinentry-mode', 'loopback', '--passphrase', '', '--quick-generate-key', 'Local fixture <fixture@example.invalid>', 'rsa2048', 'sign', '1d'], env=env, capture_output=True, timeout=30)
            self.assertEqual(0, generated.returncode, generated.stderr.decode())
            exported = subprocess.run(['gpg', '--batch', '--armor', '--export-secret-keys'], env=env, capture_output=True, check=True, timeout=30)
            env['FIXTURE_SIGNING_KEY'] = exported.stdout.decode()
            (root / 'settings.gradle').write_text("rootProject.name = 'fixture'\n")
            (root / 'build.gradle').write_text('''
plugins {
    id 'java-library'
    id 'com.vanniktech.maven.publish' version '0.28.0'
    id 'dev.sigstore.sign' version '2.2.0'
}
group = 'com.telnyx.sdk'
version = '0.0.0'
ext.signingInMemoryKey = System.getenv('FIXTURE_SIGNING_KEY')
mavenPublishing {
    signAllPublications()
    publishToMavenCentral(com.vanniktech.maven.publish.SonatypeHost.CENTRAL_PORTAL)
}
''')
            command = [str(REPOSITORY_ROOT / 'gradlew'), '-p', str(root), '-I', str(publication / 'publish.init.gradle'), '--offline', '--no-daemon', '--no-configuration-cache', '--console=plain']
            def run(*args):
                return subprocess.run(command + list(args), env=env, capture_output=True, text=True, timeout=180)
            graph = run('publishAllPublicationsToPublicationBundleRepository', '--dry-run')
            self.assertEqual(0, graph.returncode, graph.stdout + graph.stderr)
            graph_tasks = [line.split()[0] for line in graph.stdout.splitlines() if line.startswith(':')]
            self.assertIn(':signMavenPublication', graph_tasks)
            self.assertIn(':sigstoreSignMavenPublication', graph_tasks)
            local_publish = ':publishMavenPublicationToPublicationBundleRepository'
            self.assertIn(local_publish, graph_tasks)
            for signing_task in (':signMavenPublication', ':sigstoreSignMavenPublication'):
                self.assertLess(graph_tasks.index(signing_task), graph_tasks.index(local_publish))
            self.assertFalse(any('Sonatype' in task or 'MavenCentral' in task for task in graph_tasks), graph_tasks)
            self.assertFalse(any((publication / 'repository').rglob('*.asc')))
            print('Offline Gradle graph: ' + ', '.join(graph_tasks))
            # Sigstore's actual OIDC/network signing needs Actions. PGP and all
            # public Maven publishing tasks run locally; only Sigstore is disabled.
            with (root / 'build.gradle').open('a') as build:
                # 2.2.0 exposes SigstoreSignFilesTask, not sigstore.signWith:
                # sigstore-java/v2.2.0/sigstore-gradle/sigstore-gradle-sign-base-plugin/
                # src/main/kotlin/dev/sigstore/sign/SigstoreSignExtension.kt
                build.write("\ntasks.withType(dev.sigstore.sign.tasks.SigstoreSignFilesTask).configureEach { enabled = false }\n")
            staged = run('publishAllPublicationsToPublicationBundleRepository')
            self.assertEqual(0, staged.returncode, staged.stdout + staged.stderr)
            self.assertIn('> Task :sigstoreSignMavenPublication SKIPPED', staged.stdout)
            self.assertFalse(any((publication / 'repository').rglob('*.sigstore.json')))
            artifacts = sorted((publication / 'repository').rglob('*.asc'))
            self.assertEqual(
                {'fixture-0.0.0' + suffix + '.asc' for suffix in
                 ('.jar', '-sources.jar', '-javadoc.jar', '.pom', '.module')},
                {signature.name for signature in artifacts},
            )
            for signature in artifacts:
                verified = subprocess.run(['gpg', '--verify', str(signature), str(signature)[:-4]], env=env, capture_output=True, timeout=30)
                self.assertEqual(0, verified.returncode, verified.stderr.decode())
            print(f'Local publication: {len(artifacts)} PGP signatures verified; Sigstore task skipped, no Sigstore bundles fabricated')
            forbidden = run('publishAndReleaseToMavenCentral', '--dry-run')
            self.assertNotEqual(0, forbidden.returncode)
            self.assertIn('Refusing non-local publication task', forbidden.stdout + forbidden.stderr)


class WorkflowGateTest(unittest.TestCase):
    def test_fresh_runner_checks_prior_intent_before_upload(self):
        workflow = PUBLISH_WORKFLOW.read_text()
        gate = workflow.split('      - name: Check for prior upload attempts', 1)[1].split('      - name:', 1)[0]
        shell = '\n'.join(line[10:] for line in gate.split('        run: |\n', 1)[1].splitlines())
        self.assertLess(workflow.index('Record upload intent'), workflow.index('id: portal'))
        self.assertIn("id: postflight\n        if: steps.portal.outcome == 'success'", workflow)
        for event, attempt, count, reviewed, allowed in (
            ('release', '1', '0', '', True), ('release', '1', '1', '', False),
            ('release', '1', 'unknown', '', False), ('release', '2', '0', '', False),
            ('workflow_dispatch', '1', '1', '', False),
            ('workflow_dispatch', '1', '0', '0', True),
            ('workflow_dispatch', '1', '2', '1', False),
            ('workflow_dispatch', '1', '1', '1', True),
            ('workflow_dispatch', '2', '1', '1', False),
        ):
            with self.subTest(event=event, attempt=attempt, count=count, reviewed=reviewed):
                env = dict(os.environ, GITHUB_RUN_ATTEMPT=attempt, GITHUB_EVENT_NAME=event,
                           GITHUB_REPOSITORY='org/sdk', RELEASE_TAG='v1.0.0', REVIEWED=reviewed,
                           ARTIFACTS=json.dumps([{'artifacts': [{'id': i + 1} for i in range(int(count))]}])
                           if count.isdigit() else '[]')
                result = subprocess.run(['bash', '-c', 'gh() { echo "$ARTIFACTS"; }\n' + shell],
                                        env=env, capture_output=True)
                self.assertEqual(allowed, result.returncode == 0, result.stderr)

    def test_actual_final_gate_requires_build_portal_and_maven(self):
        workflow = PUBLISH_WORKFLOW.read_text()
        gate = workflow.split('      - name: Require a complete publication\n', 1)[1]
        shell = gate.split('        run: |\n', 1)[1]
        shell = '\n'.join(line[10:] for line in shell.splitlines())
        for build in ('success', 'failure', 'skipped'):
            for portal in ('success', 'failure', 'skipped'):
                for maven in ('success', 'failure', 'skipped'):
                    with self.subTest(build=build, portal=portal, maven=maven):
                        env = dict(os.environ, NEEDS_PUBLISH='true', GRADLE_OUTCOME=build,
                                   PORTAL_OUTCOME=portal, POSTFLIGHT_OUTCOME=maven)
                        result = subprocess.run(['bash', '-c', shell], env=env, capture_output=True)
                        self.assertEqual(build == portal == maven == 'success', result.returncode == 0)
        result = subprocess.run(['bash', '-c', shell], env=dict(os.environ, NEEDS_PUBLISH='false'), capture_output=True)
        self.assertEqual(0, result.returncode)

    def test_workflow_uses_local_build_and_persisted_portal_receipt(self):
        workflow = PUBLISH_WORKFLOW.read_text()
        self.assertNotIn('./gradlew publishAndReleaseToMavenCentral', workflow)
        self.assertIn('publishAllPublicationsToPublicationBundleRepository', workflow)
        self.assertIn('maven_publication_guard.py deploy', workflow)
        self.assertIn('maven_publication_guard.py bundle', workflow)
        self.assertIn('actions/upload-artifact@', workflow)
        self.assertIn('sonatype-deployment.json', workflow)


class MavenPublicationGuardTest(unittest.TestCase):
    def setUp(self):
        self.version = "6.86.0"
        self.urls = guard.expected_urls(self.version)

    def test_bundle_retains_complete_signed_inventory_and_excludes_metadata(self):
        with tempfile.TemporaryDirectory() as tmp:
            repo = Path(tmp) / "repository"
            for url in self.urls:
                path = repo / url.split('/maven2/', 1)[1]
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_bytes(b'fixture')
            (repo / 'maven-metadata.xml').write_text('metadata')
            bundle = Path(tmp) / 'bundle.zip'
            self.assertTrue(hasattr(guard, 'create_bundle'), 'local bundle preparation missing')
            guard.create_bundle(repo, self.version, bundle)
            with zipfile.ZipFile(bundle) as archive:
                self.assertEqual({url.split('/maven2/', 1)[1] for url in self.urls}, set(archive.namelist()))
                self.assertEqual(b'fixture', archive.read(archive.namelist()[0]))

    def test_bundle_rejects_missing_empty_symlink_and_extra_artifacts_before_writing(self):
        for fault in ('missing', 'empty', 'symlink', 'extra'):
            with self.subTest(fault=fault), tempfile.TemporaryDirectory() as tmp:
                repo = Path(tmp) / 'repository'
                for url in self.urls:
                    path = repo / url.split('/maven2/', 1)[1]
                    path.parent.mkdir(parents=True, exist_ok=True)
                    path.write_bytes(b'fixture')
                if fault == 'missing':
                    path.unlink()
                elif fault == 'empty':
                    path.write_bytes(b'')
                elif fault == 'symlink':
                    path.unlink()
                    path.symlink_to(Path(tmp) / 'outside')
                else:
                    (repo / 'stale.jar').write_bytes(b'stale')
                bundle = Path(tmp) / 'bundle.zip'
                with self.assertRaises(guard.GuardError):
                    guard.create_bundle(repo, self.version, bundle)
                self.assertFalse(bundle.exists())

    def test_prepare_cli_writes_local_only_init_and_refuses_reuse(self):
        with tempfile.TemporaryDirectory() as tmp:
            directory = Path(tmp) / 'publication'
            self.assertTrue(hasattr(guard, 'prepare_local'), 'local init preparation missing')
            self.assertEqual(0, guard.main(['prepare', str(directory)]))
            init = (directory / 'publish.init.gradle').read_text()
            self.assertIn('PublicationBundle', init)
            self.assertIn('PublishToMavenRepository', init)
            self.assertIn('taskGraph.whenReady', init)
            self.assertNotIn('publishLocal', init)
            with self.assertRaises(guard.GuardError):
                guard.main(['prepare', str(directory)])

    def test_absent_version_may_publish(self):
        state = guard.inspect_version(self.version, lambda _url: False)
        self.assertEqual("absent", state.classification)
        self.assertEqual(0, len(state.present))
        self.assertEqual(len(self.urls), len(state.missing))

    def test_complete_version_is_idempotent_success(self):
        state = guard.inspect_version(self.version, lambda _url: True)
        self.assertEqual("complete", state.classification)
        self.assertEqual(len(self.urls), len(state.present))
        self.assertEqual(0, len(state.missing))

    def test_partial_version_fails_closed_with_exact_inventory(self):
        first = self.urls[0]
        state = guard.inspect_version(self.version, lambda url: url == first)
        self.assertEqual("partial", state.classification)
        self.assertEqual((first,), state.present)
        self.assertIn(self.urls[1], state.missing)
        with self.assertRaisesRegex(guard.GuardError, "partially published") as caught:
            guard.require_publishable(state)
        self.assertIn(first, str(caught.exception))
        self.assertIn(self.urls[1], str(caught.exception))

    def test_wait_for_complete_retries_absent_state(self):
        calls = {"count": 0}

        def probe(_url):
            return calls["count"] >= 1

        def sleep(_seconds):
            calls["count"] += 1

        state = guard.wait_for_complete(
            self.version,
            probe,
            attempts=2,
            interval_seconds=0,
            sleep=sleep,
        )
        self.assertEqual("complete", state.classification)
        self.assertEqual(1, calls["count"])

    def test_wait_for_complete_rejects_partial_terminal_state(self):
        first = self.urls[0]
        with self.assertRaisesRegex(guard.GuardError, "partially published"):
            guard.wait_for_complete(
                self.version,
                lambda url: url == first,
                attempts=1,
                interval_seconds=0,
                sleep=lambda _seconds: None,
            )

    def test_network_failure_is_not_treated_as_absence(self):
        def probe(_url):
            raise guard.ProbeError("HTTP 503")

        with self.assertRaisesRegex(guard.ProbeError, "HTTP 503"):
            guard.inspect_version(self.version, probe)

    def test_version_must_be_exact_semver(self):
        for invalid in ("v6.86.0", "6.86", "6.86.0-SNAPSHOT", "../6.86.0"):
            with self.subTest(invalid=invalid):
                with self.assertRaisesRegex(guard.GuardError, "invalid release version"):
                    guard.expected_urls(invalid)

    def test_inventory_has_all_published_java_modules(self):
        self.assertEqual(
            (
                "telnyx",
                "telnyx-client-okhttp",
                "telnyx-core",
                "telnyx-lib",
                "telnyx-websocket",
            ),
            guard.MODULES,
        )

    def test_each_module_requires_primary_artifacts_signatures_and_sigstore_bundles(self):
        for module in guard.MODULES:
            prefix = f"{guard.MAVEN_BASE}/{module}/{self.version}/{module}-{self.version}"
            for suffix in guard.PRIMARY_SUFFIXES:
                with self.subTest(module=module, suffix=suffix):
                    self.assertIn(prefix + suffix, self.urls)
                    self.assertIn(prefix + suffix + ".asc", self.urls)
                    self.assertIn(prefix + suffix + ".sigstore.json", self.urls)

    def test_publish_workflow_bounds_memory_and_runtime(self):
        workflow = PUBLISH_WORKFLOW.read_text(encoding="utf-8")
        self.assertIn("runs-on: ubuntu-latest", workflow)
        self.assertIn("timeout-minutes: 60", workflow)
        self.assertIn("-Xmx12g", workflow)
        self.assertNotIn("-Xmx8g", workflow)
        self.assertIn("-Pkotlin.compiler.execution.strategy=in-process", workflow)
        self.assertIn("--no-daemon", workflow)

    def test_manual_recovery_uses_trusted_policy_and_attested_tag_source(self):
        workflow = PUBLISH_WORKFLOW.read_text(encoding="utf-8")
        self.assertIn('ref: master', workflow)
        self.assertIn('path: trusted-policy', workflow)
        self.assertIn('git merge-base --is-ancestor "${TAG_SHA}" origin/master', workflow)
        self.assertIn('ref: ${{ steps.source.outputs.sha }}', workflow)
        self.assertIn('working-directory: release-source', workflow)
        self.assertIn('GITHUB_EVENT_NAME', workflow)
        self.assertIn('refs/heads/master', workflow)

    def test_publish_workflow_preflights_and_postflights_immutable_coordinates(self):
        workflow = PUBLISH_WORKFLOW.read_text(encoding="utf-8")
        self.assertIn("maven_publication_guard.py preflight", workflow)
        self.assertIn("maven_publication_guard.py postflight", workflow)
        self.assertIn("needs_publish == 'true'", workflow)
        self.assertIn("All immutable coordinates already exist; retry is an idempotent no-op.", workflow)
        self.assertIn("POSTFLIGHT_OUTCOME", workflow)


if __name__ == "__main__":
    unittest.main()
