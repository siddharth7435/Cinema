# 08 — Validation and Test Matrix (Phase 0.5)

**Report:** VALIDATION_AND_TEST_MATRIX.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Status:** **No test in this matrix has been performed.** This is a plan only. No result below is a claim of success.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred · **[U]** unverifiable here · **[A]** assumption/hypothetical · **[R]** redacted.

---

## 1. Guiding rules

1. **Never claim a test passed unless it was actually run.** Every row below is `NOT RUN`. **[V]** for the status of this phase.
2. **Use only authorised sample media.** No scraped or unauthorised audio may be used. **[V]** for the constraint.
3. **No fabricated results.** If a measurement is unavailable, record `NOT RUN` / `BLOCKED`. **[V]**
4. **Distinguish verified evidence from inference.** Each expected result is labelled.
5. **Measure, don't eyeball.** Every test has a numeric pass/fail criterion.

---

## 2. Required test environment

| Item | Requirement | Status |
|---|---|---|
| Android TV device (ARM, TV SoC) | reference device, known ABI | **[U]** none available |
| Low-end TV device | 2–4 GB RAM, Cortex-A53-class | **[U]** |
| Network | controlled bandwidth/latency | **[U]** |
| Authorised sample media | licensed multi-track manifest + licensed separate dub | **[U]** |
| Authoring tools | ffmpeg/media to build test clips | **[U]** (not installed) |
| Measurement tools | `dumpsys`, Profiler, audio capture | **[U]** |
| Consent/compliance | permission to use the media | **[U]** |

**Blocker:** the analysis environment has no device, no Java/Android toolchain and no ffmpeg. Therefore the entire matrix is `NOT RUN`. **[V]** for the environment.

---

## 3. Sample media catalogue (authorised, hypothetical) **[A]**

| ID | Description | Purpose |
|---|---|---|
| M1 | Licensed 4K HEVC video, 23.976 fps, AAC 5.1, with a Hindi audio adaptation in the **same DASH manifest** | Mode A baseline |
| M2 | Same as M1 but HLS with `#EXT-X-MEDIA` Hindi rendition | Mode A baseline |
| M3 | Licensed 4K video + **licensed separate Hindi AAC 48 kHz 5.1** file, same edition, same runtime | Mode B Tier 1 |
| M4 | M3 but the dub starts 1.5 s late | Mode B Tier 2 (offset) |
| M5 | M3 but the dub is 8.8 s shorter | Mode B Tier 2 (clip/pad) |
| M6 | M3 but the dub is 44.1 kHz stereo | Mode B Tier 2 (resample) |
| M7 | M3 but the video has a mid-roll ad block and the dub has a different one | Tier 3 (inserted segments) |
| M8 | M3 but the dub is an extended cut (extra scenes) | Tier 3 (piecewise map) |
| M9 | M3 but the dub is a different edition (theatrical vs TV) | Tier 4 (must refuse) |
| M10 | M3 but the video is Widevine-protected | Tier 4 (DRM, must refuse) |
| M11 | Clapperboard/test-tone clip with a known A/V offset | sync measurement |
| M12 | 2 h licensed feature with a Hindi dub | long-session test |

**[A]** These are specifications for media that must be obtained lawfully; none were created or obtained.

---

## 4. Test matrix

Legend: **Status** = `NOT RUN` for every row. **Expected** = labelled **[I]** (design expectation), not a result.

### 4.1 Compatibility analysis

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| C1 | Metadata extraction | M3 video + audio | duration, codec, sample rate, channels, language all returned; no crash | NOT RUN |
| C2 | Duration delta | M5 | detected delta ≈ 8.8 s (±0.1 s) | NOT RUN |
| C3 | Offset detection | M4 | estimated offset ≈ 1.5 s (±0.05 s) | NOT RUN |
| C4 | Sample-rate mismatch | M6 | 44.1 kHz detected; resample path chosen | NOT RUN |
| C5 | Language detection | M3 audio | `hi` detected (not a boolean guess) | NOT RUN |
| C6 | Edition mismatch | M9 | verdict = INCOMPATIBLE | NOT RUN |
| C7 | DRM gate | M10 | verdict = INCOMPATIBLE, no decryption attempted | NOT RUN |
| C8 | Tier classification | M1–M10 | each assigned the intended tier | NOT RUN |

### 4.2 Advertisement / inserted content

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| A1 | HLS SCTE-35 markers | M7 video | markers parsed; ad window 3,000–3,120 s (±0.1 s) | NOT RUN |
| A2 | HLS discontinuity | M7 | discontinuity at 3,000 s detected | NOT RUN |
| A3 | Feature detection | M7 audio | promo at 3,050–3,080 s detected (±1 s) | NOT RUN |
| A4 | Unknown = content | M3 (no markers) | no segment misclassified as ad | NOT RUN |
| A5 | No fixed-second trimming | M3, M7 | no hardcoded offsets/timestamps present | NOT RUN |

