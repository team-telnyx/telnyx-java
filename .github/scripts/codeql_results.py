"""Private single-language CodeQL SARIF -> result multiset count and SHA-256."""
import hashlib
import json
import sys
from pathlib import Path


def unique(pairs):
    obj = dict(pairs)
    if len(obj) != len(pairs):
        raise ValueError
    return obj


def aggregate(directory):
    report, = directory.glob('*.sarif')
    data = json.loads(report.read_bytes(), object_pairs_hook=unique)
    run, = data['runs']
    if data['version'] != '2.1.0' or run['tool']['driver']['name'] != 'CodeQL':
        raise ValueError
    rows = run['results']
    if not isinstance(rows, list):
        raise ValueError
    for row in rows:
        if not isinstance(row['ruleId'], str) or not row['ruleId'].strip():
            raise ValueError
        if not isinstance(row['message'], dict) or not row['message']:
            raise ValueError
    # Keep duplicates and full result payloads; exclude run-specific metadata.
    encoded = sorted(json.dumps(row, sort_keys=True, allow_nan=False) for row in rows)
    digest = hashlib.sha256('\n'.join(encoded).encode()).hexdigest()
    return f'{len(rows)}:{digest}'


if __name__ == '__main__':
    try:
        print(aggregate(Path(sys.argv[1])))
    except Exception:
        sys.exit('Invalid or missing CodeQL result evidence')
