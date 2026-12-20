# 05 — Media3 / ExoPlayer Implementation Options (Phase 0.5)

**Report:** MEDIA3_IMPLEMENTATION_OPTIONS.md
**Target:** `flix.com.vision` 4.5.0r, Media3/ExoPlayer **1.9.2**
**Date:** 2026-12-20
**Scope:** option analysis only. Nothing was implemented and no dependency was added.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred · **[U]** unverifiable here · **[A]** assumption/hypothetical · **[R]** redacted.

---

## 1. Method and a warning

Every option below is classified into one of four buckets:

| Bucket | Meaning |
|---|---|
| **(1) Already used** | the app's own code references it today — integration is proven |
| **(2) Bundled but unused** | the class is inside the APK but **no `flix.com.vision.*` code references it** — available, but unproven in this app |
| **(3) Needs custom development** | no suitable class exists; new app code (or a new dependency) is required |
| **(4) Impractical / unreliable** | technically present but not dependable for this use, or blocked by constraints |

> **Warning:** a bundled class is **not** an integrated feature. In this APK, `MergingMediaSource`, `ClippingMediaSource`, `SilenceMediaSource`, `MetadataRetriever`, `MediaExtractorCompat`, `AdsMediaSource` and `ServerSideAdInsertionMediaSource` are all present **and all unused**. **[V]** Assuming otherwise would be a serious scoping error.

The "unused" classification was established by grepping every decompiled app class (`flix_com_vision*.java`) for each class name: **zero matches**. **[V]**

---

## 2. Bucket (1) — already used by the app

| Feature | Class / API | Verified use |
|---|---|---|
| Progressive playback | `ProgressiveMediaSource` | `BetterVideoPlayer.f(Uri, Map)` |
| HLS playback | `HlsMediaSource` | URL/`m3u8`/`playlist` detection |
| DASH playback | `DashMediaSource` | `.mpd` detection |
| Track selection | `DefaultTrackSelector`, `TrackSelectionOverride`, `TrackSelectionParameters` | `setAudioTrack(M4.n)` via override |
| Audio-track enumeration | `Player.getCurrentTracks` → `M4.n` list | `getAvailableAudioTracks()` |
| Load control | `DefaultLoadControl` (40 s / 90 s / 2 s / 10 s, 128 MiB) | constructor |
| Renderers | `DefaultRenderersFactory` (ext mode ON, decoder fallback, float off) | constructor |
| Data source | `DefaultDataSource` → `OkHttpDataSource` → `CacheDataSource` | `e(Map)` |
| Cache | `SimpleCache` + `NoOpCacheEvictor` | `services.b` |
| DRM | Media3 `drm` + `offline` | Widevine/ClearKey, `DownloadHelper` |
| Speed | `PlaybackParameters` (player-level) | `setPlaybackSpeed` |
| Subtitle offset | `CaptionsView.m` | global constant shift |
| Segment skip | IntroDB intro/outro/recap | `skip_intro_enabled` |

**[V]** for all rows.

---

## 3. Bucket (2) — bundled but unused

These are the fusion-relevant classes. They are **inside the APK** but the app never calls them. **[V]**

| Class | Verified capability | What using it would require |
|---|---|---|
| `MergingMediaSource` | merge N sources; `adjustPeriodTimeOffsets`, `clipDurations`; `IllegalMergeException` only on period-count mismatch | new source-graph construction + pair model |
| `MergingMediaPeriod` | `CompositeSequenceableLoader` + `periodTimeOffsetsUs` | implicit in `MergingMediaSource` |
| `ClippingMediaSource` (+ `$Builder`) | start/end trim, initial discontinuity, dynamic clipping | offsets must come from somewhere |
| `ClippingMediaPeriod` | clamps `seekToUs`/`getBufferedPositionUs` to the clip range | implicit |
| `SilenceMediaSource` (+ `$Factory.setDurationUs`) | 44.1 kHz stereo 16-bit PCM padding | padding policy |
| `ConcatenatingMediaSource` | join items/periods | episode/segment handling |
| `WrappingMediaSource` | delegating hooks for custom sources | base for custom `MediaSource` |
| `MetadataRetriever` | `retrieveDurationUs`, `retrieveTimeline`, `retrieveTrackGroups` | wiring + a `MediaSource.Factory` |
| `MediaExtractorCompat` | sample-level extraction, DRM init data | alignment algorithm |
| `PlaybackParameters` | `speed`, `pitch`, `getMediaTimeUsForPlayoutTimeMs` | drift-correction logic |
| `StandaloneMediaClock` | independent clock | custom clock for the audio child |
| `DefaultAudioSink` | `OUTPUT_MODE_*`, `setOffloadMode`, `handleDiscontinuity`, `getFormatSupport` | audio pipeline changes |
| `ads.AdsMediaSource` | CSAI via `AdsLoader` + `AdViewProvider` | an `AdsLoader` implementation |
| `ads.ServerSideAdInsertionMediaSource` | SSAI via `AdPlaybackStateUpdater` | SSAI-aware source |
| `common.AdPlaybackState` | ad group/state model | ad state wiring |
| `DefaultMediaSourceFactory` setters | `setServerSideAdInsertionMediaSourceFactory`, `setAdsLoaderProvider`, `setAdViewProvider`, `setLocalAdInsertionComponents` | factory wiring |

