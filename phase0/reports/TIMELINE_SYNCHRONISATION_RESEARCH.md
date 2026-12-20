# Timeline Synchronisation Research — FlixVision v4.5.0r

**Report:** TIMELINE_SYNCHRONISATION_RESEARCH.md
**Topic:** how to keep a separate Hindi audio track aligned to a 4K original-language video, and how to handle ad breaks, duration differences and timeline offsets.
**Date:** 2026-12-20
**Scope:** research/feasibility. No code was written or changed.

> **Verification legend:** **[V]** verified in the APK; **[I]** inferred/research; **[U]** unverifiable. General signal-processing statements are **[I]** unless tied to an APK artifact.

---

## 1. Why synchronisation is the hard part

Merging two media streams is easy; keeping them perceptually aligned for a 2-hour film is not. Four independent problems must be solved:

1. **Initial offset** — where does the dub start relative to the video?
2. **Drift** — do the two clocks/aggressively different runtimes stay aligned?
3. **Structural mismatch** — ads, credits, and cuts that exist in one and not the other.
4. **Seek/transition behaviour** — what happens when the user seeks, the buffer stalls, or the episode changes.

The app today solves **none** of these for a cross-file pair; it only has a global subtitle offset and IntroDB segment seeks. **[V]**

## 2. Existing timing mechanisms in the app [V]

| Mechanism | Where | Behaviour |
|---|---|---|
| Subtitle cue offset | `bvp.subtitle.CaptionsView.m`, `setOffSet`/`getOffset` | a single constant ms added to every cue (`p6 + this.m`) |
| Segment skip | IntroDB `intro`/`outro`/`recap` (`start_ms`, `end_ms`) | seek the single player to `end_ms` |
| Auto-play threshold | `C4.H` polling `Runnable` (3 s) | uses `pref_auto_play_minutes` (default 3) or IntroDB segment start |
| Source-type timing | `MergingMediaSource.adjustPeriodTimeOffsets` / `clipDurations` | aligns period start offsets and clips to the minimum child duration — **only if the app used it, which it does not** |
| Player clock | `ExoPlayer` / `MediaClock` / `PlaybackParameters` | standard ExoPlayer position/speed |

**Key gap:** there is no piecewise/segmented timeline map, no per-source offset field, and no drift handling. **[V]**

## 3. Clock domains and drift model

Two independent files have independent presentation clocks. Sources of misalignment:

| Source | Effect | Typical magnitude |
|---|---|---|
| Different start offset | constant shift | 0–several seconds |
| Different runtime (cut) | linear drift | minutes over a film |
| Frame-rate difference (23.976 vs 25) | linear drift | ~4% speed difference |
| Sample-rate difference (44.1 vs 48 kHz) | slow drift if not resampled | seconds per hour |
| Independent resample clocks | jitter/drift | small, variable |
| Buffering/stall | transient | buffer-dependent |
| Seek | re-initialisation | depends on seek target |

**[I]** — magnitudes are typical industry values; no measurement was possible without content.

A robust sync engine must treat alignment as a **piecewise-affine map** (segments with offset + rate), not a single constant. **[I]**

## 4. Offset-detection methods

| Method | Input | Strength | Weakness | Feasibility here |
|---|---|---|---|---|
| **Manifest metadata** | DASH `SegmentBase`/`HLS` timestamps, or an Edit/`edvd` list | exact, cheap | only if the provider exposes it | ⚠️ depends on provider |
| **Container edit lists** | MP4 `elst`, HLS `#EXT-X-DISCONTINUITY` | exact for ads/credits | not always present | ⚠️ |
| **Audio fingerprint** | decoded PCM of both tracks | works without metadata | needs DSP; app has none | ⚠️ requires new native/codec work |
| **Cross-correlation** | short PCM windows | accurate for constant offset | O(N) cost; needs clear speech | ⚠️ |
| **Speech-onset / energy alignment** | PCM envelope | cheap, no fingerprint library | ambiguous in music/effects | ⚠️ |
| **Scene-change + silence anchoring** | video keyframes + audio silence | good anchor points | complex | ⚠️ |
| **Forced alignment (ASR)** | transcript + audio | very accurate | needs speech recognition | ❌ on-device, privacy |
| **Manual per-title offset table** | curated data | exact | labour-intensive | ✅ for a small catalogue |

**[I]** for all method assessments; the app currently has **none** of the required DSP. Media3's `MediaExtractorCompat` and `MetadataRetriever` could extract PCM/metadata without full playback, but they are unused and would still need an alignment algorithm implemented in app code. **[V]** for the unused primitives.

## 5. Drift-correction mechanisms

