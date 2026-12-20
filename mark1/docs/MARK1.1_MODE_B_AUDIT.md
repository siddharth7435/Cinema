# Mark I.1 — Mode B Audit & Corrections

Scope: the defects listed in the Mark I.1 brief §3, applied to
`mark1/android/src/main/kotlin/com/flixvision/fusion/android/HindiAudioSession.kt`
and the pure-JVM core it depends on.

Status: **code complete and core-tested; the Android layer is still not
compiled** (no Android SDK — see [MARK1.1_SOURCE_LOCATOR_REPORT.md](MARK1.1_SOURCE_LOCATOR_REPORT.md)).

---

## 0. Two real compile-breaking defects found

The previous `HindiAudioSession` could not have compiled:

1. It constructed `com.flixvision.fusion.core.EditionRef` and
   `com.flixvision.fusion.core.SourcePair` — **neither type exists** (the model
   defines `EditionInfo` and `FusionPair`).
2. `tryModeB(...)` called `player.setMediaSource(...)` but `player` was **not a
   constructor property** and not a parameter.

Both are fixed: the session now takes `player: Player` in its constructor and
uses the real model types.

---

## 1. Requirement-by-requirement

| # | Requirement | Correction |
|---|---|---|
| 1 | Apply required request headers to **both** video and audio sources | New `FusionSourceFactoryBuilder` applies `headers` to the `DefaultHttpDataSource.Factory` used by **one** factory shared by both sources, so both get them. `AndroidMediaMetadataAnalyzer` also uses a header-carrying factory when a source declares headers. `FusionPair.headers` carries them through the plan. |
| 2 | Preserve existing network, cache and DRM configuration | `FusionSourceFactoryBuilder` rebuilds the app's exact chain (`DefaultHttpDataSource` → `DefaultDataSource` → `CacheDataSource` over the app's `SimpleCache` → `DefaultMediaSourceFactory`) and reuses the app's `DrmSessionManager`. No new stack is introduced. |
| 3 | No separate-source fusion where DRM makes it incompatible | Gate now rejects **audio** DRM (previously only video DRM was checked) and still rejects DRM video for a separate audio source. Both are hard T4 refusals. |
| 4 | Apply an initial offset only if Media3 supports it | `MergingMediaSource` has **no** initial-offset parameter; `adjustPeriodTimeOffsets` only aligns period *starts*. The gate now **rejects** any non-zero `initialOffsetUs` (T4) instead of silently recording a `CONSTANT_OFFSET` correction. The session never passes an offset through. |
| 5 | Do not approve T2/T3 just because a Kotlin correction exists | `CompatibilityGate.Report.playbackReady` is false unless every required correction is one playback can actually apply. `RESAMPLE`, `SEGMENT_MAP` and `CODEC_SUPPORT` block; only `CLIP` (applied by `clipDurations = true`) and `EDITION_CHECK` (confidence only) do not. The session refuses anything not `playbackReady`. `FusionPlanner.Plan.playable` now also requires `playbackReady`. |
| 6 | Do not claim segment mapping is supported | `tryModeB` deliberately passes `timeline = null`. A pair that needs a segment map therefore reaches the gate as T3 and is refused. No code path claims segment support. |
| 7 | Handle the shorter-child duration limitation | `TimelineMap.mergedDurationUs = min(video, audio)` with `lostVideoTailUs` / `lostAudioTailUs`. `HindiAudioSession.mergedDurationUs` exposes the same value and the UI must use it; the session never presents the longer runtime. |
| 8 | Prepare and transition correctly after changing sources | `player.setMediaSource(merging, savedPositionMs)` → `player.prepare()` → `player.playWhenReady = wasPlaying`. Position and play state are captured **before** the switch. |
| 9 | Real fallback, not just a status/message | `restoreOriginalPlayback()` re-sets the **original `MediaItem`** at the saved position, calls `prepare()` and restores `playWhenReady`. Every failure path calls it. `Status` is set afterwards. |
| 10 | Preserve playback position where technically possible | `savedPositionMs` captured in `rememberOriginal()`; passed to `setMediaSource(..., startPositionMs)` / `setMediaItem(..., startPositionMs)`. |
| 11 | Audio selection/restoration after seek and resume | Mode A uses a `TrackSelectionOverride`, which Media3 keeps across seek/pause/resume; no re-apply is needed. Covered by a device test. |

### What is deliberately still rejected

- Any pair needing resampling, a segment map, an unverified codec, or an
  arbitrary offset is **rejected and falls back** — it is never merged with the
  correction silently dropped.
- A runtime difference above 2% without a valid segment map is rejected outright.
- A runtime difference between 0.5% and 2% is a T2 *clip*: merged, with the
  merged duration reported as the shorter side.

---

## 2. Files changed

- `mark1/core/.../CompatibilityGate.kt` — `Correction.blocksPlayback`,
  `Report.playbackReady`, edition-id mismatch refusal, audio-DRM refusal,
  offset refusal.
- `mark1/core/.../FusionPlanner.kt` — `Plan.pair`, `Plan.playable` now requires
  `playbackReady`.
- `mark1/core/.../Models.kt` — `FusionPair.headers`, `videoEditionId`,
  `audioEditionId`.
- `mark1/android/.../HindiAudioSession.kt` — rewritten (player injection, real
  fallback, position preservation, prepare/transition, `mergedDurationUs`,
  `isVerifiedHindiPlayback()`).
- `mark1/android/.../FusionSourceFactoryBuilder.kt` — **new**.
- `mark1/android/.../AndroidMediaMetadataAnalyzer.kt` — header-carrying factory.
- `mark1/tests/.../CoreTests.kt`, `Fixtures.kt`, `TestRunner.kt` — corrected and
  extended.

## 3. Not done (honestly)

- The Android sources are **not compiled**; every Media3 call above is authored
  against the 1.9.2 surface verified in Phase 0.5 and still needs a real build to
  validate.
- No custom `MediaSource` was written — the simple `MergingMediaSource` path is
  used, and everything it cannot do is rejected rather than papered over.
