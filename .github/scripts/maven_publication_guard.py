#!/usr/bin/env python3
"""Fail-closed Maven Central publication state guard for Telnyx Java releases."""

from __future__ import annotations

import argparse
import base64
import http.client
import os
import shutil
import tempfile
import uuid
from pathlib import Path
import zipfile
import dataclasses
import json
import re
import sys
import time
import urllib.error
import urllib.request
from typing import Callable, Optional, Sequence, Tuple

MAVEN_BASE = "https://repo1.maven.org/maven2/com/telnyx/sdk"
MODULES = (
    "telnyx",
    "telnyx-client-okhttp",
    "telnyx-core",
    "telnyx-lib",
    "telnyx-websocket",
)
PRIMARY_SUFFIXES = (
    ".jar",
    "-sources.jar",
    "-javadoc.jar",
    ".module",
    ".pom",
)
VERSION_RE = re.compile(r"^[0-9]+\.[0-9]+\.[0-9]+$")


class GuardError(RuntimeError):
    """A deterministic fail-closed publication guard failure."""


class ProbeError(GuardError):
    """Maven Central could not be inspected authoritatively."""


@dataclasses.dataclass(frozen=True)
class CoordinateState:
    version: str
    present: Tuple[str, ...]
    missing: Tuple[str, ...]

    @property
    def classification(self) -> str:
        if not self.present:
            return "absent"
        if not self.missing:
            return "complete"
        return "partial"


def expected_urls(version: str) -> Tuple[str, ...]:
    if not VERSION_RE.fullmatch(version):
        raise GuardError("invalid release version: %s" % version)
    urls = []
    for module in MODULES:
        prefix = "%s/%s/%s/%s-%s" % (MAVEN_BASE, module, version, module, version)
        for suffix in PRIMARY_SUFFIXES:
            artifact = prefix + suffix
            urls.extend((artifact, artifact + ".asc", artifact + ".sigstore.json"))
    return tuple(urls)


def prepare_local(directory: Path) -> None:
    if directory.exists():
        raise GuardError('publication directory already exists; refusing stale artifacts')
    directory.mkdir(parents=True)
    (directory / 'repository').mkdir()
    # Ref: Gradle publishing_maven.html, public repository/task API; vanniktech
    # 0.28.0 MavenPublishBaseExtension wires signing on AbstractPublishToMaven.
    # Do NOT use -PpublishLocal: this SDK convention disables PGP signing there.
    (directory / 'publish.init.gradle').write_text('''
import org.gradle.api.publish.maven.tasks.PublishToMavenRepository

gradle.beforeProject { project ->
    project.pluginManager.withPlugin('maven-publish') {
        project.publishing.repositories.maven {
            name = 'PublicationBundle'
            url = new File(System.getenv('PUBLICATION_DIRECTORY'), 'repository').toURI()
        }
    }
}
// Reject accidental Central tasks before any task can schedule an upload in
// SonatypeRepositoryBuildService.close(). Only the file repository is allowed.
gradle.taskGraph.whenReady { graph ->
    graph.allTasks.each { task ->
        if (task.name.toLowerCase().contains('sonatype') ||
            task.name.toLowerCase().contains('mavencentral') ||
            (task instanceof PublishToMavenRepository && task.repository.name != 'PublicationBundle')) {
            throw new GradleException('Refusing non-local publication task: ' + task.path)
        }
    }
}
''', encoding='utf-8')


def create_bundle(repository: Path, version: str, bundle: Path) -> None:
    """Package the complete signed inventory, never stale versions or Maven metadata."""
    paths = [url.split('/maven2/', 1)[1] for url in expected_urls(version)]
    allowed = set(paths)
    checksums = ('.md5', '.sha1', '.sha256', '.sha512')
    for path in repository.rglob('*'):
        if path.is_symlink():
            raise GuardError('local repository contains a symlink')
        if path.is_dir():
            continue
        relative = path.relative_to(repository).as_posix()
        if path.name.startswith('maven-metadata.xml'):
            continue
        if relative not in allowed and not any(relative == item + suffix for item in allowed for suffix in checksums):
            raise GuardError('local repository contains unexpected artifacts')
    for path in paths:
        artifact = repository / path
        if not artifact.is_file() or artifact.stat().st_size == 0:
            raise GuardError('local signed publication inventory is incomplete: ' + path)
    # Match the plugin ZIP layout, retaining Gradle-generated checksums too.
    with zipfile.ZipFile(bundle, 'x', compression=zipfile.ZIP_DEFLATED) as archive:
        for path in sorted(repository.rglob('*')):
            if path.is_file() and not path.name.startswith('maven-metadata.xml'):
                archive.write(path, path.relative_to(repository).as_posix())


# Ref: https://central.sonatype.org/publish/publish-portal-api/ (2026-12-10).
# Do not make this endpoint user-configurable: it receives publishing credentials.
PORTAL_BASE = 'https://central.sonatype.com/api/v1/publisher'


