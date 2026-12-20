# 01 — Smart Fusion Technical Feasibility (Phase 0.5)

**Report:** SMART_FUSION_TECHNICAL_FEASIBILITY.md
**Target:** `flix.com.vision` 4.5.0r (versionCode 97), Media3/ExoPlayer 1.9.2
**Date:** 2026-12-20
**Phase:** 0.5 — validation and security investigation. **No implementation was performed.** The player, playback engine, stream providers and production app were not modified.
**Inputs:** Phase 0 reports in `phase0/reports/` (not modified) and the Phase 0.5 evidence set in `phase0/analysis/src05/`.

> **Verification legend**
> **[V]** verified directly in the APK (decompiled class, string, manifest entry or native-library string).
> **[I]** inferred from verified facts, or general engineering/domain knowledge.
> **[U]** unverifiable in this environment (needs a device, licensed content or provider access).
> **[A]** assumption used for a hypothetical example — not evidence.
> **[R]** redacted secret; not reproduced.

---

## 1. Executive verdict

**Conditionally feasible. The player-side primitives already exist inside the APK; the blockers are content, timing metadata and authorisation — not Media3.**

| Fusion mode | Verdict | One-line reason |
|---|---|---|
| **A. In-manifest multi-track** (one DASH/HLS manifest carries the 4K video + a Hindi audio adaptation/rendition) | **Feasible, low effort** | reduces to audio-track selection, which the app already exposes |
| **B. Separate authorised audio file/stream merged client-side** | **Feasible with significant new engineering; per-title gating required** | `MergingMediaSource` + `ClippingMediaSource` + `SilenceMediaSource` are bundled but unused; timing/ad/edition problems remain |
| **C. Server-side remux** | **Feasible but out of app scope** | needs an authorised media service, not app code |
| **D. On-device transcode/remux** | **Impractical / blocked** | no native muxer/transcoder bundled; DRM decryption would be required for protected video |

The single largest blocker is **not** the player. It is (a) obtaining an **authorised** Hindi dub and (b) guaranteeing that the dub is the **same edition/cut** as the 4K video. Both are content/licensing questions that APK analysis cannot settle. **[U]**

---

## 2. What "fusion" means here

| Mode | Description | Example | Where it would live |
|---|---|---|---|
| **A** | One manifest, multiple audio tracks | DASH `AdaptationSet lang="hi"`; HLS `#EXT-X-MEDIA` audio rendition | existing `DefaultTrackSelector` / `TrackSelectionOverride` path |
| **B** | Two independent URLs merged into one timeline | 4K WEB-DL video + licensed Hindi dub audio | new source-graph construction + sync engine |
| **C** | Provider joins A/V and serves one stream | licensed remux API | server-side, outside the app |
| **D** | Device decodes both and re-encodes | offline fused cache | not possible with bundled components |

Modes A and C are architecturally simplest. B is the hardest. D is out of reach without native code and would collide with DRM. **[I]**

---

## 3. Verified building blocks already inside the APK

All of the following were decompiled from the bundled Media3 1.9.2 DEX in this Phase 0.5 pass (`phase0/analysis/src05/`). **[V]**

