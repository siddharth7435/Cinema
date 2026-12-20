#!/usr/bin/env bash
# Mark I — generate real, self-made test media for the device tests.
#
# Produces genuine containers (H.264/AAC) — no third-party or unauthorised
# content. Used by:
#   mark1/android/src/androidTest/.../FusionDeviceTests.kt
#
# Assets:
#   multitrack_hindi_english.mkv : 10 s 1280x720 video + TWO audio tracks
#                                  (track 1 language=hi, track 2 language=eng)
#                                  -> Mode A: real multi-track manifest
#   video_4k_noaudio.mp4         : 5 s 3840x2160 H.264, no audio
#                                  -> 4K decode
#   video_10s_noaudio.mp4        : 10 s 1280x720 H.264, no audio
#                                  -> Mode B pairing
#   audio_hindi.m4a              : 5 s AAC, language=hi  (matches 4K video)
#   audio_hindi_10s.m4a          : 10 s AAC, language=hi (matches 10 s video)
#   audio_hindi_short.m4a        : 4 s AAC, language=hi  (SHORTER than video)
#   audio_english.m4a            : 5 s AAC, language=eng (wrong language)
#
# If no ffmpeg is available the script exits non-zero and the device tests that
# need media are skipped — they are NOT reported as passed.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUT="${1:-$ROOT/build/test-media}"
mkdir -p "$OUT"

find_ffmpeg() {
  if command -v ffmpeg >/dev/null 2>&1; then command -v ffmpeg; return 0; fi
  # imageio-ffmpeg ships a static ffmpeg binary (PyPI).
  local py
  py="$(python3 -c 'import imageio_ffmpeg,sys; print(imageio_ffmpeg.get_ffmpeg_exe())' 2>/dev/null || true)"
  if [ -n "$py" ] && [ -x "$py" ]; then echo "$py"; return 0; fi
  return 1
}

FF="$(find_ffmpeg || true)"
if [ -z "$FF" ]; then
  echo "[media] no ffmpeg found (looked on PATH and in imageio-ffmpeg)" >&2
  echo "[media] install ffmpeg or: pip install imageio-ffmpeg" >&2
  exit 1
fi
echo "[media] using ffmpeg: $FF"

# 1. Real multi-track manifest: video + Hindi + English audio.
"$FF" -y -loglevel error \
  -f lavfi -i "testsrc2=size=1280x720:rate=30:duration=10" \
  -f lavfi -i "sine=frequency=440:duration=10" \
  -f lavfi -i "sine=frequency=220:duration=10" \
  -map 0:v -map 1:a -map 2:a \
  -c:v libx264 -pix_fmt yuv420p -profile:v high -level 4.0 \
  -c:a aac -b:a 128k \
  -metadata:s:a:0 language=hi -metadata:s:a:0 title="Hindi" \
  -metadata:s:a:1 language=eng -metadata:s:a:1 title="English" \
  "$OUT/multitrack_hindi_english.mkv"

# 2. 4K video, no audio.
"$FF" -y -loglevel error \
  -f lavfi -i "testsrc2=size=3840x2160:rate=30:duration=5" \
  -c:v libx264 -pix_fmt yuv420p -profile:v high -level 5.1 -crf 24 \
  -an "$OUT/video_4k_noaudio.mp4"

# 3. 10 s 720p video, no audio (for Mode B pairing).
"$FF" -y -loglevel error \
  -f lavfi -i "testsrc2=size=1280x720:rate=30:duration=10" \
  -c:v libx264 -pix_fmt yuv420p -profile:v high -level 4.0 \
  -an "$OUT/video_10s_noaudio.mp4"

# Separate audio assets. Matroska is used because it reliably carries a
# BCP-47/ISO-639 language tag (this ffmpeg build does not write the MP4
# `mdta` language atom from -metadata:s:a language=...).
#
# 4. Separate Hindi audio, 5 s (matches the 4K video).
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=440:duration=5" \
  -c:a aac -b:a 128k -metadata:s:a:0 language=hi -metadata:s:a:0 title="Hindi" \
  "$OUT/audio_hindi.mkv"

# 5. Separate Hindi audio, 10 s (matches the 10 s video).
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=440:duration=10" \
  -c:a aac -b:a 128k -metadata:s:a:0 language=hi -metadata:s:a:0 title="Hindi" \
  "$OUT/audio_hindi_10s.mkv"

# 6. Separate Hindi audio, 4 s — SHORTER than the 10 s video (>2% difference,
#    so the gate must reject it outright).
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=440:duration=4" \
  -c:a aac -b:a 128k -metadata:s:a:0 language=hi -metadata:s:a:0 title="Hindi" \
  "$OUT/audio_hindi_short.mkv"

# 6b. Separate Hindi audio, 4.95 s — 1% shorter than the 5 s 4K video. This is
#     the T2 "clip" case: clipDurations applies it and the merged duration must
#     be the shorter (4.95 s) side, never the full video runtime.
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=440:duration=4.95" \
  -c:a aac -b:a 128k -metadata:s:a:0 language=hi -metadata:s:a:0 title="Hindi" \
  "$OUT/audio_hindi_4_95s.mkv"

# 7. English audio, 5 s — wrong language.
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=220:duration=5" \
  -c:a aac -b:a 128k -metadata:s:a:0 language=eng -metadata:s:a:0 title="English" \
  "$OUT/audio_english.mkv"

# 8. Hindi-tone audio with NO language tag — negative case: the gate must
#    refuse to pair on a missing tag.
"$FF" -y -loglevel error -f lavfi -i "sine=frequency=440:duration=5" \
  -c:a aac -b:a 128k "$OUT/audio_notag.mkv"

echo "[media] done"
ls -l "$OUT"
