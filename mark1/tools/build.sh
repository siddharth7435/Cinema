#!/usr/bin/env bash
# Mark I — compile the pure-JVM core and its unit tests.
#
# The Android/Media3 module is NOT compiled here: it needs the Android SDK,
# Media3 artefacts and Gradle, none of which are available in this sandbox.
# See docs/BUILD_AND_TEST.md.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
source "$ROOT/.toolchain/env.sh"

BUILD="$ROOT/build"
OUT="$BUILD/classes"
rm -rf "$BUILD"
mkdir -p "$OUT"

mapfile -t SOURCES < <(find "$ROOT/core/src/main/kotlin" "$ROOT/tests/src/main/kotlin" -name '*.kt' | sort)
echo "[build] ${#SOURCES[@]} Kotlin source file(s)"

"$JAVA" -cp "$KOTLINC_JAR" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler \
  -jvm-target 17 \
  -classpath "$KOTLIN_STDLIB" \
  -d "$OUT" \
  "${SOURCES[@]}"

echo "[build] compiled -> $OUT"
