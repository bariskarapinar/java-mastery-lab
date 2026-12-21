#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <group>/<lesson-slug>" >&2
  echo "Example: $0 foundation/hello-world" >&2
  exit 2
fi

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
KEY="$1"
GROUP="${KEY%%/*}"
SLUG="${KEY#*/}"
if [[ "$GROUP" == "$KEY" || -z "$GROUP" || -z "$SLUG" ]]; then
  echo "Expected <group>/<lesson-slug>, got: $KEY" >&2
  exit 2
fi

CLASS="$(python3 - "$SLUG" <<'PYCLASS'
import sys
slug = sys.argv[1]
overrides = {'comparable': 'ComparableLesson', 'functional-interface': 'FunctionalInterfaceLesson', 'string-builder': 'StringBuilderLesson', 'thread-local': 'ThreadLocalLesson'}
print(overrides.get(slug, ''.join(part[:1].upper() + part[1:] for part in slug.split('-'))))
PYCLASS
)"
SOURCE="$ROOT/src/main/java/com/javamasters/$GROUP/$CLASS.java"
if [[ ! -f "$SOURCE" ]]; then
  echo "Lesson source not found: $SOURCE" >&2
  exit 1
fi
BUILD="$ROOT/.build/classes"
mkdir -p "$BUILD"
javac --release 21 --add-modules jdk.httpserver -d "$BUILD" "$SOURCE"
java -cp "$BUILD" "com.javamasters.$GROUP.$CLASS"
