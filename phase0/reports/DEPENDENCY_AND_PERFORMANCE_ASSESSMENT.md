# Dependency and Performance Assessment — FlixVision v4.5.0r

**Report:** DEPENDENCY_AND_PERFORMANCE_ASSESSMENT.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Method:** Static analysis. No runtime benchmarking was possible (no device/emulator and no Java/Android toolchain in the analysis environment); all performance statements are therefore **estimates** and are labelled.

> **Verification legend:** **[V]** verified in the APK; **[I]** inferred/estimate; **[U]** unverifiable.

---

## 1. Dependency inventory

### 1.1 Build metadata [V]

| Property | Value |
|---|---|
| R8 | full mode, `has-checksums: false`, R8 9.0.32 |
| compileSdk / targetSdk / minSdk | 36 / 34 / 23 |
| DEX | 3 files: 8,577,188 + 9,393,444 + 1,264,564 B |
| Classes | 21,066 total; 641 app-owned |
| Native ABIs | arm64-v8a, armeabi-v7a, x86, x86_64 |
| Signature | v1 + v2, cert SHA-1 `3b00b8e9…b774b734` |

### 1.2 Largest bundled libraries (class counts) [V]

| Library | Classes |
|---|---|
| `com.google.android` (play services/cast/ads) | 4,870 |
| `com.google.firebase` | 1,771 |
| `io.reactivex` | 1,467 |
| `androidx.media3.exoplayer` | 1,340 |
| `com.fasterxml.jackson` | 841 |
| `cz.msebera.android` (httpclient) | 805 |
| `flix.com.vision` (app) | 641 |
| `androidx.media3.common` | 387 |
| `org.apache.commons` | 272 |
| `com.google.gson` | 207 |
| `org.threeten.bp` | 202 |
| `androidx.leanback.widget` | 169 |
| `com.uwetrottmann.trakt5` | 139 |
| `androidx.media3.datasource` | 125 |
| `androidx.datastore.preferences` | 124 |
| `com.bumptech.glide` | 122 |
| `com.android.volley` | 70 |
| `com.loopj.android` | 66 |
| `org.greenrobot.eventbus` | 45 |
| `com.airbnb.lottie` | 31 |

### 1.3 Networking stack — notable duplication [V]

The app bundles **five** HTTP stacks and uses several at once:
- OkHttp (Media3 `OkHttpDataSource`, `App` OkHttp client with 100 MB cache)
- Retrofit (TMDB/Trakt/Simkl/MDBList/IntroDB/debrid APIs)
- Volley (`RequestQueue` for provider scraping and playlist fetches)
- loopj Android AsyncHttpClient
- `cz.msebera.android` httpclient + Apache commons

**Implication [I]:** a fusion feature should reuse OkHttp/Media3 rather than add another stack. Adding a new networking dependency is unnecessary.

### 1.4 Media3 module usage [V]

| Module | Used by app code | Notes |
|---|---|---|
| `exoplayer` core | yes | `SimpleExoPlayer`/`ExoPlayer`, `DefaultTrackSelector`, `DefaultLoadControl`, `DefaultRenderersFactory` |
| `source` | yes | `ProgressiveMediaSource`, `HlsMediaSource`, `DashMediaSource` |
| `datasource` (+ cache, okhttp) | yes | `SimpleCache`, `CacheDataSource`, `OkHttpDataSource`, `DefaultDataSource`, `ResolvingDataSource` |
| `drm` + `offline` | yes | `MediaDrm`, Widevine/ClearKey, `DownloadHelper`, `DownloadManager` |
| `trackselection` | yes | `TrackSelectionOverride`, `TrackSelectionParameters` |
| `mediacodec` | yes (platform) | via `DefaultRenderersFactory` |
| `metadata`, `MediaExtractorCompat` | **no** | bundled, unreferenced by app code |
| `source.MergingMediaSource` | **no** | bundled, unreferenced |
| `source.ClippingMediaSource` | **no** | bundled, unreferenced |
| `source.SilenceMediaSource` | **no** | bundled, unreferenced |
| `source.ads.*` | **no** | bundled, unreferenced |
| `decoder.ffmpeg` | **no** | not bundled |
| `transform` / `effect` | **no** | not bundled |

**Key finding:** every Media3 primitive needed for a Mode-B fusion (merge/clip/pad) is **already inside the APK**. A fusion feature therefore needs **no new Media3 dependency** — only new app code. **[V]**

### 1.5 Bundled-but-unused libraries [V]

