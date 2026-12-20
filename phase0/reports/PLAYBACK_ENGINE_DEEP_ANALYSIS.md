# Playback Engine Deep Analysis — FlixVision v4.5.0r

**Report:** PLAYBACK_ENGINE_DEEP_ANALYSIS.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Method:** Static analysis of decompiled player classes (`phase0/analysis/src/`) plus DEX/string evidence. No media was played.

> **Verification legend:** **[V]** verified in bytecode; **[I]** inferred; **[U]** unverifiable; **[R]** redacted.

---

## 1. Playback stack inventory

| Stack | Class | Engine | Status |
|---|---|---|---|
| Primary | `flix.com.vision.bvp.BetterVideoPlayer` | Media3 ExoPlayer 1.9.2 | active |
| Primary host | `activities.player.SimpleVideoPlayer` | wraps `BetterVideoPlayer` | active |
| WebView | `activities.player.WebPlayerActivity`, `WebPlayerActivitySuper` | `android.webkit.WebView` | active |
| WebView (YouTube) | `activities.player.YouTubeWebviewActivity` | WebView + `assets/goyt2.html` | active |
| Adult | `activities.player.AdultVideoPlayerActivity` | `BetterVideoPlayer` | active |
| Live TV | `activities.player.PlayerActivityLiveTV`, `tv.PlayerActivityLiveExtended/External` | `BetterVideoPlayer` / external intent | active |
| Legacy | `bvp.BetterVideoPlayer2` | `android.media.MediaPlayer` | bundled, legacy |
| External | `helpers.q.PlayVLC` / `PlayMXPlayer` | third-party apps | active |

There is **one** primary engine: Media3/ExoPlayer. All "real" video playback goes through `BetterVideoPlayer`. **[V]**

## 2. `BetterVideoPlayer` internals

`BetterVideoPlayer` is a `RelativeLayout` that owns an `androidx.media3.exoplayer.ExoPlayer` field `z`, a `SurfaceView B`, controls, a `SeekBar`, and a `bvp.subtitle.CaptionsView e`. **[V]**

### 2.1 ExoPlayer construction [V]

```
DefaultRenderersFactory(context)
    .setExtensionRendererMode(1)        // EXTENSION_RENDERER_MODE_ON
    .setEnableDecoderFallback(1)        // on
    .setEnableAudioFloatOutput(0)       // off
DefaultTrackSelector(context)
    .setParameters(buildUponParameters()
        .setPreferredVideoMimeType("video/hevc")
        .setPreferredAudioLanguage("en")
        .setTunnelingEnabled(false))
ExoPlayer.Builder(context)
    .setLoadControl(DefaultLoadControl.Builder()
        .setAllocator(new DefaultAllocator(true, 524288))
        .setBufferDurationsMs(40000, 90000, 2000, 10000)
        .setTargetBufferBytes(134217728)      // 128 MiB
        .setPrioritizeTimeOverSizeThresholds(true)
        .build())
    .setRenderersFactory(rf).setTrackSelector(ts).build()
player.setAudioAttributes(AudioAttributes.Builder().setUsage(USAGE_MEDIA).setContentType(CONTENT_TYPE_MOVIE).build(), true)
```

Consequences:
- Preferred video codec is **HEVC**; audio language preference is **English**. This is directly relevant to a fusion feature: the selector currently biases toward English audio and HEVC video. **[V]**
- Buffer: 40 s min / 90 s max, 2 s for playback start, 10 s for rebuffer, **128 MiB** target. **[V]**
- No `MediaCodecAdapter` factory, no `DefaultMediaCodecAdapterFactory` customisation, no audio-effects chain, no `VideoFrameProcessor`, no `AnalyticsCollector` beyond defaults. **[V]**

### 2.2 Data source factory (`e(Map)`) [V]

