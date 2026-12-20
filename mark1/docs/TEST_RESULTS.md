# Mark I — Test Results & Known Limitations

> **Superseded for Mark I.1.** The Mark I.1 results — 69 core tests, real test
> media, the corrected device suite and the source-availability blocker — are in
> [MARK1.1_TEST_RESULTS.md](MARK1.1_TEST_RESULTS.md) and
> [MARK1.1_SOURCE_LOCATOR_REPORT.md](MARK1.1_SOURCE_LOCATOR_REPORT.md).
> The sections below are the original Mark I record and are kept for history.

## 1. Summary

| Item | Result |
|---|---|
| Pure-JVM core compiles | **PASS** — Kotlin 2.5.0, `-jvm-target 17`, 46 classes, 13 sources |
| Core unit tests | **PASS — 54 passed, 0 failed, 54 total** |
| Android/Media3 module compiles | **NOT RUN — impossible (no Android SDK / Media3 / Gradle)** |
| Instrumentation / device tests | **NOT RUN — impossible (no device, no adb)** |
| Installable APK | **NOT PRODUCED — impossible** |
| Real authorised multi-track stream | **NOT TESTED — no authorised media available** |
| Real authorised separate audio + video pair | **NOT TESTED — no authorised media available** |

No device playback result, no 4K decode result and no A/V sync result is
claimed anywhere in this deliverable.

## 2. What was actually executed

Command: `bash mark1/tools/test.sh` (which runs `build.sh` first).

```
[build] 13 Kotlin source file(s)
[build] compiled -> /home/user/Cinema/mark1/build/classes
[test] running core unit tests
Mark I ? pure-JVM core unit tests
===========================================================
Mark I core tests: 54 passed, 0 failed, 54 total
```

The 54 tests cover, in one place each:

- `Language`: Hindi recognition from `hi`, `hi-IN`, `HI_in`, `hi-Deva`,
  `hi-Latn`; rejection of `hin` (ISO-639-2/B), `hnd`, `ur`, `en`, empty and
  null tags.
- `ModeASelector`: selection by real language tag; preference for the
  already-selected track on ties; `NoHindiTrack` when none match;
  `NoLanguageMetadata` when tags are absent; ordering by group/track index.
- `TimelineMap`: constant offset round-trip; merged duration = shorter side
  (both directions); piecewise two-cut mapping including the boundary
  convention; rate capture (1.04×); `fromAnchors` tail extension; rejection of
  non-contiguous and overlapping segments.
- `CompatibilityGate`: T1 direct; T2 with `CLIP` for a runtime delta; missing
  edition id keeps T1 but lowers confidence and adds `EDITION_CHECK`; T4 for
  missing duration, missing timestamps, differing edition ids, non-Hindi
  audio, absent sample-rate/channels, DRM on either side; T3 for a timeline
  without a verified map; confidence bounds.
- `FusionPlanner`: `MODE_A` when audio is in the manifest; `MODE_B` otherwise;
  `REJECT` on T4 with a fallback decision.
- `FallbackPolicy`: original-track restore on every failure kind; non-blank
  user message; no silent success.
- `SyncPolicy`: drift thresholds and the conservative "restore original"
  action for a large drift.
- `MediaMetadata` mapping helpers.

## 3. Device test matrix — status of every row

Source: `mark1/android/src/androidTest/kotlin/com/flixvision/fusion/android/FusionDeviceTests.kt`.
**None of these ran.**

| Test | Validates | Status |
|---|---|---|
| `modeA_listsAudioTracksFromRealLanguageTags` | tracks come from `Tracks`, not labels | **PENDING — device** |
| `modeA_selectsHindiAndKeepsOriginalRestorable` | Hindi selection + restore | **PENDING — device** |
| `modeA_withoutHindiTrackFallsBackWithMessage` | fallback message | **PENDING — device** |
| `modeB_rejectsIncompatiblePairWithoutMerging` | T4 pair is not merged | **PENDING — device** |
| `modeB_mergesCompatiblePairAndPlays` | merge + playback | **PENDING — device** |
| `modeB_audioMetadataFailureFallsBackToOriginal` | metadata failure → original | **PENDING — device** |
| `modeB_doesNotClaimSuccessWhenMetadataUnverified` | status honesty | **PENDING — device** |
| `gate_neverMergesDifferentEditions` | gate invariant | **PENDING — device** |
| `modeA_prefersSelectedTrackOnTies` | tie-break invariant | **PENDING — device** |

Hardware-specific checks that remain unproven and are **not** claimed:

- 4K (2160p) decode on an Android TV SoC;
- A/V sync over a full-length title after a `MergingMediaSource` merge;
- seek / pause / resume behaviour of the merged source;
- buffering and network-interruption recovery;
- long-session drift and memory behaviour;
- remote-control (D-pad) navigation of the audio selector;
- decoder failure handling for an unsupported audio codec;
- behaviour when the audio source is shorter than the video (merged duration
  is the shorter side — the tail is lost, and the UI must not claim otherwise).

## 4. Known limitations of Mark I

1. **Mode B is not production-validated.** The architecture and the pure-JVM
   decision logic exist and are unit-tested; the actual merge has never been
   executed. It requires authorised media and timing metadata that are not
   available in this environment.
2. **No custom `MediaSource`.** A shorter audio track cannot be padded to the
   video length with `MergingMediaSource` (`clipDurations` only clips). Padding
   would need a custom `MediaSource`/`MediaPeriod`, which Mark I deliberately
   defers.
3. **No active drift correction.** `SyncPolicy` defines thresholds and the
   conservative response; no runtime corrector is implemented.
4. **No provider integration.** No endpoint, URL template or provider adapter
   is included. Integrating a real source requires the five items listed in
   [PAIRING_AND_COMPATIBILITY.md](PAIRING_AND_COMPATIBILITY.md) §2.
5. **Inserted segments are not removed.** They are modelled, and a pair whose
   timeline depends on non-authoritative segment data is refused (T4).
6. **Mode A depends on the manifest.** If a source has one audio track, or its
   tracks carry no language tags, Mode A cannot select Hindi; the user keeps
   original audio with an explanation.
7. **No APK.** Nothing here changes the installable app in this environment.

## 5. Verdict

- **Mode A:** implemented as designed; core logic unit-tested; device
  behaviour unverified. Safe to wire in behind the existing audio button.
- **Mode B:** architecture, gate, planner and fallback implemented and
  unit-tested; **playback unverified and therefore not claimed
  production-ready.**
- **Security remediation:** not performed (see
  [SECURITY_NOTES.md](SECURITY_NOTES.md)); it is independent of fusion.

Mark I stops here, as instructed.
