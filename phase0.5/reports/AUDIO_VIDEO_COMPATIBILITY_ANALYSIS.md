# 02 — Audio/Video Compatibility Analysis (Phase 0.5)

**Report:** AUDIO_VIDEO_COMPATIBILITY_ANALYSIS.md
**Target:** `flix.com.vision` 4.5.0r, Media3/ExoPlayer 1.9.2
**Date:** 2026-12-20
**Scope:** static analysis of the APK plus Media3 semantics. No playback test was run; no content was downloaded. **[U]** for anything requiring real streams.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred · **[U]** unverifiable here · **[A]** assumption for a hypothetical example · **[R]** redacted.

---

## 1. Purpose

Before any fusion can be attempted, a video source and an audio source must be judged **compatible**. This report defines the metadata that must be compared, how to obtain it from the bundled components, the failure modes, and a four-tier compatibility model with explicit fallback rules.

---

## 2. The metadata fusion actually needs

| Attribute | Why it matters | Where it comes from | Status in app |
|---|---|---|---|
| **Container** (MP4/MKV/WebM/TS/HLS/DASH) | determines extractor and whether audio is a separate track | `MediaExtractorCompat.getTrackCount`, manifest type | app detects HLS/DASH/Progressive by URL **[V]** |
| **Video codec** (H.264/HEVC/VP9/AV1) | hardware decode support on TV SoC | `Format.sampleMimeType`, `DefaultAudioSink.getFormatSupport` analogue for video | `video/hevc` preferred **[V]** |
| **Audio codec** (AAC/AC-3/E-AC-3/MP3/Opus/DTS) | decode support; some TVs lack DTS/AC-3 | `Format.sampleMimeType` | no audio-mime preference set **[V]** |
| **Duration** (video vs audio) | merge/clip/pad policy | `MetadataRetriever.retrieveDurationUs`, timeline | not extracted today **[V]** |
| **Sample rate** (44.1 vs 48 kHz) | resampling/drift | `Format.sampleRate` | not extracted **[V]** |
| **Channel count / layout** (mono/stereo/5.1/7.1) | downmix, silence risk | `Format.channelCount`, `Format.channelCount`+`AudioAttributes` | not extracted **[V]** |
| **Language code** (BCP-47) | confirm the dub is actually Hindi | `Format.language` | app uses coarse `isHindi` flags **[V]** |
| **Timestamps / edit lists** (MP4 `elst`, HLS `#EXT-X-DISCONTINUITY`) | anchor derivation | container/manifest | not used **[V]** |
| **Frame rate** (23.976 / 25 / 29.97) | runtime/drift | `Format.frameRate` | not extracted **[V]** |
| **Intro/outro/recap/scene** | skip + alignment anchors | IntroDB segments | intro/outro/recap only **[V]** |
| **Edition identity** | same cut? | provider metadata / content id | **absent** **[V]** |

**Key point:** the app's `VideoSource` model carries **none** of these. Quality is inferred from label text (`4k`, `1080`, …) and language from boolean flags. **[V]**

---

## 3. Obtaining the metadata with bundled components

Both primitives are bundled but **unused by app code**. **[V]**

### 3.1 `MetadataRetriever` (high level)
```
MetadataRetriever.retrieveMetadata(Context, MediaItem)      // convenience
MetadataRetriever.retrieveMetadata(MediaSource.Factory, MediaItem)
MetadataRetriever.retrieveDurationUs()  -> ListenableFuture<Long>
MetadataRetriever.retrieveTimeline()    -> ListenableFuture<Timeline>
MetadataRetriever.retrieveTrackGroups() -> ListenableFuture<TrackGroupArray>
MetadataRetriever.setMaximumParallelRetrievals(int)  // DEFAULT = 5
```
Suitable for duration, track list, mime types, language, channel count, sample rate. **[V]**

### 3.2 `MediaExtractorCompat` (low level)
```
getTrackCount(), getTrackFormat(int), getSampleTime(), getSampleFlags(),
readSampleData(...), advance(), seekTo(...), getDrmInitData(), getPsshInfo(),
getCachedDuration(), getMetrics()
```
Suitable for per-sample timestamps, edit-list/discontinuity inspection and PCM windows for alignment. **[V]**

### 3.3 Manifest-derived metadata
DASH `AdaptationSet@lang`, `@codecs`, `@contentType`; HLS `#EXT-X-MEDIA` audio renditions. The app already parses HLS/DASH for playback, so manifest metadata is the cheapest source of language/codec/sample-rate. **[I]**

---

## 4. Compatibility checks and failure modes

| Check | Method | Failure effect | Severity |
|---|---|---|---|
| Audio codec decodable | `MediaCodec` info / `DefaultAudioSink.getFormatSupport` analogue | silence or decode error | **fatal** |
| Sample rate supported | `Format.sampleRate` vs sink | resampling needed | warn |
| Channel layout supported | `Format.channelCount` vs device | wrong downmix / silence | warn/fatal |
| Language is the requested dub | `Format.language` / manifest `lang` | wrong audio | **fatal** |
| Duration delta within tolerance | `abs(v-a)/v < 2%` | drift/ending loss | warn/fatal |
| Frame rate / runtime ratio | `Format.frameRate`, durations | linear drift | **fatal** if unmapped |
| Edition identity | provider id / content hash | different cut | **fatal** |
| DRM | `getDrmInitData` / `getPsshInfo` | cannot merge clear samples | **fatal** (constraint) |
| Ad markers available | IntroDB / manifest | cannot align ads | warn |
| Authorised source | provenance flag | out of scope | **fatal** (constraint) |

