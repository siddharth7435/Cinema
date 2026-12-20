# Proposed Technical Architecture — Smart Audio-Video Fusion Engine

**Report:** PROPOSED_TECHNICAL_ARCHITECTURE.md
**Status:** **proposal only.** Nothing here is implemented, and no existing behaviour is changed by this document.
**Date:** 2026-12-20
**Companion reports:** `SMART_AUDIO_VIDEO_FUSION_FEASIBILITY.md`, `TIMELINE_SYNCHRONISATION_RESEARCH.md`, `STREAM_PROVIDER_AND_SOURCE_ANALYSIS.md`, `PLAYBACK_ENGINE_DEEP_ANALYSIS.md`.

> **Verification legend:** **[V]** describes an existing APK capability the proposal builds on; **[P]** proposed new component/behaviour; **[I]** inferred. Class names under "Proposed" are **suggestions**, not existing code.

---

## 1. Design principles

1. **Additive and isolated.** The fusion engine is a new module; existing playback paths (`SimpleVideoPlayer` → `BetterVideoPlayer`) remain untouched for normal sources. **[P]**
2. **Opt-in and per-title.** Fusion is attempted only for a source pair that the compatibility analyzer approves. **[P]**
3. **Fail-soft.** Any failure falls back to the original audio track with a user-visible message. **[P]**
4. **Authorised inputs only.** The engine consumes licensed/manifest-provided audio, never decrypted DRM samples. **[P]** (constraint)
5. **No new UI redesign.** The proposal adds at most a small "audio: Hindi (dub)" choice in the existing audio-track menu and a compatibility notice. **[P]**
6. **Reuse Media3 primitives** rather than introducing native code. **[P]**

## 2. Target data model [P]

```
FusionCandidate {            // one playable video source
  VideoSource video;         // existing model
  long durationUs;           // from metadata extraction
  String editionId;          // content identity, if known
  Locale audioLocale;        // desired dub locale, e.g. hi
  AdMarkers markers;         // intro/outro/recap/midroll
}

FusionAudioCandidate {       // one authorised audio source/track
  Uri audioUri;              // or a manifest audio adaptation id
  String languageCode;       // BCP-47, e.g. "hi"
  long durationUs;
  int sampleRateHz; int channelCount; String mimeType;
  boolean inManifest;        // Mode A vs Mode B
}

FusionPair {                 // an approved pairing
  FusionCandidate video;
  FusionAudioCandidate audio;
  CompatibilityReport report;
  TimelineMap timeline;      // piecewise offset/rate map
  float confidence;          // 0..1
}

TimelineMap {                // piecewise-affine alignment
  List<Segment> segments;    // {videoStartUs, audioStartUs, rate}
  long durationUs;           // merged duration (min/padded policy)
}

SyncState {                  // runtime
  long offsetUs;             // current applied offset
  float driftPpm;            // measured drift
  SyncStatus status;         // ALIGNED / DRIFTING / RESYNC / FAILED
}
```

## 3. The seven components

### 3.1 Component 1 — Source Discovery / Metadata Analyzer

**Role:** discover candidate video and audio sources for a title and extract the metadata fusion needs.

**Inputs:** `VideoSource` list from `LinksActivity`; title/episode identity; remote-config provider list; authorised audio supply (manifest tracks or licensed files).

**Outputs:** `List<FusionCandidate>`, `List<FusionAudioCandidate>`.

**Responsibilities:**
- Enumerate existing sources (already produced by the processor/extractor layer). **[V]** (the layer exists; fusion only consumes it)
- Extract duration, codec, sample rate, channel layout, language via Media3 `MetadataRetriever` / `MediaExtractorCompat`. **[V]** for the primitives; **[P]** for wiring them in
- Normalise the coarse `isHindi`/`isHindiDirect` flags into BCP-47 language codes. **[P]** (current flags are coarse — [V])
- Collect ad markers: IntroDB intro/outro/recap (existing) plus any provider mid-roll markers. **[V]** for IntroDB; **[P]** for mid-roll

**Key algorithms:** manifest parsing (DASH `AdaptationSet@lang`, HLS `#EXT-X-MEDIA` audio renditions), container metadata probing.

**Why it matters:** without this component, the compatibility analyzer has no duration/language data and every later stage is guesswork. **[I]**

---

### 3.2 Component 2 — Compatibility Analyzer

**Role:** decide whether a video/audio pair can be fused at all, and with what confidence.

**Inputs:** a candidate pair.

**Outputs:** `CompatibilityReport { verdict, reasons[], confidence, recommendedMode }`.