| Capability | Class / API | Verified behaviour |
|---|---|---|
| Merge N sources into one timeline | `androidx.media3.exoplayer.source.MergingMediaSource` | constructors `(MediaSource...)`, `(boolean adjustPeriodTimeOffsets, MediaSource...)`, `(boolean, boolean clipDurations, MediaSource...)`, `(boolean, boolean, CompositeSequenceableLoaderFactory, MediaSource...)` |
| Period-start alignment | `MergingMediaSource.computePeriodTimeOffsets()` | aligns child period starts via `getPositionInWindowUs` |
| Duration clipping | `MergingMediaSource.updateClippedDuration()` | merged duration = **minimum** child duration (does not pad) |
| Merge failure modes | `MergingMediaSource$IllegalMergeException` | only `REASON_PERIOD_COUNT_MISMATCH` (reason 0); differing durations are **tolerated** |
| Composite loading | `MergingMediaPeriod` | schedules children through `CompositeSequenceableLoader` + `periodTimeOffsetsUs` |
| Trim / segment | `ClippingMediaSource` (+ `$Builder`) | `setStartPositionUs` / `setEndPositionUs` / `setEnableInitialDiscontinuity` / `setAllowDynamicClippingUpdates` / `setRelativeToDefaultPosition` / `setAllowUnseekableMedia` |
| Clipping enforcement | `ClippingMediaPeriod.enforceClippingRange` | `seekToUs` / `getBufferedPositionUs` are clamped to `startUs`/`endUs` |
| Pad with silence | `SilenceMediaSource` (+ `$Factory.setDurationUs`) | generates 44.1 kHz, 2-channel, 16-bit PCM (`SAMPLE_RATE_HZ = 44100`, `PCM_ENCODING = 2`) |
| Concatenate periods | `ConcatenatingMediaSource` | joins media items/segments |
| Delegating wrapper | `WrappingMediaSource` | hooks `getMediaTimeForChildMediaTime`, `getMediaPeriodIdForChildMediaPeriodId`, `createPeriod` |
| Metadata without playback | `MetadataRetriever` | `retrieveMetadata`, `retrieveDurationUs`, `retrieveTimeline`, `retrieveTrackGroups`; `DEFAULT_MAXIMUM_PARALLEL_RETRIEVALS = 5` |
| Low-level extraction | `MediaExtractorCompat` | `getTrackCount`, `getSampleTime`, `readSampleData`, `seekTo`, `getDrmInitData`, `getPsshInfo` |
| Speed / pitch | `PlaybackParameters` | `speed`, `pitch`, `getMediaTimeUsForPlayoutTimeMs(long)`, `withSpeed`, `withPitch` |
| Independent clock | `StandaloneMediaClock` | `start`/`stop`/`getPositionUs`/`setPlaybackParameters`/`resetPosition` |
| Audio sink control | `DefaultAudioSink` | `OUTPUT_MODE_PCM/OFFLOAD/PASSTHROUGH`, `configure`, `handleBuffer`, `handleDiscontinuity`, `getCurrentPositionUs`, `getFormatSupport`, `getFormatOffloadSupport`, `setOffloadMode`, `setPreferredDevice` |
| Ad insertion (SSAI) | `ads.ServerSideAdInsertionMediaSource` | `AdPlaybackStateUpdater`, `setAdPlaybackStates`, `SharedMediaPeriod`, `canUpdateMediaItem`, load-data correction |
| Ad insertion (CSAI) | `ads.AdsMediaSource` | `AdsLoader`, `AdViewProvider`, `adMediaSourceFactory` |
| Ad state model | `common.AdPlaybackState` | `withAdGroupTimeUs`, `withAdCount`, `withAdDurationsUs`, `withIsServerSideInserted`, `withContentDurationUs`, `withAdResumePositionUs`; `AD_STATE_AVAILABLE/PLAYED/SKIPPED/ERROR/UNAVAILABLE` |
| Factory wiring | `DefaultMediaSourceFactory` | `setServerSideAdInsertionMediaSourceFactory`, `setAdsLoaderProvider`, `setAdViewProvider`, `setLocalAdInsertionComponents`, `setLoadOnlySelectedTracks` |
| Renderer control | `DefaultRenderersFactory` | `setExtensionRendererMode`, `setEnableDecoderFallback`, `setEnableAudioFloatOutput` |

### 3.1 The critical negative finding

**None of the fusion-relevant classes above is referenced by `flix.com.vision.*` code.** A grep of every decompiled app class (`flix_com_vision*.java`, 35 files) for `MergingMediaSource`, `ClippingMediaSource`, `ConcatenatingMediaSource`, `SilenceMediaSource`, `SingleSampleMediaSource`, `ServerSideAdInsertion*`, `MetadataRetriever`, `MediaExtractorCompat`, `AdsMediaSource`, `AdsLoader`, `AdViewProvider` returned **no matches**. **[V]**

They are bundled inside the Media3 library but dormant. This is the central fact for Phase 1 scoping: **the primitives are present; the wiring does not exist.**

---

## 4. Verified gaps that fusion must fill