---

## 5. Compatibility tiers

| Tier | Definition | Example | Action |
|---|---|---|---|
| **T1 — Fully compatible** | Same edition, same runtime (±0.5%), same frame rate, decodable audio, same ad structure, authorised | authorised Hindi dub supplied with the 4K remux | fuse directly |
| **T2 — Compatible after correction** | Same edition, but constant offset, duration delta < 2%, or sample-rate/layout mismatch that the sink can resample | dub starts 1.5 s late; 44.1 kHz vs 48 kHz | apply offset / clip / pad, then fuse |
| **T3 — Partially compatible** | Same title but different cut, or ad structure differs, or drift needs continuous correction | theatrical vs extended cut; PAL speed-up | fuse with piecewise map + drift engine, **or** restrict to a known segment |
| **T4 — Incompatible** | Different edition, DRM-protected video, undecodable audio, unauthorised source, or no alignment data | dubbed TV cut vs film cut | **do not fuse**; fall back to original audio |

### 5.1 Fallback rules (ordered)

1. If **T1/T2** → build the fused source; keep the original audio track available for instant revert. **[P]**
2. If **T3** → fuse only when a piecewise map + drift engine is available; otherwise show "Hindi dub not available for this source" and keep original audio. **[P]**
3. If **T4** → never offer fusion; hide the option. **[P]**
4. On any runtime failure (decode error, drift > threshold, source error) → fall back to the original audio track and surface a message. **[P]**
5. Never fall back to an unauthorised audio source. **[P]** (constraint)

---

## 6. Hypothetical compatibility examples

### Example 1 — T1 (fully compatible) [A]
```
Video: movie_4k.mkv  HEVC 3840x2160  23.976 fps  02:14:07.200  HDR
Audio: movie_hi.mkv  AAC  48 kHz  5.1  lang=hi        02:14:07.200
→ durations equal, frame rate equal, codec decodable, language hi
→ Tier 1: fuse with offset 0
```

### Example 2 — T2 (after correction) [A]
```
Video: 02:14:07.200 @ 23.976 fps
Audio: 02:13:58.400 @ 23.976 fps, starts 1.5 s late, 44.1 kHz stereo
→ duration delta 0.05% (<2%), constant offset -1.5 s, resample 44.1→48 kHz
→ Tier 2: apply offset -1.5 s, resample, fuse
```

### Example 3 — T3 (partial) [A]
```
Video: 02:14:07.200 (theatrical)
Audio: 02:21:40.000 (extended cut, extra scenes at 00:48:10 and 01:31:22)
→ runtimes differ; piecewise map required:
   video [0, 00:48:10)      ↔ audio [0, 00:48:10)
   video [00:48:10, 01:31:22) ↔ audio [00:52:40, 01:35:52)   (audio has +4:30 extra)
   video [01:31:22, end)     ↔ audio [01:35:52, end)
→ Tier 3: fuse only with a piecewise map + drift engine
```

### Example 4 — T4 (incompatible) [A]
```
Video: 4K WEB-DL, Widevine-protected
Audio: clear Hindi dub file
→ merging would require decrypting the video
→ Tier 4: do not fuse (DRM / constraint)
```

---

## 7. Edition matching

Edition identity is the strongest predictor of fusion success and the app has **no** representation of it. **[V]** Options, cheapest first:

1. **Provider-supplied edition id** — a licensed source exposes a content/edition identifier. **[I]**
2. **Runtime + frame rate fingerprint** — exact runtime equality at the same frame rate is strong evidence of the same cut. **[I]**
3. **Scene/credit alignment** — match opening/closing credit structure. **[I]**
4. **Manual per-title table** — exact but labour-intensive; feasible for a small catalogue. **[I]**

Without an edition signal, a duration delta > ~2% or a frame-rate mismatch should downgrade the pair to T3/T4. **[I]**

---

## 8. Intro/outro/scene handling

- **IntroDB** supplies `intro`, `outro`, `recap` segments with `start_ms`/`end_ms` and a `skip_intro_enabled` gate. **[V]**
- Skipping intro/outro on a fused timeline is only safe if the **same segments exist in both** tracks. If the dub has a different intro, a single skip seek will desync. **[I]**
- Scene markers are not available from IntroDB; only intro/outro/recap. **[V]**

---

## 9. Summary

- Fusion requires a metadata set the app does not currently collect; the primitives to collect it (`MetadataRetriever`, `MediaExtractorCompat`) are bundled but unused. **[V]**
- Compatibility is best expressed as **four tiers** with deterministic fallback rules; T1/T2 are safe, T3 is gated, T4 is refused. **[I]**
- Edition identity and DRM status are hard gates; without them, fusion must be refused or restricted. **[V]** for absence, **[I]** for the gating policy.
- All examples above are hypothetical and labelled **[A]**; no compatibility test was performed. **[U]**
