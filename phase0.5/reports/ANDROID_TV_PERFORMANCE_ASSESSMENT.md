# 07 — Android TV Performance Assessment (Phase 0.5)

**Report:** ANDROID_TV_PERFORMANCE_ASSESSMENT.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Method:** static analysis only. **No device, emulator or benchmark was available**, so every performance number below is either a verified configuration value or a labelled estimate. **[U]** for all runtime measurements.

> **Verification legend:** **[V]** verified configuration in the APK · **[I]** estimate/inference · **[U]** unverifiable here · **[A]** assumption.

---

## 1. Baseline configuration (verified) **[V]**

| Setting | Value | Source |
|---|---|---|
| `largeHeap` | `true` | manifest |
| minSdk / targetSdk / compileSdk | 23 / 34 / 36 | manifest |
| Player buffer | min 40 s, max 90 s, playback 2 s, rebuffer 10 s | `DefaultLoadControl` |
| Target buffer bytes | 128 MiB (`134217728`) | `DefaultLoadControl` |
| Allocator | 512 KiB individual allocation, trim-on-removal | `DefaultAllocator` |
| Prioritise time over size | `true` | `setPrioritizeTimeOverSizeThresholds(1)` |
| Extension renderer mode | ON (1) | `DefaultRenderersFactory` |
| Decoder fallback | enabled (1) | `DefaultRenderersFactory` |
| Audio float output | disabled (0) | `DefaultRenderersFactory` |
| Tunneling | disabled | `DefaultTrackSelector` |
| Preferred video MIME | `video/hevc` | `DefaultTrackSelector` |
| Preferred audio language | `en` | `DefaultTrackSelector` |
| OkHttp | 15 s connect, 30 s read, pool 5 × 5 min | `BetterVideoPlayer.e(Map)` |
| Cache | `SimpleCache` `<externalFilesDir>/downloads`, `NoOpCacheEvictor` | `services.b` |
| Downloads | max 1 parallel, 6 threads | `DownloadManager` |
| Native libs | proxy + tunnel + GIF (no media DSP) | lib scan |
| ABIs | arm64-v8a, armeabi-v7a, x86, x86_64 | lib scan |

---

## 2. Memory

### 2.1 Verified contributors **[V]**
- `largeHeap=true` raises the app heap ceiling.
- 128 MiB player target buffer (plus per-allocation overhead).
- `NoOpCacheEvictor` → the download cache grows without bound.
- OkHttp 100 MB cache (`App`).
- Five HTTP stacks and large bundled libraries (Jackson 841 classes, RxJava 1,467, Firebase 1,771, Media3 exoplayer 1,340, app 641) increase the process footprint. **[V]**

### 2.2 Fusion impact **[I]**
| Factor | Effect |
|---|---|
| Two concurrent media sources | two extractors/renderers, two sample queues |
| Second network stream | second set of buffers (bounded by the same 128 MiB target) |
| Metadata extraction | `MetadataRetriever` runs up to 5 parallel retrievals (default) — must be off-thread |
| Drift correction | resampling adds a per-buffer CPU cost |
| Piecewise map | negligible memory (a small list) |

**Risk [I]:** on low-end TV SoCs (Cortex-A53-class, 2–4 GB RAM), a dual-stream fused playback plus a 128 MiB buffer is the main memory risk. **Mitigation [I]:** lower the buffer target for fused mode and release the metadata retriever promptly.

---

## 3. CPU

| Component | Cost | Class |
|---|---|---|
| Hardware video decode (HEVC) | offloaded to SoC | **[I]** |
| Software decode fallback | high CPU on TV | **[I]** |
| Audio decode (AAC/AC-3) | low; passthrough preferred | **[I]** |
| Resampling / drift correction | moderate, continuous | **[I]** |
| Fingerprint/cross-correlation | high; not recommended on-device | **[I]** |
| Proxy/tunnel native code | continuous CPU + battery | **[V]** code, **[I]** load |
| Main-thread metadata work | jank risk | **[I]** |

**Note [V]:** `DefaultRenderersFactory` uses extension-renderer mode ON, but **no extension renderers are bundled**, so it falls back to `MediaCodec`. **[V]**

---

## 4. Hardware decode