| Gap | Evidence |
|---|---|
| No field for a paired audio URL / audio language / audio duration / offset | `flix_com_vision_models_VideoSource.java` — fields are `label, streamUrl, source, sizeStr, quality, isHindi, isHindiDirect, isSplitted, is_embed, headers, referer, mimeType, language, ...`; **no** `audioUrl`, `audioLanguage`, `audioDurationUs`, `audioOffsetUs` **[V]** |
| No code path loads two media URLs at once | `BetterVideoPlayer.f(Uri, Map)` builds exactly one `MediaSource` **[V]** |
| No audio fingerprinting / drift measurement / resync | no such class or string in app code **[V]** |
| No native media DSP | native libs are `libhopmn.so` (proxy), `libalt.so` (tunnel), `libpl_droidsonroids_gif.so` (GIF); no FFmpeg/muxer **[V]** |
| No mid-roll ad markers | IntroDB supplies intro/outro/recap only **[V]** |
| Subtitle offset is a single global constant | `CaptionsView` applies `cueTime + this.m` **[V]** |
| Quality is guessed from label text | `LinksActivity.getStreamScore` maps label substrings (4k/2160/1080/720/…) to a score **[V]** |

---

## 5. Blocker analysis

### 5.1 Authorisation — primary blocker **[V] for the provider set, [U] for licensing**

The app's Hindi-direct providers are scraped web hosts (`hindilinks4u.guru`, `hindimoviestv.com`, `watchmovierulz.ws`, `movies123.pk`, `allmovieland`); the source layer flags them `isHindi`/`isHindiDirect`/`isSplitted`. **[V]** These are not authorised distribution channels. Pairing their audio with a licensed 4K video would combine unauthorised audio with (possibly) licensed video, which the standing constraints forbid. **[V]** for the constraint.

