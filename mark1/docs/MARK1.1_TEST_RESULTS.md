# Mark I.1 — Test Results

## 1. Summary

| Item | Result |
|---|---|
| Pure-JVM core compiles | **PASS** — Kotlin 2.5.0, `-jvm-target 17` |
| Core unit tests | **PASS — 69 passed, 0 failed, 69 total** (was 54) |
| Real test media generated | **PASS** — 7 genuine H.264/AAC Matroska/MP4 assets |
| Android/Media3 module compiles | **NOT RUN — no Android SDK / Media3 / Gradle** |
| Instrumentation tests (14) | **NOT RUN — no device/emulator/Gradle** |
| Installable APK | **NOT PRODUCED** |
| Integration into the real FlixVision player | **BLOCKED — source unavailable** |

## 2. What was actually executed

```
$ bash mark1/tools/test.sh
[build] 13 Kotlin source file(s)
[build] compiled -> /home/user/Cinema/mark1/build/classes
[test] running core unit tests
Mark I ? pure-JVM core unit tests
===========================================================
Mark I core tests: 69 passed, 0 failed, 69 total
```

Test media (regenerated and verified with `ffmpeg -i`):

```
multitrack_hindi_english.mkv  10.02 s  1280x720 H.264 + audio(hi) + audio(eng)
video_4k_noaudio.mp4           5.00 s  3840x2160 H.264, no audio
video_10s_noaudio.mp4         10.00 s  1280x720 H.264, no audio
audio_hindi.mkv                5.00 s  AAC, language=hi
audio_hindi_10s.mkv           10.00 s  AAC, language=hi
audio_hindi_4_95s.mkv          4.97 s  AAC, language=hi   (1% shorter than 5 s video)
audio_hindi_short.mkv          4.00 s  AAC, language=hi   (>2% shorter -> reject)
audio_english.mkv              5.00 s  AAC, language=eng
audio_notag.mkv                5.00 s  AAC, no language tag
```

## 3. Core tests — what changed and why

Corrections to misleading/incomplete tests:

| Test | Before | After |
|---|---|---|
| `gate: a constant offset is T2` | asserted T2 with `CONSTANT_OFFSET` | **asserts T4** — `MergingMediaSource` cannot apply an offset, so it must be refused |
| `planner: incompatible pair is rejected` | only checked unauthorised | kept, plus new differing-edition and offset cases |
| Mode A tests | single-track synthetic fixtures | added tests against a **real multi-track asset** fixture (video + `hi` + `eng`) |

New coverage added in this milestone:

- differing `videoEditionId` / `audioEditionId` → **T4** (never merged);
- matching edition ids → T1;
- audio DRM → T4;
- `playbackReady`: T1 true; T2-with-clip true; T2-with-resample false; T3 false;
- a pair needing an unimplemented correction is **not playable**;
- headers are carried on the planned pair;
- a shorter audio track never claims the full video duration
  (`mergedDurationUs == audio`, `lostVideoTailUs > 0`);
- a real multi-track asset exposes two audio tracks and yields the Hindi one;
- restoration of the original track after selecting Hindi.

## 4. Device tests — 14 written, ALL PENDING

Source: `mark1/android/src/androidTest/kotlin/com/flixvision/fusion/android/FusionDeviceTests.kt`.
Assets: `mark1/android/src/androidTest/assets/` (copied by
`mark1/tools/sync_test_assets.sh`). **None ran.**

| Test | Validates | Status |
|---|---|---|
| `modeA_realMultiTrackAsset_exposesTwoAudioTracks` | real asset yields `hi` + `eng` | **PENDING — device** |
| `modeA_selectsHindi_fromRealAsset` | Hindi actually selected | **PENDING — device** |
| `modeA_restoresOriginalTrack_afterHindiSelection` | original track restored | **PENDING — device** |
| `modeA_hindiSelection_survivesSeekAndResume` | override survives seek/resume | **PENDING — device** |
| `modeA_noHindiTrack_reportsAndKeepsOriginal` | no-Hindi fallback message | **PENDING — device** |
| `modeB_mergesCompatiblePair_andActuallyPrepares` | merge + real preparation + position | **PENDING — device** |
| `modeB_shorterAudio_doesNotClaimFullVideoDuration` | merged duration = shorter side | **PENDING — device** |
| `modeB_incompatiblePair_isRejected_andOriginalSourceRestored` | T4 refusal + real fallback | **PENDING — device** |
| `gate_neverMergesDifferentEditions` | **two different edition ids → T4** | **PENDING — device** |
| `modeB_offsetPair_isRejected_notSilentlyIgnored` | offset refused, original kept | **PENDING — device** |
| `modeB_drmAudio_isRejected` | DRM audio refused | **PENDING — device** |
| `modeB_metadataFailure_fallsBackToOriginalSource` | metadata failure → original source | **PENDING — device** |
| `modeB_doesNotClaimSuccessWhenMetadataUnverified` | status honesty | **PENDING — device** |
| `modeB_headersReachBothVideoAndAudioSources` | loopback HTTP server asserts both requests carry `Referer`/`Authorization` | **PENDING — device** |

## 4b. Android source syntax check (performed)

Because the Android module cannot be compiled, the sources were still run through
the Kotlin parser/type-checker to separate *syntax* problems from *missing
classpath* problems:

```
kotlinc core + android(main) + androidTest   (classpath = kotlin-stdlib only)
-> 0 syntax errors ("expecting"/"unexpected"/"syntax error")
-> remaining errors are all `unresolved reference: android/androidx`
   plus cascades of those (cannot infer type parameter, inapplicable candidate)
```

So the Android sources parse and are internally consistent; the only thing
missing is the Android SDK / Media3 classpath. This is **not** a compile.

## 5. Not claimed

- No 4K decode result, no A/V sync result, no seek/resume result, no long-session
  or memory result, no D-pad navigation result.
- No statement that Mode A or Mode B works in the real app — the app source is
  unavailable ([SOURCE_LOCATOR_REPORT](MARK1.1_SOURCE_LOCATOR_REPORT.md)).
- The Android module is authored, not compiled.
