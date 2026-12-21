#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
find "$ROOT/src/main/java/com/javamasters" -name '*.java' -print | sed "s#${ROOT}/src/main/java/com/javamasters/##" | sort
