# 04 — Timeline Mapping and Synchronisation (Phase 0.5)

**Report:** TIMELINE_MAPPING_AND_SYNCHRONISATION.md
**Target:** `flix.com.vision` 4.5.0r, Media3/ExoPlayer 1.9.2
**Date:** 2026-12-20
**Scope:** research/design only. No sync engine was built or run; all examples are hypothetical and labelled **[A]**.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred/domain knowledge · **[U]** unverifiable here · **[A]** assumption/hypothetical · **[R]** redacted.

---

## 1. The four problems

Keeping a separate dub aligned to a video is four independent problems:

1. **Initial offset** — where the dub starts relative to the video.
2. **Drift** — whether the two clocks stay aligned over a 2-hour film.
3. **Structural mismatch** — ads, credits, cuts present in one and not the other.
4. **Seek/transition behaviour** — what happens on seek, pause/resume, buffering and episode change.

The app solves **none** of these for a cross-file pair. Its only timing mechanisms are a **global subtitle offset** (`CaptionsView`: `cueTime + this.m`) and **IntroDB segment seeks** (intro/outro/recap). **[V]**

---

## 2. Clock domains and drift model

Two independent files have independent presentation clocks. **[I]**

| Source of misalignment | Effect | Typical magnitude **[I]** |
|---|---|---|
| Different start offset | constant shift | 0 – several seconds |
| Different runtime (cut) | linear drift | minutes over a film |
| Frame-rate difference (23.976 vs 25 fps) | linear drift | ~4 % speed difference |
| Sample-rate difference (44.1 vs 48 kHz) | slow drift if not resampled | seconds per hour |
| Independent resample clocks | jitter/drift | small, variable |
| Buffering / stall | transient | buffer-dependent |
| Seek | re-initialisation | depends on target |

**Design consequence:** alignment must be modelled as a **piecewise-affine map**, not a single constant. **[I]**

---

## 3. The piecewise-affine timeline map

```
TimelineMap {
  segments: List< Segment { videoStartUs, audioStartUs, rate } >
  durationUs: long            // merged duration (min / padded policy)
}
```

Invariant for every segment: `audioTime = (videoTime - videoStartUs) * rate + audioStartUs`.

### 3.1 Hypothetical example — constant offset only [A]
```
Video:  |-------------------------------------------------->|  0 .. 8,047 s
Audio:        |-------------------------------------------->|  0 .. 8,038 s
              ^+1.5 s offset, 1× rate

Map:  one segment { videoStart 0, audioStart 1_500_000 us, rate 1.0 }
Merged duration = min(8_047, 8_038 + 1.5) = 8_039.5 s  (clipDurations=true)
```

### 3.2 Hypothetical example — multiple sync points (different cut) [A]
```
Video:  |--------A--------|      |---B---|      |------C------|
        0              2,890 s   5,480 s          8,047 s
Audio:  |--------A--------| |--X--|---B---| |--Y--|------C------|
        0              2,890 s 3,160 s 5,750 s 6,130 s 8,330 s
                                    (X = +270 s extra in audio)
                                    (Y = +380 s extra in audio)

Anchors (matched content):
  (video 0,        audio 0)
  (video 2,890 s,  audio 2,890 s)
  (video 5,480 s,  audio 5,750 s)     <- after X
  (video 8,047 s,  audio 8,330 s)     <- after Y

Map:
  seg1: video [0,      2_890_000_000) -> audio [0,      2_890_000_000), rate 1.0
  seg2: video [2_890,  5_480_000_000) -> audio [2_890,  5_750_000_000), rate 1.0
  seg3: video [5_480,  8_047_000_000) -> audio [5_750,  8_330_000_000), rate 1.0
```

### 3.3 Hypothetical example — variable inserted segments [A]
```
Video has a mid-roll ad block at 3,000-3,120 s; audio has a promo at 3,050-3,080 s.
Map must express both:
  video [0,     3_000_000_000) -> audio [0,     3_050_000_000)
  video [3_000, 3_120_000_000) -> AD (video-only inserted)
  video [3_120, end)           -> audio [3_080_000_000, end)
```

---

## 4. Initial-offset estimation

| Method | Input | Strength | Weakness | Available in app |
|---|---|---|---|---|
| Provider metadata / edit list | manifest, MP4 `elst` | exact | provider-dependent | primitives only **[V]** |
| Container discontinuity | HLS `#EXT-X-DISCONTINUITY` | exact for ads/credits | not always present | not used **[V]** |
| Audio fingerprint / cross-correlation | decoded PCM | works without metadata | needs DSP | **absent** **[V]** |
| Energy/speech-onset alignment | PCM envelope | cheap | ambiguous with music | **absent** **[V]** |
| Scene-change + silence anchoring | video keyframes + audio silence | good anchors | complex | **absent** **[V]** |
| Manual per-title offset table | curated data | exact | labour-intensive | feasible for small catalogue **[I]** |

`MediaExtractorCompat` can supply PCM/sample timestamps and `MetadataRetriever` can supply duration/track metadata **without full playback**; the alignment algorithm itself would be new app code. **[V]** for primitives, **[I]** for the algorithm.

---

## 5. Multiple sync points and re-anchoring

A single offset is insufficient when the cut differs. The engine should:

1. Estimate an initial offset before playback.
2. Maintain the piecewise map.
3. **Re-anchor at known landmarks** (scene changes, silent gaps, ad boundaries) where the map is trusted.
4. Re-estimate between anchors only when drift exceeds a threshold.

**Re-anchoring policy:** never re-anchor on a low-confidence match; a wrong anchor is worse than a slow drift. **[I]**

---

## 6. Drift correction mechanisms

| Mechanism | How | Cost | Suitability |
|---|---|---|---|
| Audio resampling | adjust sample rate to match clock | CPU; needs an `AudioProcessor` | ✅ if wired in |
| Variable playback speed | `PlaybackParameters.speed` | changes pitch unless resampled | ⚠️ |
| Periodic micro-seek | nudge audio by a few ms | audible glitch risk | ⚠️ |
| Insert/drop silence | `SilenceMediaSource` padding | simple; large gaps only | ✅ for padding |
| Periodic re-estimation | recompute offset every N seconds | CPU | ⚠️ |

**Verified APIs:** `PlaybackParameters` (`speed`, `pitch`, `getMediaTimeUsForPlayoutTimeMs`, `withSpeed`, `withPitch`), `StandaloneMediaClock` (`start`/`stop`/`getPositionUs`/`setPlaybackParameters`/`resetPosition`), `DefaultAudioSink` (`setOffloadMode`, `handleDiscontinuity`, `getCurrentPositionUs`). **[V]**

**Caveat:** `MergingMediaPeriod` uses a `CompositeSequenceableLoader` and `periodTimeOffsetsUs`; it does **not** resample or correct drift. **[V]**

---

## 7. Seek, pause/resume, buffering

| Event | Required behaviour |
|---|---|
| **Seek to video time t** | map `t` through the piecewise map to the audio time; seek both children; re-apply offset |
| **Pause / resume** | both children pause/resume together; offset unchanged |
| **Audio stalls independently** | policy decision: let video continue (dub lags) or pause video; must not deadlock |
| **Video stalls** | audio should pause or be muted; must not run ahead |
| **Rebuffer** | re-apply the map after the stall; re-measure drift |
| **Episode / title change** | discard fusion state; recompute per pair |
| **Speed change (user)** | `PlaybackParameters` applies to the whole player; offset map is in media time, so it remains valid |

**[I]** — no such logic exists in the app. `MergingMediaSource`'s composite loader handles buffered-period composition but not arbitrary remapping. **[V]** for the limitation.

---

## 8. Different cuts

| Cut difference |map strategy | Feasibility |
|---|---|---|
| Same cut, constant offset | 1 segment | ✅ |
| Extra/removed scenes | piecewise segments | ✅ with anchors |
| Frame-rate difference (23.976 vs 25) | per-segment `rate` ≈ 25/23.976 | ⚠️ audible if unhandled |
| PAL speed-up | `rate` ≈ 1.04 | ⚠️ |
| Reordered scenes | arbitrary piecewise map | ⚠️ fragile |
| Different ending/credits | clip or pad | ⚠️ |
| Completely different edit | — | ❌ reject |

**[I]** for all strategies.

---

## 9. Sync-engine behaviour (design, not implemented)

```
1. ESTIMATE   initial offset (metadata preferred, fingerprint fallback)
2. BUILD      TimelineMap (piecewise segments + rate)
3. CONSTRUCT  MergingMediaSource(adjustPeriodTimeOffsets=true, clipDurations=true, video, audio)
              + ClippingMediaSource for trims
              + SilenceMediaSource for padding
4. MONITOR    A/V clock difference via Player / MediaClock
5. CORRECT    resample or micro-seek above threshold
6. RE-ANCHOR  at trusted landmarks
7. FAIL SOFT  fall back to original audio if drift/mismatch exceeds threshold
```

**[V]** for every Media3 class named; **[I]** for the orchestration.

---

## 10. Measurement methods (for Phase 1)

| Test | Measures | Tool |
|---|---|---|
| Offset accuracy | A/V error at start | clapperboard/test tone or known anchor |
| Drift rate | error growth over time | periodic re-measurement |
| Seek accuracy | error after seek | seek to known landmarks |
| Recovery time | time to re-align after stall | induced buffer stall |
| Ad alignment | audio correctness across breaks | marker-based |
| Perceptual quality | lip-sync acceptability | ITU-R BT.1359-style ±60 ms window |

**[I]** — thresholds such as the ±60 ms perceptibility window are standard guidance, not measured here. No test was performed in Phase 0.5. **[U]**

---

## 11. Summary

- The app has **no** cross-file timeline machinery; only a constant subtitle offset and IntroDB segment seeks. **[V]**
- A credible design is a **piecewise-affine map** with an initial offset, multiple anchors, per-segment rate and explicit inserted-segment handling. **[I]**
- Drift correction needs resampling or micro-seek; the primitives exist (`PlaybackParameters`, `StandaloneMediaClock`, `DefaultAudioSink`) but the logic does not. **[V]** for primitives, **[V]** for absence of logic.
- Seek/pause/resume/buffer behaviour must be defined explicitly; `MergingMediaPeriod` does not provide it. **[V]** for the limitation.
- All timeline examples above are hypothetical **[A]**; no measurement was performed. **[U]**