**Consequence:** fusion must source the Hindi dub from an **authorised** supply (licensed dub studio/distributor, a streaming service's own Hindi track, or a licensed digital purchase exposing an audio track). Whether such an asset exists per title is **[U]**.

### 5.2 Edition / cut mismatch **[I]**

Dubs are frequently not the same cut as the original-language video: different runtime, scene order, censorship edits, different credits, sometimes a different frame rate (23.976 vs 25 fps) or title card. A naive `t=0` merge drifts immediately. Handling requires an authoritative offset/segment map or content-based alignment. **[I]**

### 5.3 Advertisement and timeline mismatch **[I]**

Ad breaks differ between the original video and the dub (different positions, lengths, counts). If ads are baked into the video, the dub will not have them at the same timestamps; merging either leaves mismatched ads or requires detecting/clipping them, which needs markers the app does not have. If ads are server-side inserted, `ServerSideAdInsertionMediaSource` exists but is unused. **[V]** for primitives; **[I]** for the mismatch.

### 5.4 Duration mismatch **[V] for mechanism**

`MergingMediaSource(clipDurations = true)` clips to the **minimum** child duration and does not pad. **[V]** A shorter dub loses the ending unless padded with `SilenceMediaSource`; a longer dub ends the video early. Frame-rate differences change runtime non-uniformly and cannot be fixed by a constant offset. **[I]**

### 5.5 Lip-sync drift **[V] for absence, [I] for magnitude**

Two independent files have independent presentation clocks. Even with a correct initial offset, drift accumulates (typically a few ms/min; more if sample rates differ). `MergingMediaPeriod` schedules children on a composite loader but performs **no** sample-rate-aware resampling or drift correction. **[V]** A production sync engine needs an initial offset, periodic re-estimation and a correction mechanism (resample/stretch or micro-seek). None exists. **[V]**

### 5.6 Codec / format compatibility **[V] for configuration**

Separate audio may be AAC/AC-3/E-AC-3/MP3 at 44.1/48 kHz, mono/stereo/5.1. The app uses platform `MediaCodec` + `DefaultAudioSink` with `setEnableAudioFloatOutput(false)`; layout mismatches can cause silence or wrong downmix. No transcoding exists, so incompatible audio cannot be repaired on-device. **[V]** for configuration; **[I]** for failure modes.

### 5.7 DRM **[V] for API presence**

If the 4K video is Widevine-protected, the app decrypts inside Media3 and never sees clear samples. Merging decrypted video with a separate audio file would require extracting/decrypting the video — DRM circumvention, which the constraints forbid. The only compliant path is a service/manifest that exposes both the video and the authorised Hindi audio as selectable tracks. **[I]**

### 5.8 Performance and bandwidth **[I]**

Dual-stream merge roughly doubles concurrent bandwidth for the fused period. The app targets Android TV with `largeHeap=true` and a 128 MiB player buffer; no native DSP. On-device drift correction or resampling adds CPU load. No offline/fusion cache exists. **[V]** for config; **[I]** for load. See `ANDROID_TV_PERFORMANCE_ASSESSMENT.md`.

---

## 6. Feasibility matrix

✅ feasible with existing primitives · ⚠️ feasible with significant new engineering · ❌ blocked / out of scope

| # | Scenario | Verdict | Reason |
|---|---|---|---|
| A1 | Same DASH manifest, Hindi audio adaptation, same edition | ✅ | select audio track; app already has the API |
| A2 | Same HLS manifest, Hindi audio rendition | ✅ | `HlsMediaSource` + track selection |
| B1 | Separate authorised audio, same edition, same duration, no ads | ⚠️ | `MergingMediaSource` + offset; needs new model/path |
| B2 | Separate authorised audio, duration differs | ⚠️ | needs clipping/padding + ending policy |
| B3 | Separate authorised audio, ads differ | ⚠️→❌ | needs ad markers; without them cannot align |
| B4 | Separate authorised audio, different cut / frame rate | ❌ | no reliable automatic alignment |
| B5 | Audio from scraped/unauthorised host | ❌ | violates authorisation constraint |
| C | Server-side remux with licensed assets | ⚠️ | feasible but outside app scope |
| D | On-device transcode/remux | ❌ | no native muxer/transcoder; DRM |

---

## 7. Preconditions for a feasible implementation

1. **Authorised Hindi audio** per title, as a manifest track or a licensed file. **[U]** until a content partner is named.
2. **Same edition/cut** as the 4K video, verified per title. **[U]**
3. **A pairing identifier** linking a video source to its audio source — the app has no such model. **[V]**
4. **Timing metadata** (offset, ad markers, segment map) or a content-based alignment method. **[I]**
5. **A compliant DRM path** — an authorised service exposing the Hindi track, never decryption. **[I]**
6. **A fallback** to normal playback when the pair is infeasible. **[I]**

---

## 8. Evidence index

| Claim | Evidence |
|---|---|
| Media3 1.9.2 | `[AndroidXMedia3/1.9.2]` string in the APK |
| Merge/clip/pad primitives | `phase0/analysis/src05/androidx_media3_exoplayer_source_{MergingMediaSource,ClippingMediaSource,ClippingMediaPeriod,MergingMediaPeriod,SilenceMediaSource,ConcatenatingMediaSource,WrappingMediaSource,MediaPeriod}.java` |
| Metadata/extraction primitives | `phase0/analysis/src05/androidx_media3_exoplayer_{MetadataRetriever,MediaExtractorCompat,StandaloneMediaClock}.java` |
| Ad primitives | `phase0/analysis/src05/androidx_media3_exoplayer_source_ads_{ServerSideAdInsertionMediaSource,AdsMediaSource}.java`, `androidx_media3_common_AdPlaybackState.java` |
| Factory/renderer wiring | `phase0/analysis/src05/androidx_media3_exoplayer_source_DefaultMediaSourceFactory.java`, `androidx_media3_exoplayer_DefaultRenderersFactory.java` |
| Fusion classes unused by app | grep of `phase0/analysis/src/flix_com_vision*.java` (0 matches) |
| `VideoSource` has no pairing fields | `phase0/analysis/src/flix_com_vision_models_VideoSource.java` |
| Single-source player | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java` (`f(Uri, Map)`) |
| No native media DSP | native-lib string scan (this Phase 0.5 pass) |
| Provider/authorisation context | Phase 0 `STREAM_PROVIDER_AND_SOURCE_ANALYSIS.md`, `SMART_AUDIO_VIDEO_FUSION_FEASIBILITY.md` |

---

## 9. Phase 0.5 conclusion

- The **player-side feasibility is confirmed**: every primitive needed for Mode B (merge, clip, pad, metadata, ad state) is already in the APK and verified. **[V]**
- The **wiring is absent**: no app code references any of them, and the data model cannot express a pair. **[V]**
- The **real risk is content and timing**, not Media3: authorised audio, edition matching, ad markers and drift correction. **[I]**
- Mode A is the only low-risk path and should be preferred; Mode B is a gated, per-title feature. **[I]**

This report is investigation only. No code, player behaviour or APK was changed.