| Mechanism | How it works | Cost | Suitability |
|---|---|---|---|
| **Resample audio** | adjust sample rate to match clock | CPU; Media3 has `SonicAudioProcessor`-style capability | ✅ if a processor is wired in |
| **Variable playback speed** | `PlaybackParameters.speed` | changes pitch unless resampling | ⚠️ |
| **Periodic micro-seek** | nudge audio track by a few ms | audible glitch risk | ⚠️ |
| **Insert/drop silence** | `SilenceMediaSource` padding | simple; only for large gaps | ✅ for padding |
| **Re-anchor at scene changes** | reset offset at known anchors | needs anchor map | ⚠️ |
| **Periodic re-estimation** | recompute offset every N seconds | CPU | ⚠️ |

**[I]** — Media3 bundles audio processors (the `audio` package is present, 119 classes), so resampling is plausible, but no app code uses them. **[V]** for package presence.

## 6. Ad and structural mismatch handling

| Situation | Approach | Prerequisite |
|---|---|---|
| Ads only in video (baked) | clip them out of the video timeline and pad/extend audio | ad markers |
| Ads only in audio | clip audio, hold video | ad markers |
| Ads in both, different positions | build a piecewise map: video segment ↔ audio segment | markers for both |
| SSAI ads | use `ServerSideAdInsertionMediaSource` / manifest ad markers | manifest support |
| Intro/outro/recap | IntroDB segments (already present) | IntroDB coverage |

The app has **no mid-roll ad markers**. **[V]** Only IntroDB intro/outro/recap exists. Therefore ad handling in Mode B depends entirely on obtaining markers from an authorised source. **[I]**

## 7. Duration mismatch handling

Verified Media3 behaviour: `MergingMediaSource` with `clipDurations=true` clips the merged timeline to the **minimum** child duration. **[V]** It does not pad. Padding requires `SilenceMediaSource` or a custom `MediaPeriod`. **[V]** for the primitive.

| Case | Options |
|---|---|
| Audio shorter than video | pad audio with silence to video length, **or** clip video |
| Audio longer than video | clip audio, **or** extend video (not possible) |
| Ending differs (credits) | prefer clipping to the shorter; expose a "full video" fallback |

## 8. Seek and transition behaviour

A fused timeline must define:
- How a seek to video time `t` maps to audio time `t + offset(t)` (piecewise map).
- What happens at ad boundaries (skip or play).
- What happens when the audio stream stalls independently (do not let it stall the video, or do — policy decision).
- Whether the fusion state survives episode changes (it should not; recompute per pair).

**[I]** — no such logic exists in the app. `MergingMediaSource`'s `CompositeSequenceableLoader` handles buffered-period composition but not arbitrary remapping. **[V]** for the limitation.

## 9. Proposed sync-engine behaviour (research-level)

1. **Estimate** an initial offset before playback (metadata or fingerprint).
2. **Maintain** a piecewise offset map `(videoStart, audioStart, rate)`.
3. **Monitor** A/V clock difference via `Player` callbacks / `MediaClock`.
4. **Correct** drift by resampling or, above a threshold, by a micro-seek.
5. **Re-estimate** at anchors (scene changes, silent gaps).
6. **Handle ads** by consulting the segment map; skip or pad as configured.
7. **Fail soft**: if drift or mismatch exceeds a threshold, fall back to the original audio track and surface a message.

This is the basis for component 4 of the proposed architecture in `PROPOSED_TECHNICAL_ARCHITECTURE.md`. **[I]**

## 10. Measurement and validation methods

| Test | What it measures | Tool |
|---|---|---|
| Offset accuracy | A/V alignment error at start | clapperboard/test tone, or known anchor |
| Drift rate | error growth over time | periodic re-measurement |
| Seek accuracy | error after seek | seek to known landmarks |
| Recovery time | time to re-align after stall | induced buffer stall |
| Ad alignment | audio correctness across breaks | marker-based |
| Perceptual quality | lip-sync acceptability | ITU-R BT.1359-style subjective test (±60 ms window) |

**[I]** — thresholds such as the ±60 ms perceptibility window are standard lip-sync guidance, not measured here.

## 11. Summary

- The app has **no** cross-file timeline machinery; only a constant subtitle offset and IntroDB segment seeks. **[V]**
- Media3 1.9.2 provides merging, clipping, silence-padding and (unused) metadata/audio-processor primitives. **[V]**
- A credible sync engine needs an offset estimator, a piecewise offset map, drift correction and ad markers. None exist; all are implementable but non-trivial, and the DSP/alignment work is the main new engineering cost. **[I]**
- The cheapest accurate offsets come from **provider metadata**; the most expensive come from **client-side fingerprinting**, which the app cannot currently do. **[I]**