- Builds an `OkHttpClient` with 15 s connect / 30 s read timeouts and a `ConnectionPool(5, 5 min)`.
- Wraps it in `OkHttpDataSource.Factory`, sets the `User-Agent` from the `User-Agent` header map entry or `Util.getUserAgent(context, "FlixVision")`.
- Applies all caller-supplied headers as default request properties.
- Wraps that in `DefaultDataSource.Factory`.
- Wraps in `CacheDataSource.Factory` over `services.b.getCache(context)` (a `SimpleCache` in `<externalFilesDir>/downloads` with a `NoOpCacheEvictor`).
- If headers contain `X-Offline-Mode`: upstream factory disabled, flags set to read-from-cache only.
- **Security note:** on `Build.VERSION.SDK_INT < 28` the factory installs `M4.g`, an `X509TrustManager` whose `checkServerTrusted`/`checkClientTrusted` are **empty** and `M4.d`, a `HostnameVerifier` that returns `true` unconditionally. This is a trust-all TLS configuration on Android 9 and below. **[V]** — see `APK_COMPLETE_ANALYSIS.md` §8.

### 2.3 Source type selection (`f(Uri, Map)`) [V]

| Condition | Source factory |
|---|---|
| MIME contains `mpegURL`, or URL contains `.m3u8`, `data:application`, `/m3u8/`, `/hls/`, `playlist`, ends with `m3u8`, contains `proxy?data=`, `/api/s/`, `carwashonline.site`, `nectronincllc.store`, `buswashsolarpanel.click` | `HlsMediaSource` with `DefaultHlsExtractorFactory(1,1)` and `setAllowChunklessPreparation(true)` |
| URL contains `.mpd`, or content type resolves to DASH | `DashMediaSource` |
| otherwise | `ProgressiveMediaSource` |
| `X-Offline-Mode` header present | `DownloadHelper.createMediaSource(DownloadRequest…)` (offline cache) |

`setMimeType(String)` sets `this.O` and the `MediaItem` MIME type. **[V]**

### 2.4 Audio-track API [V]

```
getAvailableAudioTracks(): ArrayList<M4.n>
  walks z.getCurrentTracks().getGroups();
  for groups with getType()==1 (audio):
    for each track: language (upper-cased, "Unknown" if null),
    sampleMimeType with "audio/" stripped ("raw" if null),
    label = "<LANG> (<mime>)",
    new M4.n(groupIndex, trackIndex, label, isTrackSelected)
setAudioTrack(M4.n):
  trackSelector.setTrackSelectionParameters(
      buildUpon().setOverrideForType(new TrackSelectionOverride(
          getCurrentTracks().getGroups().get(n.a).getMediaTrackGroup(), n.b)))
```

`M4.n` = `{int a; int b; String c; boolean d}` (group index, track index, label, selected). **[V]**

**Scope:** this enumerates audio tracks **inside the currently loaded media only**. There is no API for a second file's audio track. **[V]**

### 2.5 Other player APIs [V]

| Method | Behaviour |
|---|---|
| `setSource(Uri)` / `setSource(Uri, Map)` | sets `this.N`/`this.P`, clears items, adds `MediaItem`, prepares/starts |
| `prepare()` / `start()` / `stop()` / `reset()` | lifecycle |
| `setCaptions(Uri, CMime, String)` / `setCaptionsPath(path, CMime, String)` | delegates to `CaptionsView.setCaptionsSource` |
| `removeCaptions()` | clears subtitle source |
| `setOffSet(long)` / `getOffset()` | delegates to `CaptionsView.m` (millisecond cue offset) |
| `setSubColor(int)` / `setSubSize(int)` | caption styling |
| `setPlaybackSpeed(float)` | `player.setPlaybackParameters` |
| `toggleAspectRatio()` | cycles aspect ratio |
| `getExoPlayer()` / `getVideoView()` | raw player access |
| `getDuration()` / `getCurrentPosition()` | standard |
| `enableSwipeGestures(Window)` | gesture controls |

### 2.6 `CaptionsView` [V]

- Parses **SRT** (`CMime.a`) and **VTT** (`CMime.b`) from an `InputStream` into a `TreeMap` of cues.
- Cue time is computed as `p6 + this.m` where `m` is the user offset in milliseconds (`setOffSet`/`getOffset`).
- `setCaptionsSource(Uri, CMime, String)` downloads via an `N4.f` async task and then parses; `setCaptionsSource(String path, CMime, String)` reads a local file.
- The offset is a **global constant shift**, not a piecewise/segmented timeline map.

