#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUILD="$ROOT/.build/all-classes"
rm -rf "$BUILD"
mkdir -p "$BUILD"
find "$ROOT/src/main/java" -name '*.java' -print0 | xargs -0 javac --release 21 --add-modules jdk.httpserver -encoding UTF-8 -d "$BUILD"
echo "Compiled all Java lesson sources successfully."