- `MediaCodec` is the decoder path; `video/hevc` is preferred. **[V]**
- Decoder fallback is enabled, so an unsupported codec falls back to another renderer (and eventually software). **[V]**
- **No hardware decode capability probe exists in app code** — the app does not query `MediaCodecList` for the fused audio codec. **[V]** for absence.
- **Risk [I]:** a dub in AC-3/DTS on a TV without those decoders will fail or be silent. A compatibility probe (`MediaCodecList`) is therefore a prerequisite, not optional.

---

## 5. Buffering and network

| Aspect | Verified value | Fusion impact **[I]** |
|---|---|---|
| OkHttp connect/read timeout | 15 s / 30 s | two streams → two timeout windows |
| Connection pool | 5 × 5 min | shared if the same client is reused |
| Buffer durations | 40 / 90 / 2 / 10 s | two renderers compete for the same buffer budget |
| Cache | `SimpleCache` + `CacheDataSource` | reusable for both streams if shared |
| Downloads | 1 parallel, 6 threads | not on the playback path |

**Risk [I]:** dual-stream fetch roughly doubles concurrent bandwidth for the fused period. On a congested link, the second stream can stall and drag the fused timeline. **Mitigation [I]:** share one `DataSource`/`OkHttp` client and one cache; do not add a second HTTP stack (the app already bundles five).

---

## 6. Latency

| Latency source | Estimate **[I]** |
|---|---|
| Start-up (existing single stream) | seconds, buffer-dependent |
| Fused start-up | two `MediaSource`s prepare concurrently; expect ≈ same order, not double |
| Metadata extraction before play | adds latency if done inline; must be async/cached |
| Seek | `MergingMediaSource` composite seek; two children seek together |
| Stall recovery | 2 s playback buffer / 10 s rebuffer |

**[A]** No measurement was possible. The first-frame and start-up cost of a fused source must be measured on-device in Phase 1.

---

## 7. Long-session behaviour

| Concern | Assessment **[I]** |
|---|---|
| Drift over 2 h | the dominant long-session risk; needs continuous correction |
| Cache growth | `NoOpCacheEvictor` → unbounded over long sessions |
| Memory leak via `MetadataRetriever` | must be closed; default 5 parallel retrievals |
| Thermal throttling | dual decode + resampling can throttle TV SoCs |
| Proxy/tunnel longevity | foreground service + periodic worker keep running |

---

## 8. Recovery

| Event | Required behaviour |Exists today? |
|---|---|---|
| Audio decode error | fall back to original audio | **[V]** error dialog exists; fusion fallback does not |
| Drift beyond threshold | resync or fall back | ❌ |
| One stream stalls | policy: pause both or continue | ❌ |
| Source error / link expired | existing error path | **[V]** |
| Seek | re-apply timeline map | ❌ |
| App backgrounded/foregrounded | keep fusion state | ❌ |

**[V]** for the existing error handling; **[I]** for the fusion-specific gaps.

---

## 9. Test approach for Phase 1 (not performed)

1. **Baseline:** on a reference Android TV device, measure start-up, first-frame, stall count, memory and CPU for the existing player.
2. **Mode A:** same metrics with a multi-track manifest; expect no significant delta.
3. **Mode B:** measure fused start-up (two sources), steady-state memory and CPU, and buffer-stall behaviour.
4. **Drift correction:** measure CPU while resampling.
5. **Long session:** ≥ 2 h run; log drift, memory, cache size, thermal state.
6. Tools: `adb shell dumpsys gfxinfo`, Android Profiler, `dumpsys meminfo`; avoid synthetic microbenchmarks.

**[U]** — none of these were performed in Phase 0.5.

---

## 10. Summary

- The player is configured **aggressively** for TV: 128 MiB buffer, 90 s max, HEVC-first, `largeHeap`, 40 s min buffer. **[V]**
- Fusion adds a **second media source, a second network stream and continuous drift correction**; the main risks are memory, bandwidth and CPU on low-end TV SoCs. **[I]**
- **No runtime performance data exists**; all numbers above are configuration values or estimates and must be validated on-device. **[U]**
- The bundled proxy/tunnel component consumes CPU/battery independently of playback; removing it would improve overall performance and security. **[V]** code, **[I]** magnitude.
