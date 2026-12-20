# Mark I — Pairing & Compatibility Architecture

Status: **designed, pure-JVM core implemented and unit-tested, Android/Media3
layer authored but NOT compiled or run (no Android SDK in this sandbox).**
No device playback result is claimed. See [TEST_RESULTS.md](TEST_RESULTS.md).

---

## 1. Scope

FlixVision plays a single stream. Mark I adds two independent capabilities:

| | Mode A | Mode B |
|---|---|---|
| What | Hindi audio already inside the manifest | Hindi audio in a **separate** authorised source |
| Mechanism | `TrackSelectionOverride` on the audio track group | `MergingMediaSource` (video source + audio source) |
| Existing API | `BetterVideoPlayer.setAudioTrack(M4.n)` — unchanged | none today |
| Requires | multi-track manifest + real language tags | authorised pair + metadata + gate approval |

Mode A is the primary, lowest-risk path. Mode B is gated and secondary.

## 2. Provider/content rule

The architecture is **content-independent**. It contains no provider endpoint,
no URL template and no scraped source. Integrating a real source requires the
integrator to supply, per title:

1. a video source descriptor (URL + headers + mime type),
2. an audio source descriptor (same),
3. edition/cut identity (content id or edition id),
4. the initial A/V offset (measured or provider-declared),
5. any inserted-segment map, or an explicit statement that there is none.

Nothing in this layer invents any of these. If an authorised source or timing
metadata is missing, the pair is **not** fused and the user keeps original
audio. There is no fixed-second trimming, no guessed timestamp, and no label
based language detection.

## 3. Model

`core/.../Models.kt` — pure JVM, no Media3 imports, unit-testable.

- `MediaMetadata` — values actually read from a container/manifest:
  duration, video codec/width/height/frame rate, audio codec/sample rate/
  channels, language tag, DRM flag, timestamp availability, raw extras.
- `AudioTrackInfo` — one audio track exposed by Media3: group id, track index,
  **language tag**, label, mime type, sample rate, channels, selected.
- `SourceDescriptor` — URL, mime type, headers, referer, optional metadata.
- `EditionInfo` — edition id, content id, runtime, frame rate.
- `FusionPair` — video + audio descriptors, requested language, edition,
  initial offset, optional `TimelineMap`, inserted segments, `authorised` flag,
  `audioInManifest` flag.
- `InsertedSegment` — start/end, kind (`AD`, `PROMO`, `IDENT`, `INTRO`,
  `OUTRO`, `RECAP`, `UNKNOWN`), presence in each side, and `authoritative`
  (came from a manifest marker or provider data, not from guessing).

### 3.1 Language identification

`Language.kt` recognises Hindi from real language tags only: `hi`,
case/underscore-insensitive, including BCP-47 variants (`hi-IN`, `hi-Latn`,
`hi-Deva`). Provider labels such as "HindiAudio" or a filename such as
`movie.hindi.mp4` are **never** used. A track with no language tag is reported
as `NoLanguageMetadata`, never guessed.

### 3.2 Timeline map

`TimelineMap.kt` is a piecewise-affine map `audioTime = (videoTime - v0)*rate + a0`.
It exists because a single constant offset is not enough: different cuts, PAL
speed-up and inserted segments all change the offset over the title.

- `constant(offsetUs, durationUs)` — the degenerate single-segment case.
- `fromAnchors(anchors, durationUs)` — build segments from aligned anchor pairs;
  the final anchor's rate is **extended**, not reset to 1.0.
- `audioTimeForVideoTime` / `videoTimeForAudioTime` — inverse lookup.
- `validate()` — contiguity and overlap checks.

#### Duration semantics (important)

Verified against the bundled Media3 1.9.2: `MergingMediaSource` with
`clipDurations = true` clips the merged timeline to the **shortest** child. It
does not pad a shorter audio track. This model therefore reports:

- `mergedDurationUs = min(videoExtent, audioExtent)`
- `lostAudioTailUs`, `lostVideoTailUs` — the tail the merge will drop.

Keeping the full video while padding a shorter audio track would need a custom
`MediaSource`; that is explicitly **out of scope for Mark I** (see
[TEST_RESULTS.md](TEST_RESULTS.md) — not implemented, not claimed).

