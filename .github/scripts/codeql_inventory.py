"""Fingerprint CodeQL archive member names without opening source entries."""
import hashlib
import subprocess
from pathlib import Path
from zipfile import ZipFile


def inventory(archive, workspace, tracked=None):
    prefix = workspace.as_posix().strip("/") + "/"
    with ZipFile(archive) as source:
        names = {
            name.removeprefix(prefix)
            for entry in source.namelist()
            if (name := entry.lstrip("/")).startswith(prefix)
            and name.endswith((".java", ".kt"))
        }
    if tracked is not None:
        missing = tracked - names
        main = sum('/src/main/' in '/' + path for path in missing)
        test = sum('/src/test/' in '/' + path for path in missing)
        if missing or not tracked:
            raise ValueError(f'Tracked sources: expected={len(tracked)} missing={len(missing)} main={main} test={test}')
    if not names:
        raise ValueError("No Java/Kotlin sources extracted in workspace")
    digest = hashlib.sha256("\0".join(sorted(names)).encode()).hexdigest()
    return f"{len(names)}:{digest}"


if __name__ == "__main__":
    import sys

    tree = subprocess.check_output(['git', 'ls-tree', '-rz', '--name-only', 'HEAD'])
    tracked = {p.decode() for p in tree.split(b'\0') if p.endswith((b'.kt', b'.java'))}
    print(inventory(Path(sys.argv[1]), Path.cwd(), tracked))