**Checks:**
| Check | Failure effect |
|---|---|
| Same `editionId` / same content identity | reject (different cuts) |
| Duration delta within tolerance (e.g. < 2%) | warn/reject if large |
| Audio codec decodable by platform `MediaCodec` | reject |
| Sample rate/channel layout supported | warn |
| Language is actually the requested dub | reject |
| Authorised source flag present | reject if absent |
| DRM: audio must be a manifest track or a clear licensed file | reject if it would require decryption |
| Ad-marker availability | warn |

**Verdicts:** `COMPATIBLE`, `COMPATIBLE_WITH_PADDING`, `COMPATIBLE_WITH_CLIPPING`, `INCOMPATIBLE`.

**Why it matters:** this is the gate that prevents an unusable merge. **[P]** — no such gate exists today; `LinksActivity.getStreamScore` only ranks sources by label. **[V]**

---

### 3.3 Component 3 — Timeline / Content Matcher

**Role:** build the piecewise alignment map between the video timeline and the audio timeline.

**Inputs:** an approved pair; metadata; optional PCM windows for fingerprinting.

**Outputs:** `TimelineMap`.

**Methods (in preference order):**
1. **Provider metadata** — use explicit offset/edit lists if the authorised source supplies them. **[P]**
2. **Container edit lists / manifest discontinuities** — derive anchors from `#EXT-X-DISCONTINUITY`, MP4 `elst`. **[P]**
3. **Content anchors** — match scene changes / silent gaps between the two tracks. **[P]**
4. **Audio fingerprint / cross-correlation** — last resort; requires new DSP. **[P]**

**Output structure:** a list of `(videoStartUs, audioStartUs, rate)` segments; `rate` captures speed/frame-rate differences.

**Why it matters:** this is what makes a dub stay aligned past the opening credits. **[I]** — see `TIMELINE_SYNCHRONISATION_RESEARCH.md`.

---

### 3.4 Component 4 — Sync Engine

**Role:** maintain A/V alignment during playback.

**Inputs:** `TimelineMap`; live `Player` clock; runtime drift measurements.

**Outputs:** `SyncState`; correction actions.

**Responsibilities:**
- Apply the initial offset when building the merged source. **[P]**
- Monitor drift via `Player` position callbacks / `MediaClock`. **[V]** for the clock APIs; **[P]** for drift logic
- Correct drift by (a) audio resampling via a Media3 `AudioProcessor`, (b) `PlaybackParameters` speed, or (c) a micro-seek above a threshold. **[P]**
- Re-estimate at anchors. **[P]**
- Expose `status` so the UI can show "sync lost". **[P]**

**Media3 hooks:** `MediaClock`, `PlaybackParameters`, the `audio` package's processors (119 classes bundled), `PlayerMessage`. **[V]** for presence.

**Why it matters:** without drift handling, a correct initial offset still fails within minutes. **[I]**

---

### 3.5 Component 5 — Track Selection Manager

**Role:** decide which audio the player uses, and enforce it.

**Inputs:** available tracks from the loaded media; the approved `FusionPair`; user preference.

**Outputs:** a `TrackSelectionParameters` override / a chosen `MediaSource`.

**Responsibilities:**
- For **Mode A** (in-manifest Hindi audio): select the Hindi adaptation via `TrackSelectionOverride` / `setPreferredAudioLanguage("hi")`. **[V]** — the app already has `getAvailableAudioTracks`/`setAudioTrack`; this generalizes it. **[P]**
- For **Mode B** (separate file): hand the merged source to the player (component 6). **[P]**
- Remember the user's dub preference per title. **[P]**

**Why it matters:** this is the smallest component and reuses the existing audio-track UI. **[V]** for the existing API.

---

### 3.6 Component 6 — Playback Integration Layer

**Role:** construct the Media3 source graph and hand it to the existing player without altering existing behaviour.

**Inputs:** `FusionPair`, `TimelineMap`.

**Outputs:** a `MediaSource` ready for `BetterVideoPlayer.setSource(...)`.

**Construction (Mode B) [P]:**
```
videoSource  = ProgressiveMediaSource / HlsMediaSource / DashMediaSource (video, no audio)
audioSource  = ProgressiveMediaSource (audio only) 
merged = new MergingMediaSource(
             /*adjustPeriodTimeOffsets*/ true,
             /*clipDurations*/ true,
             videoSource, audioSource)
if (audio shorter) merged = new ConcatenatingMediaSource(merged, SilenceMediaSource(...))
if (need to trim intro) merged = new ClippingMediaSource(merged, startUs, endUs)
```
**[V]** for every class used; **[P]** for the wiring.

**Construction (Mode A) [P]:** a normal `MediaSource` with a `TrackSelectionParameters` override selecting the Hindi audio adaptation.

