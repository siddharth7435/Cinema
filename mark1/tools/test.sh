#!/usr/bin/env bash
# Mark I — compile and run the pure-JVM core unit tests.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
source "$ROOT/.toolchain/env.sh"

bash "$ROOT/tools/build.sh"

echo "[test] running core unit tests"
"$JAVA" -classpath "$ROOT/build/classes:$KOTLIN_STDLIB" \
  com.flixvision.fusion.tests.AllTestsKt