**Assessment:** using any of these is *possible without adding a dependency* (they are already in the APK), but each is **unproven in this app** and carries integration risk. **[V]** for presence, **[I]** for risk.

---

## 4. Bucket (3) — needs custom development

| Needed capability | Why no class suffices | What would be required |
|---|---|---|
| Pairing model (video ↔ audio) | `VideoSource` has no audio fields | new model + parser/provider metadata |
| Compatibility gate | no existing gate; `getStreamScore` only ranks labels | new analyzer using `MetadataRetriever` |
| Timeline map (piecewise) | `MergingMediaSource` only aligns period starts; no piecewise map | new `MediaSource`/`MediaPeriod` or custom `MediaClock` |
| Offset estimation | no DSP, no fingerprinting | new algorithm (PCM via `MediaExtractorCompat`) |
| Drift measurement/correction | `MergingMediaPeriod` does none | new `AudioProcessor` + controller |
| Ad/inserted-segment detection | no markers, no detection | manifest parsing + feature detection |
| Seek/pause/resume mapping | composite loader does not remap | new logic around `Player` events |
| Fused-state fallback | existing error dialogs only | new fallback manager |
| UI entry (audio: Hindi dub) | no fusion UI | small addition to the existing audio-track menu |

**[V]** for the absence of each capability; **[I]** for the remedy.

---

## 5. Bucket (4) — impractical or unreliable

| Option | Why impractical / unreliable |
|---|---|
| On-device transcode/remux | no `MediaMuxer` usage, no FFmpeg extension, no `transform`/`effect` module; DRM |
| Client-side audio fingerprinting at scale | CPU on TV SoCs; no native DSP; privacy |
| Fixed-second ad trimming | layout varies per title/source; corrupts content |
| Hardcoded ad timestamps | same |
| Trusting label text for quality/language | labels are provider strings, not metadata |
| Removing provider ads to "clean" a stream | violates advertising restrictions |
| Decrypting DRM video to merge | DRM circumvention — forbidden |
| Using scraped Hindi hosts | authorisation constraint |

**[V]** for the constraint rows; **[I]** for the technical rows.

---

## 6. Options compared

### Option 1 — Mode A: in-manifest multi-track (bucket 1)
```
Manifest (DASH/HLS) with video + Hindi audio adaptation
        │
        ▼
DefaultMediaSourceFactory.createMediaSource(item)   [already used]
        │
        ▼
DefaultTrackSelector + TrackSelectionOverride("hi") [already used]
```
- **Cost:** low. **Risk:** low. **Needs:** a licensed multi-track manifest.
- **Limitation:** only works when the authorised source exposes the dub in the same manifest.

### Option 2 — Mode B: `MergingMediaSource` (bucket 2)
```
videoSource = Progressive/Hls/Dash (video, no audio)
audioSource = Progressive (audio only)
merged = MergingMediaSource(adjustPeriodTimeOffsets=true,
                            clipDurations=true,
                            videoSource, audioSource)
merged = ClippingMediaSource(merged, startUs, endUs)      // if trimming
merged = ConcatenatingMediaSource(merged, SilenceMediaSource(pad)) // if padding
```
- **Cost:** medium-high. **Risk:** medium-high (offsets, drift, ads, seek).
- **Needs:** pair model, metadata analyzer, timeline map, sync engine, fallback.

### Option 3 — Custom `MediaSource`/`MediaPeriod` (bucket 3)
```
CustomFusionSource extends BaseMediaSource
  → CustomFusionPeriod implements MediaPeriod
      → child video period + child audio period
      → applies TimelineMap in getBufferedPositionUs / seekToUs
```
- **Cost:** high. **Risk:** high (reimplements scheduling, buffering, seek).
- **Benefit:** full control over piecewise mapping and inserted segments.
- **Not recommended as a first step**; `MergingMediaSource` covers the constant-offset case.

### Option 4 — Server-side remux (bucket 4 for the app)
- Feasible but **outside the app**; needs an authorised media service.

---

## 7. Recommendation

1. **Start with Option 1** wherever the authorised source provides a multi-track manifest. It reuses bucket-1 features and needs no new Media3 wiring. **[I]**
2. **If a separate audio file is unavoidable**, use **Option 2** with a strict compatibility gate and a fallback; treat the timeline map and drift engine as the hard part. **[I]**
3. **Defer Option 3** until Option 2's limits are measured. **[I]**
4. **Do not** pursue bucket-4 options. **[V]** for constraints.

---

## 8. Evidence index

| Claim | Evidence |
|---|---|
| Media3 1.9.2 | `[AndroidXMedia3/1.9.2]` string |
| Bundle contents | `phase0/analysis/src05/androidx_media3_*.java` |
| "Bundled but unused" | grep of `phase0/analysis/src/flix_com_vision*.java` (0 matches) |
| App-used features | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java` |
| No FFmpeg/transform | Phase 0 `DEPENDENCY_AND_PERFORMANCE_ASSESSMENT.md` §1.4 |
| No native media DSP | native-lib string scan (Phase 0.5) |