def deploy_bundle(bundle: Path, receipt: Path, timeout_seconds: int, interval_seconds: int) -> None:
    if receipt.exists():
        raise GuardError('deployment receipt already exists; inspect it before any retry')
    username = os.environ.get('SONATYPE_USERNAME', '')
    password = os.environ.get('SONATYPE_PASSWORD', '')
    token = base64.b64encode((username + ':' + password).encode()).decode()
    if not username or not password:
        raise GuardError('Sonatype username and password are required')
    if timeout_seconds < 1 or interval_seconds < 0:
        raise GuardError('invalid Portal polling limits')

    class NoRedirect(urllib.request.HTTPRedirectHandler):
        def redirect_request(self, req, fp, code, msg, headers, newurl):
            return None

    opener = urllib.request.build_opener(NoRedirect())

    def request(path, data, content_type, length):
        req = urllib.request.Request(PORTAL_BASE + path, data=data, method='POST', headers={
            'Authorization': 'Bearer ' + token,
            'Content-Type': content_type,
            'Content-Length': str(length),
        })
        try:
            with opener.open(req, timeout=300 if path.startswith('/upload') else 30) as response:
                payload = response.read(65537)
                if len(payload) > 65536:
                    raise GuardError('Portal response exceeds diagnostic limit')
                return payload.decode('utf-8')
        except urllib.error.HTTPError as error:
            raise GuardError('Portal HTTP %d; inspect deployment before retrying' % error.code) from None
        except (OSError, UnicodeError, http.client.HTTPException):
            # Never include raw bodies, URLs, exception reasons or auth headers.
            raise GuardError('Portal transport/encoding failure; upload outcome may be unknown; do not re-upload') from None

    # Reserve durable recovery evidence before sending a non-idempotent request.
    try:
        with receipt.open('x', encoding='utf-8') as output:
            output.write(json.dumps({'deploymentState': 'UPLOAD_REQUESTED', 'guidance': 'Outcome may be unknown; inspect Portal before retrying'}) + '\n')
            output.flush()
            os.fsync(output.fileno())
    except OSError:
        raise GuardError('cannot reserve deployment receipt; upload not attempted') from None

    boundary = uuid.uuid4().hex
    with tempfile.TemporaryFile() as body, bundle.open('rb') as source:
        body.write(('--' + boundary + '\r\nContent-Disposition: form-data; name="bundle"; filename="bundle.zip"\r\nContent-Type: application/octet-stream\r\n\r\n').encode())
        shutil.copyfileobj(source, body)
        body.write(('\r\n--' + boundary + '--\r\n').encode())
        length = body.tell()
        body.seek(0)
        deployment_id = request('/upload?publishingType=AUTOMATIC', body, 'multipart/form-data; boundary=' + boundary, length)
    if not re.fullmatch(r'[0-9a-fA-F]{8}(?:-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}', deployment_id):
        raise GuardError('Portal returned an invalid deployment ID; upload outcome unknown; do not re-upload')
    record = {'deploymentId': deployment_id, 'deploymentState': 'UPLOADED'}

    def safe_errors(value):
        text = json.dumps(value, ensure_ascii=True)
        for secret in sorted((token, username + ':' + password, username, password), key=len, reverse=True):
            text = text.replace(secret, '[REDACTED]')
            text = text.replace(json.dumps(secret)[1:-1], '[REDACTED]')
        # JSON encoding prevents control characters/Actions commands becoming log lines.
        return text[:8192]

    def save():
        # Log the safe ID first so disk failure cannot erase the upload receipt.
        print(json.dumps(record), flush=True)
        try:
            temporary = receipt.with_suffix('.tmp')
            temporary.write_text(json.dumps(record) + '\n', encoding='utf-8')
            with temporary.open('rb') as saved:
                os.fsync(saved.fileno())
            os.replace(temporary, receipt)
        except OSError:
            raise GuardError('cannot persist deployment receipt; use logged ID; do not re-upload') from None

    save()
    deadline = time.monotonic() + timeout_seconds
    while time.monotonic() < deadline:
        try:
            status = json.loads(request('/status?id=' + deployment_id, b'', 'application/json', 0))
        except (ValueError, RecursionError):
            raise GuardError('Portal returned invalid status JSON') from None
        if not isinstance(status, dict) or status.get('deploymentId') != deployment_id:
            raise GuardError('Portal status does not identify this deployment')
        state = status.get('deploymentState')
        if state not in ('PENDING', 'VALIDATING', 'VALIDATED', 'PUBLISHING', 'PUBLISHED', 'FAILED'):
            raise GuardError('Portal returned an unknown deployment state')
        record['deploymentState'] = state
        if state == 'FAILED':
            record['errors'] = safe_errors(status.get('errors', 'No validation details returned'))
        save()
        if state == 'PUBLISHED':
            return
        if state in ('FAILED', 'VALIDATED'):
            raise GuardError('Portal deployment ' + state + '; inspect receipt; do not re-upload')
        time.sleep(min(interval_seconds, max(0, deadline - time.monotonic())))
    raise GuardError('Portal publication timed out; inspect the recorded deployment, do not re-upload')