## 4. Compatibility gate

`CompatibilityGate.kt` classifies a pair into four tiers. It never silently
merges incompatible editions.

| Tier | Meaning | Required action |
|---|---|---|
| **T1** | Direct — same edition, duration matches within a tight tolerance | merge with `clipDurations = true` |
| **T2** | Compatible after a supported correction — constant offset, small runtime delta (clip to shorter side), sample-rate conversion | apply corrections, then merge |
| **T3** | Needs reliable segment-level timeline (piecewise map, inserted segments) | only with a verified `TimelineMap`; otherwise refuse |
| **T4** | Incompatible / insufficient — different edition, no duration/timestamps, DRM on either side, no language metadata, gate cannot establish identity | **refuse; restore original audio** |

Rules that drive the tier:

- no duration or no timestamps on either side → T4;
- declared edition ids differ → T4;
- missing edition id → confidence reduced and an `EDITION_CHECK` correction is
  recorded, but timing equality can still be T1/T2 (this is a confidence
  downgrade, not an invented correction);
- runtime delta above the tight tolerance → T2 with `CLIP` (merged timeline is
  the shorter side);
- piecewise/timeline present → T3 unless a verified map is supplied;
- audio language not Hindi and not missing → T4 (wrong language);
- audio sample rate / channel count absent while video/audio differ → T4;
- either side DRM-protected → T4 (no circumvention, no silent merge).

`Report` carries `tier`, `requiredCorrections`, `confidence` (0..1) and a list
of human-readable `reasons`. Nothing is reported as "compatible" without both
metadata objects being present and non-null.

## 5. Planner and fallback

`FusionPlanner.plan(input)` produces a `Plan` with `mode` (`MODE_A`,
`MODE_B`, `REJECT`), the gate `Report`, the `TimelineMap` (Mode B only), the
corrections and the fallback decision. `playable = mode != REJECT`.

`FallbackPolicy` decides, per failure kind, what the user sees and whether the
original track is restored. Failure kinds include compatibility rejection,
metadata unavailable, source unavailable, decoder failure and sync unreliable.

`SyncPolicy` defines the drift thresholds and actions used by the (future)
runtime sync monitor. Mark I does not implement an active drift corrector; the
policy and thresholds are defined so the behaviour is explicit and testable.

## 6. Android/Media3 layer

`android/.../Media3Mappings.kt` maps `Tracks`/`Format` onto the core model.
`AndroidMediaMetadataAnalyzer` uses Media3 `MetadataRetriever`
(`retrieveDurationUs`, `retrieveTrackGroups`) with the same source factory the
player uses, and never reads filenames or labels. `ModeATrackSelector` wraps
`TrackSelectionOverride` exactly like the existing `setAudioTrack`. 
`HindiAudioSession` orchestrates Mode A → Mode B → fallback and owns a `Status`
(`IDLE`, `ORIGINAL`, `MODE_A`, `MODE_B`, `MODE_A_FAILED`, `MODE_B_FAILED`) plus
a user-facing `userMessage`.

### 6.1 Status honesty

`Status.MODE_B` is only ever set after **both** sources were analysed, the gate
approved the pair, and `MergingMediaSource` was constructed without throwing.
`MODE_B_FAILED` / `MODE_A_FAILED` always set a non-blank `userMessage` and the
caller restores ordinary single-source playback. A "4K Hindi" claim is never
shown from the UI layer unless `Status.MODE_B` (or `MODE_A`) was actually
reached — the UI only reads `session.status` / `session.userMessage`.

## 7. Integration into the existing app

The existing player keeps working untouched for every case Mark I does not
handle. The minimal hook is: before showing the audio button, if the source is
a Mode B candidate, run `HindiAudioSession.tryModeB(...)`; on
`MODE_B_FAILED` show `userMessage` and continue with the original source. The
existing `getAvailableAudioTracks()` / `setAudioTrack(M4.n)` API is preserved;
Mode A only adds language-tag-driven selection alongside it.

See [BUILD_AND_TEST.md](BUILD_AND_TEST.md) for the build/test commands and
[INTEGRATION.md](INTEGRATION.md) for the concrete call sites.