- **Koin** (DI) — classes present, no app references.
- **AndroidX Room** — classes present, no app database/DAO/entity.
- **AndroidX DataStore** — classes present, no app references.
- **Jackson** (841 classes) — present; app primarily uses Gson.
- **`com.zhanghai.android`** (44) — present.

**Implication [I]:** adding a fusion module is an opportunity to introduce a small amount of structure (e.g. a repository/DI boundary) without adding dependencies, but the existing codebase has no DI pattern to follow.

## 2. Performance-relevant configuration [V]

| Setting | Value | Effect |
|---|---|---|
| `largeHeap` | true | larger heap allowance |
| Player buffer | 40 s min / 90 s max, 2 s start, 10 s rebuffer, 128 MiB target | high memory use on TV |
| `DefaultAllocator` | 128 KiB chunks, `true` | standard |
| Extension renderer mode | ON | tries extension renderers first (none bundled) |
| Decoder fallback | enabled | graceful degradation |
| Audio float output | disabled | integer audio path |
| Tunneling | disabled | no filtered-tunnel rendering |
| Preferred video MIME | `video/hevc` | HEVC first; fallback to others |
| Preferred audio language | `en` | English bias |
| Cache | `SimpleCache` `<externalFilesDir>/downloads`, `NoOpCacheEvictor` | unbounded growth |
| OkHttp cache | 100 MB | large |
| Downloads | max 1 parallel, 6 threads | conservative |
| Native libs | proxy/tunnel + GIF only | no media DSP |

## 3. Performance risks for fusion [I]

| Risk | Why | Mitigation |
|---|---|---|
| Double network stream | Mode B fetches video + audio concurrently | reuse one `DataSource`/`Cache`; share `OkHttp` |
| Extra buffering memory | two renderers + 128 MiB target | reduce target for fused mode; monitor |
| Drift-correction CPU | resampling/fingerprint on-device | prefer metadata offsets; do heavy work server-side or offline |
| No native DSP | all processing in Java/Kotlin | keep algorithms lightweight; avoid fingerprinting if possible |
| TV SoC limits | ARM Cortex-A53-class devices common | test on low-end TV; provide fallback |
| Unbounded cache growth | `NoOpCacheEvictor` | set an evictor (outside fusion scope) |
| Main-thread work | metadata extraction must be off-thread | use `MetadataRetriever` on a worker thread |

**No benchmark numbers are reported** because none could be measured in this environment. Any performance claim in a Phase 1 plan must come from on-device measurement. **[U]**

## 4. Dependency/performance testing approach (for Phase 1) [P]

1. Baseline: measure start-up time, first-frame time, buffer stalls, and memory on a reference Android TV device for the existing player.
2. Fusion Mode A: measure the same with a multi-track manifest; expect no significant delta.
3. Fusion Mode B: measure merged-source start-up (two `MediaSource`s prepare concurrently) and steady-state memory; compare to baseline.
4. Drift-correction cost: measure CPU while resampling.
5. Use `adb shell dumpsys gfxinfo`/Profiler; do not rely on synthetic microbenchmarks.

## 5. Observations that affect performance/robustness [V]

- The player installs a **trust-all TLS** manager on API < 28 (`M4.g`/`M4.d`). **[V]** This is a security issue, not a performance one, but it also means old devices take a different network path.
- Cleartext traffic is permitted. **[V]**
- The proxy/tunnel SDK runs native proxy/tunnel code. **[V]** It is unrelated to playback, but it consumes CPU/battery and network; removing it (outside fusion scope) would improve overall performance and security.
- `requestAndDisplayAd()` is a no-op. **[V]**

## 6. Size/dex impact estimate [I]

A fusion module is app code only (no new Media3 classes). Estimated impact: a few hundred KB of DEX, no new native libraries, no new ABIs. The 128 MiB buffer and dual-stream behaviour are runtime costs, not build-size costs.

## 7. Summary

- The app already contains **all** Media3 primitives needed for merge/clip/pad fusion; **no new third-party dependency is required**. **[V]**
- It carries a large, partly redundant dependency set (5 HTTP stacks, Koin/Room/DataStore/Jackson unused). **[V]**
- Player configuration is aggressive (128 MiB buffer, 90 s max, HEVC-first, English-first). **[V]**
- No runtime performance data exists; all performance statements are estimates and must be validated on-device in Phase 1. **[U]**
- The main performance risks are dual-stream bandwidth/memory and any on-device DSP for drift correction. **[I]**