def http_probe(url: str, timeout_seconds: int = 20) -> bool:
    request = urllib.request.Request(
        url,
        method="HEAD",
        headers={"User-Agent": "telnyx-java-maven-publication-guard/1"},
    )
    try:
        with urllib.request.urlopen(request, timeout=timeout_seconds) as response:
            return 200 <= response.status < 300
    except urllib.error.HTTPError as error:
        if error.code == 404:
            return False
        raise ProbeError("Maven Central probe failed for %s: HTTP %s" % (url, error.code)) from error
    except urllib.error.URLError as error:
        raise ProbeError("Maven Central probe failed for %s: %s" % (url, error.reason)) from error


def inspect_version(version: str, probe: Callable[[str], bool] = http_probe) -> CoordinateState:
    present = []
    missing = []
    for url in expected_urls(version):
        if probe(url):
            present.append(url)
        else:
            missing.append(url)
    return CoordinateState(version, tuple(present), tuple(missing))


def _inventory_message(state: CoordinateState) -> str:
    return (
        "Maven Central version %s is partially published; refusing an immutable-coordinate retry.\n"
        "Present (%d):\n%s\nMissing (%d):\n%s"
        % (
            state.version,
            len(state.present),
            "\n".join(state.present),
            len(state.missing),
            "\n".join(state.missing),
        )
    )


def require_publishable(state: CoordinateState) -> None:
    if state.classification == "partial":
        raise GuardError(_inventory_message(state))


def wait_for_complete(
    version: str,
    probe: Callable[[str], bool] = http_probe,
    attempts: int = 20,
    interval_seconds: int = 30,
    sleep: Callable[[float], None] = time.sleep,
) -> CoordinateState:
    if attempts < 1:
        raise GuardError("attempts must be at least 1")
    state: Optional[CoordinateState] = None
    for attempt in range(attempts):
        state = inspect_version(version, probe)
        if state.classification == "complete":
            return state
        if state.classification == "partial" and attempt + 1 == attempts:
            raise GuardError(_inventory_message(state))
        if attempt + 1 < attempts:
            sleep(interval_seconds)
    assert state is not None
    raise GuardError(
        "Maven Central version %s is absent after %d authoritative checks; "
        "no expected coordinates were published" % (version, attempts)
    )


def _write_github_output(path: Optional[str], key: str, value: str) -> None:
    if not path:
        return
    with open(path, "a", encoding="utf-8") as output:
        output.write("%s=%s\n" % (key, value))


def _build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser()
    subparsers = parser.add_subparsers(dest="command", required=True)

    prepare = subparsers.add_parser('prepare')
    prepare.add_argument('directory', type=Path)
    bundle = subparsers.add_parser('bundle')
    bundle.add_argument('directory', type=Path)
    bundle.add_argument('version')

    deploy = subparsers.add_parser('deploy')
    deploy.add_argument('bundle', type=Path)
    deploy.add_argument('--receipt', type=Path, required=True)
    deploy.add_argument('--timeout-seconds', type=int, default=1200)
    deploy.add_argument('--interval-seconds', type=int, default=30)

    preflight = subparsers.add_parser("preflight")
    preflight.add_argument("version")
    preflight.add_argument("--github-output")

    postflight = subparsers.add_parser("postflight")
    postflight.add_argument("version")
    postflight.add_argument("--attempts", type=int, default=20)
    postflight.add_argument("--interval-seconds", type=int, default=30)
    return parser


def main(argv: Optional[Sequence[str]] = None) -> int:
    args = _build_parser().parse_args(argv)
    if args.command == 'prepare':
        prepare_local(args.directory)
        return 0
    if args.command == 'bundle':
        create_bundle(args.directory / 'repository', args.version, args.directory / 'bundle.zip')
        return 0
    if args.command == 'deploy':
        deploy_bundle(args.bundle, args.receipt, args.timeout_seconds, args.interval_seconds)
        return 0
    if args.command == "preflight":
        state = inspect_version(args.version)
        require_publishable(state)
        needs_publish = state.classification == "absent"
        _write_github_output(args.github_output, "needs_publish", str(needs_publish).lower())
        print(json.dumps({"version": args.version, "state": state.classification, "needs_publish": needs_publish}))
        return 0

    state = wait_for_complete(
        args.version,
        attempts=args.attempts,
        interval_seconds=args.interval_seconds,
    )
    print(json.dumps({"version": args.version, "state": state.classification, "artifacts": len(state.present)}))
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except GuardError as error:
        print("publication guard: %s" % error, file=sys.stderr)
        raise SystemExit(1)
