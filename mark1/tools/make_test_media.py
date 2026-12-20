#!/usr/bin/env python3
"""Generate local, self-made Mark I test media without ffmpeg.

Uses only the Python standard library. Produces real RIFF/WAVE PCM files that
Media3 can decode on any Android device. This proves the metadata parser, the
gate and the fusion path on real containers; it is NOT a 4K video.

Usage: make_test_media.py <output-dir>
"""
import math
import os
import struct
import sys
import wave

SAMPLE_RATE = 44_100


def write_wav(path, seconds, frequency, channels=2):
    frames = int(SAMPLE_RATE * seconds)
    with wave.open(path, "wb") as w:
        w.setnchannels(channels)
        w.setsampwidth(2)
        w.setframerate(SAMPLE_RATE)
        amp = 0.25 * 32767
        chunks = []
        for i in range(frames):
            # A decaying tone keeps the file a little smaller in magnitude but
            # still clearly non-silent.
            value = int(amp * math.sin(2 * math.pi * frequency * i / SAMPLE_RATE))
            packed = struct.pack("<h", value)
            chunks.append(packed * channels)
        w.writeframes(b"".join(chunks))
    return path


def main(out_dir):
    os.makedirs(out_dir, exist_ok=True)
    write_wav(os.path.join(out_dir, "audio_a_hindi.wav"), 10.0, 440.0)
    write_wav(os.path.join(out_dir, "audio_other.wav"), 9.0, 220.0)
    write_wav(os.path.join(out_dir, "audio_short.wav"), 8.0, 660.0)
    print("[media] generated PCM WAV fixtures in " + out_dir)


if __name__ == "__main__":
    if len(sys.argv) != 2:
        print(__doc__)
        sys.exit(2)
    main(sys.argv[1])
