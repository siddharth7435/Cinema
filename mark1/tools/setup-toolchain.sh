#!/usr/bin/env bash
# Mark I — local JVM toolchain bootstrap.
#
# The Mark I deliverable is a Kotlin module. The pure-JVM "core" module is
# compiled and unit-tested with a real Kotlin compiler and a real JRE, both
# fetched here. The "android" module needs the Android SDK + Media3 + Gradle,
# which are NOT available in this environment (see docs/BUILD_AND_TEST.md).
#
# Sources used (both are on the sandbox allow-list):
#   - Kotlin compiler  : npm package "kotlin-compiler" (official JetBrains)
#   - JRE              : PyPI package "jdk4py" (Eclipse Temurin runtime)
#
# Everything is placed under mark1/.toolchain, which is git-ignored.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TC="$ROOT/.toolchain"
mkdir -p "$TC"

echo "[setup] toolchain dir: $TC"

# ---------------------------------------------------------------- JRE (jdk4py)
if [ ! -x "$TC/jre/bin/java" ]; then
  echo "[setup] fetching jdk4py (Temurin JRE) from PyPI ..."
  python3 -m pip download jdk4py -d "$TC/wheels" --no-deps -q
  python3 - "$TC" <<'PY'
import sys, zipfile, glob, os
tc = sys.argv[1]
whl = sorted(glob.glob(os.path.join(tc, "wheels", "jdk4py-*.whl")))[-1]
with zipfile.ZipFile(whl) as z:
    z.extractall(os.path.join(tc, "jre"))
PY
  # The wheel nests the runtime under jdk4py/java-runtime.
  if [ -d "$TC/jre/jdk4py/java-runtime" ]; then
    mv "$TC/jre/jdk4py/java-runtime" "$TC/jre.tmp"
    rm -rf "$TC/jre"
    mv "$TC/jre.tmp" "$TC/jre"
  fi
  chmod +x "$TC/jre/bin/"* 2>/dev/null || true
  chmod +x "$TC/jre/lib/"* 2>/dev/null || true
fi
"$TC/jre/bin/java" -version

# ------------------------------------------------------- Kotlin compiler (npm)
if [ ! -f "$TC/kotlinc/lib/kotlin-compiler.jar" ]; then
  echo "[setup] fetching kotlin-compiler from npm ..."
  mkdir -p "$TC/npm"
  ( cd "$TC/npm" && npm pack kotlin-compiler@2.5.0 >/dev/null 2>&1 )
  tar xzf "$TC/npm"/kotlin-compiler-*.tgz -C "$TC/npm"
  mv "$TC/npm/package" "$TC/kotlinc"
fi

echo "[setup] kotlin compiler:"
"$TC/jre/bin/java" -cp "$TC/kotlinc/lib/kotlin-compiler.jar" \
  org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -version 2>/dev/null | head -2 || true

cat > "$TC/env.sh" <<EOF
# Source this to get JAVA / KOTLINC for Mark I builds.
export MARK1_TOOLCHAIN="$TC"
export JAVA="$TC/jre/bin/java"
export KOTLINC_JAR="$TC/kotlinc/lib/kotlin-compiler.jar"
export KOTLIN_STDLIB="$TC/kotlinc/lib/kotlin-stdlib.jar"
EOF

echo "[setup] done. run: source $TC/env.sh"
