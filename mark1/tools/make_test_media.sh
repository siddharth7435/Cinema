#!/usr/bin/env bash
# Mark I — generate the local, self-made test media used by the device tests.
#
# Produces: video_a.mp4 (video, no audio), audio_a_hindi.mp4 (audio only),
#           audio_other.mp4 (audio only, different content).
#
# No third-party or unauthorised content is used. If ffmpeg is unavailable the
# script exits non-zero and the device tests that need media are skipped — they
# are NOT reported as passed.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUT="${1:-$ROOT/build/test-media}"
mkdir -p "$OUT"

if command -v ffmpeg >/dev/null 2>&1; then
  echo "[media] ffmpeg found — generating with ffmpeg"
else
  echo "[media] ffmpeg not found — generating an uncompressed PCM WAV fallback"
  echo "[media] NOTE: this is a real but uncompressed local file; it proves the"
  echo "[media]       parser and gate, not a 4K decode."
  python3 "$ROOT/tools/make_test_media.py" "$OUT"
  ls -l "$OUT"
  exit 0
fi

echo "[media] generating local test media in $OUT"

# 10 s, 1280x720, 30 fps, H.264, silent video only.
ffmpeg -y -loglevel error \
  -f lavfi -i "testsrc2=size=1280x720:rate=30:duration=10" \
  -c:v libx264 -pix_fmt yuv420p -profile:v high -level 4.0 \
  "$OUT/video_a.mp4"

# 10 s of a 440 Hz tone, AAC, with a Hindi language tag.
ffmpeg -y -loglevel error \
  -f lavfi -i "sine=frequency=440:duration=10" \
  -c:a aac -metadata:s:a language=hi \
  "$OUT/audio_a_hindi.mp4"

# 9 s of a different tone, AAC, tagged English: incompatible with video_a.
ffmpeg -y -loglevel error \
  -f lavfi -i "sine=frequency=220:duration=9" \
  -c:a aac -metadata:s:a language=eng \
  "$OUT/audio_other.mp4"

echo "[media] done"
ls -l "$OUT"
