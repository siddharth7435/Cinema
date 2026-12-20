#!/usr/bin/env bash
# Mark I — copy the generated test media into the instrumentation test assets.
#
# The Android test APK packages `src/androidTest/assets`, so the device tests in
# FusionDeviceTests.kt read these files from `file:///android_asset/<name>`.
#
# Usage: bash mark1/tools/sync_test_assets.sh [media-dir]
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
MEDIA="${1:-$ROOT/build/test-media}"
DEST="$ROOT/android/src/androidTest/assets"

if [ ! -d "$MEDIA" ]; then
  echo "[assets] media dir not found: $MEDIA" >&2
  echo "[assets] run: bash mark1/tools/make_test_media.sh" >&2
  exit 1
fi

mkdir -p "$DEST"
cp -f "$MEDIA"/*.mkv "$MEDIA"/*.mp4 "$DEST"/ 2>/dev/null || true

echo "[assets] copied test media -> $DEST"
ls -l "$DEST"
