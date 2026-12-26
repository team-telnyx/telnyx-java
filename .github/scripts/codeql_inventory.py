"""Fingerprint CodeQL archive member names without opening source entries."""
import hashlib
from pathlib import Path
from zipfile import ZipFile


def inventory(archive, workspace):
    prefix = workspace.as_posix().strip("/") + "/"
    with ZipFile(archive) as source:
        names = {
            name.removeprefix(prefix)
            for entry in source.namelist()
            if (name := entry.lstrip("/")).startswith(prefix)
            and name.endswith((".java", ".kt"))
        }
    if not names:
        raise ValueError("No Java/Kotlin sources extracted in workspace")
    digest = hashlib.sha256("\0".join(sorted(names)).encode()).hexdigest()
    return f"{len(names)}:{digest}"


if __name__ == "__main__":
    import sys

    print(inventory(Path(sys.argv[1]), Path.cwd()))