**Integration point:** add an overload `BetterVideoPlayer.setFusionSource(MediaSource, FusionMetadata)` that bypasses the single-URL `setSource` path. **[P]** Existing `setSource(Uri, Map)` is unchanged. **[V]** for the existing method.

**Why it matters:** this is the only component that touches playback, and it is deliberately narrow. **[P]**

---

### 3.7 Component 7 — Failure / Fallback Manager

**Role:** detect and recover from fusion failures.

**Inputs:** player errors, `SyncState`, compatibility verdicts.

**Outputs:** fallback actions, user messages, telemetry.

**Failure classes and responses:**
| Failure | Response |
|---|---|
| Metadata extraction fails | mark incompatible; hide fusion option |
| Compatibility check fails | hide fusion option |
| Audio decode error (`MediaCodecAudioRenderer error`) | fall back to original audio; message |
| Drift exceeds threshold | attempt resync; if it fails, fall back |
| Source error / link expired | existing error path (unchanged) |
| Seek causes loss of sync | re-apply timeline map |
| DRM error | fall back; never attempt circumvention |

**Why it matters:** the existing app already has error dialogs for codec/source errors; the fallback manager extends that pattern. **[V]** for existing error handling; **[P]** for fusion-specific cases.

## 4. End-to-end flow [P]

```
LinksActivity builds VideoSource list (existing)
        │
        ▼
Source Discovery / Metadata Analyzer  ──► FusionCandidate(s), FusionAudioCandidate(s)
        │
        ▼
Compatibility Analyzer ──► CompatibilityReport (gate)
        │  approved
        ▼
Timeline / Content Matcher ──► TimelineMap
        │
        ▼
Track Selection Manager ──► mode A override | mode B merged source
        │
        ▼
Playback Integration Layer ──► BetterVideoPlayer.setFusionSource(...)
        │
        ▼
Sync Engine (runtime) ──► drift correction / status
        │
        ▼
Failure / Fallback Manager ──► fallback or continue
```

## 5. Mapping to existing app structure

| Existing class | Fusion role | Change |
|---|---|---|
| `models.VideoSource` | source input | add optional fusion metadata fields (or a side model) |
| `activities.LinksActivity` | entry point; source list | add fusion gating + menu entry |
| `bvp.BetterVideoPlayer` | playback host | add `setFusionSource(...)`; keep `setSource` intact |
| `bvp.subtitle.CaptionsView` | subtitle offset | unchanged (fusion does not use it) |
| `models.IntroDbResponse` | intro/outro/recap markers | consumed by component 1 |
| `helpers.q` | external player | unchanged (fallback path) |
| `services.FVDownloadService` | offline | unchanged |

**[P]** for all changes; none are made in Phase 0.

## 6. Non-goals

- No UI redesign, no new screens beyond a small audio-choice entry. **[P]**
- No change to existing streaming/source behaviour. **[P]**
- No DRM circumvention, no scraping of unauthorised audio. **[P]**
- No server-side component in the app repo. **[P]**
- No transcoding/remuxing on device. **[P]**

## 7. Buildability assessment

| Component | New code | Reuses | Risk |
|---|---|---|---|
| 1 Metadata analyzer | medium | `MetadataRetriever`, `MediaExtractorCompat`, manifest parsers | low |
| 2 Compatibility analyzer | low | existing `VideoSource` flags | low |
| 3 Timeline matcher | high | `MergingMediaSource` offsets | high |
| 4 Sync engine | high | `MediaClock`, audio processors | high |
| 5 Track selection | low | `getAvailableAudioTracks`/`setAudioTrack` | low |
| 6 Playback integration | medium | `MergingMediaSource`, `ClippingMediaSource`, `SilenceMediaSource` | medium |
| 7 Fallback manager | low | existing error dialogs | low |

The overall risk is dominated by components 3 and 4, which are also the least supported by existing app code. **[I]**

## 8. Evidence index

| Claim | Evidence |
|---|---|
| Media3 1.9.2 and primitives | `PLAYBACK_ENGINE_DEEP_ANALYSIS.md` §9 |
| `VideoSource` has no pairing fields | `phase0/analysis/src/flix_com_vision_models_VideoSource.java` |
| Existing audio-track API | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java` |
| Existing error handling | `phase0/analysis/src/flix_com_vision_activities_player_SimpleVideoPlayer.java` |
| `MergingMediaSource` duration semantics | `phase0/analysis/src/androidx_media3_exoplayer_source_MergingMediaSource.java` |
| IntroDB markers | `phase0/analysis/src/flix_com_vision_models_IntroDbResponse.java` |