### 4.3 Timeline and synchronisation

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| T1 | Initial offset | M4 | A/V error at start ≤ 50 ms | NOT RUN |
| T2 | Constant-offset drift | M3, 2 h | A/V error stays ≤ 60 ms (BT.1359 window) | NOT RUN |
| T3 | Sample-rate drift | M6, 2 h | error ≤ 60 ms after resampling | NOT RUN |
| T4 | Multiple anchors | M8 | map segments correct; error ≤ 60 ms at each anchor | NOT RUN |
| T5 | Inserted segments | M7 | audio correct across ad breaks; error ≤ 60 ms | NOT RUN |
| T6 | Seek | M3 | after seeking to 5 landmarks, error ≤ 60 ms within 2 s | NOT RUN |
| T7 | Pause/resume | M3 | offset unchanged; no drift after 10 pause/resume cycles | NOT RUN |
| T8 | Buffer stall | M3, induced stall | recovery ≤ 2 s; error ≤ 60 ms after recovery | NOT RUN |
| T9 | Speed change | M3 at 1.25× | offset map remains valid; error ≤ 60 ms | NOT RUN |
| T10 | Long session | M12, 2 h | no OOM; drift ≤ 60 ms; cache growth bounded | NOT RUN |

### 4.4 Playback integration

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| P1 | Mode A track select | M1/M2 | Hindi audio plays; original available | NOT RUN |
| P2 | Mode B merge | M3 | fused playback; no silence/gap at start | NOT RUN |
| P3 | Padding | M5 | no premature end; silence pad correct | NOT RUN |
| P4 | Clipping | M8 | video clipped/extended per policy | NOT RUN |
| P5 | Fallback on decode error | corrupt audio | falls back to original audio with a message | NOT RUN |
| P6 | Fallback on drift | forced drift | resync or fallback; message shown | NOT RUN |
| P7 | No change to normal playback | any single-stream source | behaviour identical to baseline | NOT RUN |

### 4.5 Performance

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| F1 | Start-up | M3 fused | ≤ baseline + 20 % | NOT RUN |
| F2 | Memory | M3 fused, 2 h | no OOM; heap growth bounded | NOT RUN |
| F3 | CPU | M3 fused, drift correction on | ≤ 30 % of one core on reference TV | NOT RUN |
| F4 | Bandwidth | M3 fused | ≈ video + audio bitrate; no duplicate fetches | NOT RUN |
| F5 | Thermal | M3, 2 h | no thermal shutdown/throttle-induced stall | NOT RUN |

### 4.6 Security regression

| ID | Test | Input | Pass criterion | Status |
|---|---|---|---|---|
| S1 | Trust-all TLS removed | API < 28 device | no no-op TrustManager installed | NOT RUN |
| S2 | Cleartext restricted | all hosts | only required hosts allow cleartext | NOT RUN |
| S3 | Proxy/tunnel removed | — | HopMon/AltPop classes absent | NOT RUN |
| S4 | No secrets | APK | no keys/tokens in code or reports | NOT RUN |

---

## 5. Pass/fail definitions

| Metric | Pass threshold | Source |
|---|---|---|
| A/V sync error | ≤ 60 ms (BT.1359 perceptibility window) | **[I]** standard guidance |
| Offset estimate error | ≤ 50 ms | **[I]** |
| Seek recovery | ≤ 2 s to re-align | **[I]** |
| Fallback | must complete, with user-visible message | **[I]** |
| Memory | no OOM over 2 h | **[I]** |
| Compatibility verdict | matches the intended tier | **[I]** |

**[I]** — thresholds are design targets, not measured results.

---

## 6. Hypothetical expected outcomes (illustrative only) **[A]**

```
C1  PASS  metadata present
C6  PASS  M9 -> INCOMPATIBLE
T1  PASS  offset 1.5 s ± 0.05 s
T2  PASS  drift < 60 ms over 2 h
T6  PASS  seek error < 60 ms
P5  PASS  fallback on decode error
F1  PASS  start-up within 20 % of baseline
```

These are **illustrations of the format**, not results. Every row in §4 remains `NOT RUN`. **[V]** for the status.

---

## 7. Blockers to running the matrix

1. No Android TV device or emulator. **[V]** for the environment.
2. No Java/Android toolchain; no ffmpeg to author clips. **[V]**
3. No authorised sample media. **[U]**
4. No licensed separate Hindi dub. **[U]**

Until these are resolved, no fusion capability can be validated, and any Phase 1 plan must treat the above as unverified. **[I]**

---

## 8. Summary

- This matrix defines **measurable pass/fail criteria** for compatibility, ads, timeline, playback, performance and security. **[I]**
- **No test has been run**; every row is `NOT RUN`. **[V]**
- The matrix is designed so that a future Phase 1 can execute it without ambiguity, using **authorised media only**. **[V]** for the constraint.