## 3. `SimpleVideoPlayer` flow

### 3.1 `E(VideoSource, boolean)` — `playSource` [V]

1. Stops/resets the current `BetterVideoPlayer`.
2. Builds a header map: `User-Agent` defaults to a Chrome/124 macOS string unless `VideoSource.headers` provides one; `Referer` from `VideoSource.referer`; all `VideoSource.headers` merged; `X-Offline-Mode: true` when `this.e` (offline flag) is set.
3. `setMimeType(VideoSource.mimeType)` (or clears it).
4. `setSource(Uri.parse(VideoSource.streamUrl), headers)`, `removeCaptions()` if requested, `prepare()`, `start()`.
5. Remembers resume position (`x0`) if > 5000 ms.

### 3.2 `playLink(String, boolean)` [V]

Same shape as `E`, but resolves the label by scanning `App.C`/`this.s` source lists for a matching `streamUrl`, uses an intent `referer` extra and `App.F` headers, optionally attaches a pre-downloaded subtitle file, then prepares/starts.

### 3.3 Intro / outro skip [V]

- `IntroDbApi.getSegments(...)` returns `IntroDbResponse` with `imdb_id`, `intro`, `outro`, `recap`, each an `IntroDbResponse$Segment` with `start_ms`/`end_ms`.
- `SimpleVideoPlayer` holds `c1`/`d1` segments. `onProgressUpdateChanged(pos, …)` shows the skip-intro overlay when `pos >= segment.start_ms && pos < segment.end_ms`, gated by preference `skip_intro_enabled` (default **true**).
- `C4.H` is a polling `Runnable` posted every **3 s** that: uses IntroDB intro/outro when available, otherwise a `pref_auto_play_minutes` threshold (default 3), and triggers auto-play / suggested-content / next-episode prompts.
- Skipping is implemented by seeking the single player to `end_ms`; there is no separate timeline.

### 3.4 Subtitles in the player [V]

- `OpenSubtitles` scrapes `https://www.opensubtitles.org/en/search/sublanguageid-<lang>/imdbid-…` with `sub_lang_code_1` (default `eng`).
- `StremioSubtitleFetcher.fetchSubtitles(...)` provides an alternative source.
- Downloaded file is passed via `setCaptionsPath(path, CMime.a, pref_subtitle_encoding_label default "utf-8")`.
- Caption size from `pref_subtitle_size` (default 3), colour from `subtitle_color`.

### 3.5 Audio-track UI [V]

- The audio-track button is shown when `getAvailableAudioTracks().size() > 1` (checked in the options menu builder).
- Selection calls `setAudioTrack(M4.n)`.

### 3.6 Error handling [V]

| Error | UI response |
|---|---|
| `UnrecognizedInputFormatException` | "unsupported format" dialog |
| `MediaCodecAudioRenderer error` / `MediaCodecVideoRenderer error` | codec message suggesting an external player (VLC/MX Player) |
| `Source error` | "link expired" style message |

### 3.7 Ads [V]

`SimpleVideoPlayer.requestAndDisplayAd()` is an **empty method** (immediate `return`). The surrounding call site remains. Ads are also disabled by preferences (`pref_show_ads=0`, `show_unity_ads=0`). See `APK_COMPLETE_ANALYSIS.md` §8.2.

## 4. WebView and live players

- `WebPlayerActivity` inflates a `WebView`, sets a `WebViewClient` (`C4.U`) and `loadUrl(url)` or `loadUrl(url, {"Referer": …})`. Used for embed-style sources. **[V]**
- `YouTubeWebviewActivity` loads `assets/goyt2.html` via `loadDataWithBaseURL("https://localhost", …)` and injects the YouTube video id. **[V]**
- `AdultVideoPlayerActivity` is a `BetterVideoPlayer` host reading `url`/`videoUrl`/`title`/`image_url` extras. **[V]**
- `PlayerActivityLiveTV` / `tv.PlayerActivityLiveExtended` handle live streams through `BetterVideoPlayer`; `tv.PlayerActivityLiveExternal` delegates to external players. **[V]**

## 5. Legacy stack

`bvp.BetterVideoPlayer2` uses `android.media.MediaPlayer` with a `CaptionsView2`. It is bundled but the primary activities use `BetterVideoPlayer`. **[V]** (presence) / **[I]** (deprecated).

## 6. Downloads and offline

- `services.FVDownloadService extends androidx.media3.exoplayer.offline.DownloadService` with id `1`, foreground delay `1000`, channel `download_channel`. **[V]**
- `services.b` owns the singletons: `SimpleCache` at `<externalFilesDir>/downloads` (`NoOpCacheEvictor`), a `DownloadManager` with `setMaxParallelDownloads(1)` and a 6-thread executor, and a `DatabaseProvider` (`u0.b`) backing the standard Media3 `downloads_table`. **[V]**
- Download data source is a `ResolvingDataSource` over `DefaultHttpDataSource` with a Chrome/124 UA and cross-protocol redirects allowed. **[V]**
- Download quality options map to `MAX`, `1080`, `720`, `480`. **[V]** (from `LinksActivity` evidence)

## 7. External player paths

`helpers.q` provides: **[V]**
- `PlayVLC(activity, title, url, ua, referer, positionMs)` → `ACTION_VIEW`, `video/*`, explicit component `org.videolan.vlc/.gui.video.VideoPlayerActivity`, extras for `title`, `position`/`from_start`, `headers` (`User-Agent`), `referrer` (`Referrer`).
- `PlayMXPlayer(...)` → `ACTION_VIEW`, `video/*`, `setPackage(getMXPlayerPackage(ctx))` where the package is `com.mxtech.videoplayer.pro` if installed else `com.mxtech.videoplayer.ad`.
- A third fallback sets package `video.player.videoplayer`.
- `VideoSource.requireVLC` / `requireMXPlayer` flags route sources to these paths; `streamable` is `streamable && !requireVLC && !requireMXPlayer`.

## 8. DRM

Media3 DRM is present (`MediaDrm`, Widevine `WIDEVINE_UUID`, `CLEARKEY_UUID`, `OfflineLicenseHelper`) and is used through `DownloadHelper`/`MediaItem.DrmConfiguration`. The app does **not** implement any license-acquisition bypass; DRM is delegated to the platform `MediaDrm`. **[V]** for API presence; **[U]** for actual DRM stream behaviour (no DRM content was accessed).

## 9. Capability summary relevant to the fusion engine

| Capability | Present | Notes |
|---|---|---|
| Single Media3 player per activity | [V] | no dual-source playback |
| Multi-audio-track selection (in-file) | [V] | `getAvailableAudioTracks` / `setAudioTrack` |
| Cross-file audio track | — | **not present** |
| Subtitle cue offset (global ms) | [V] | `CaptionsView.m` |
| Piecewise timeline remap | — | **not present** |
| Segment seek (intro/outro) | [V] | IntroDB segments |
| Ad insertion / SSAI primitives | [V] (library) | `AdsMediaSource`, `ServerSideAdInsertionMediaSource` bundled, unused by app code |
| Media merging / clipping / concatenation | [V] (library) | `MergingMediaSource`, `ClippingMediaSource`, `ConcatenatingMediaSource(2)` bundled, **unused** |
| Metadata/track extraction | [V] (library) | `MetadataRetriever`, `MediaExtractorCompat` bundled, **unused** |
| Custom video/audio processing | — | **not present** (no transform/effect/ffmpeg) |
| External player hand-off | [V] | VLC / MX Player / generic |
| Offline download | [V] | Media3 DownloadManager + SimpleCache |

**Key takeaway:** the engine already exposes the primitives a fusion feature needs — a `MediaSource` abstraction, `MergingMediaSource` (combine one video source with a separate audio source), `ClippingMediaSource` (trim ads/segments), `SilenceMediaSource` (pad short audio), `TrackSelectionOverride` (force a language), and a global subtitle offset. None are wired to a second-file audio path today. **[V]** for primitives; **[I]** for the wiring assessment.
