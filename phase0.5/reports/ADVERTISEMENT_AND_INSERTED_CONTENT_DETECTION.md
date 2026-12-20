# 03 — Advertisement and Inserted-Content Detection (Phase 0.5)

**Report:** ADVERTISEMENT_AND_INSERTED_CONTENT_DETECTION.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Scope:** research/analysis only. No ads were fetched, no streams played, no provider accessed.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred/domain knowledge · **[U]** unverifiable here · **[A]** assumption for a hypothetical example · **[R]** redacted.

---

## 1. Why this matters for fusion

A fused timeline is only correct if the **video's** inserted material and the **audio's** inserted material are aligned. Ads and promos are the most common reason a dub and an original-language video diverge:

- Ad breaks are inserted at **different positions** in different broadcasts/rips.
- Promos (channel idents, "coming up next", streaming-service bumpers) are baked into one source and absent from the other.
- A dub sourced from a TV broadcast carries the **TV channel's** ad load; the 4K WEB-DL carries none.

Therefore "detect ads" is not a nice-to-have; it is a **prerequisite for timeline mapping**. The app today has **no mid-roll ad detection**. **[V]**

---

## 2. The app's actual advertising state (verified)

| Fact | Evidence |
|---|---|
| `SimpleVideoPlayer.requestAndDisplayAd()` is an **empty no-op** | `flix_com_vision_activities_player_SimpleVideoPlayer.java` — method body is `return;` **[V]** |
| App forces `pref_show_ads = false` and `show_unity_ads = false` at startup | `flix_com_vision_App.java` lines ~721–722 **[V]** |
| No Unity/IronSource/AdColony/AppLovin SDK is bundled | DEX scan found only `com.google.android.gms.ads.identifier.AdvertisingIdClient` (6 classes) **[V]** |
| Remote config `cg.json` (v4.5.1r) still advertises `ads: true`, `unity_ads: true`, `ads_delay: 30` | `phase0/external/cg.json` **[V]** |
| No `AdsLoader`/`AdViewProvider` implementation in app code | grep of app classes: 0 matches **[V]** |
| Media3 ad primitives are bundled but unused | `ads.AdsMediaSource`, `ads.ServerSideAdInsertionMediaSource`, `common.AdPlaybackState` **[V]** |

**Interpretation:** the app does not show ads itself, and its remote config's ad flags are **not** implemented in this build. The advertising relevance for fusion is therefore about **ads baked into third-party streams**, not ads the app inserts. **[I]**

---

## 3. Types of inserted content

| Type | Where it lives | Detectability | Fusion impact |
|---|---|---|---|
| **Baked mid-roll ads** | inside the media file/manifest | needs markers or content detection | desyncs audio if positions differ |
| **Baked promos / channel idents / bumpers** | inside the file | hard (no standard marker) | desyncs audio |
| **Pre/mid/post-roll CSAI** | separate ad media, player-inserted | easy if player controls it (`AdsMediaSource` + `AdPlaybackState`) | must be mirrored on both tracks |
| **SSAI** | stitched into the manifest/stream | manifest ad markers (`#EXT-X-CUE-OUT`, DASH `scte35`) | timeline is provider-defined |
| **Intro / outro / recap** | content segments | IntroDB provides intro/outro/recap | skip only if both tracks share them |
| **Credits / title cards** | content | scene/credit detection | alignment anchors |

---

## 4. Why Hindi sources carry ads and promos

The app's Hindi-direct providers are scraped web hosts (`hindilinks4u.guru`, `hindimoviestv.com`, `watchmovierulz.ws`, `movies123.pk`, `allmovieland`). **[V]** Such sources typically re-encode or re-mux **broadcast rips** or **streaming rips** that retain:

- TV-channel ad breaks and channel idents,
- streaming-service promos and "skip intro" bumpers,
- watermarks and hardcoded logos,
- sometimes a different aspect ratio or cropping.

None of this is labelled in the container. **[I]** The app's source layer flags these as `isHindi` / `isHindiDirect` / `isSplitted` but performs **no** ad detection. **[V]**

**Authorisation note:** regardless of detection, using these hosts' audio is out of scope under the standing constraints. Detection research here is about the *general problem* and about authorised sources that may still carry inserted material. **[V]** for the constraint.

---

## 5. Detection methods

### 5.1 Marker-based (preferred, exact)

| Marker | Container/manifest | Meaning |
|---|---|---|
| `#EXT-X-CUE-OUT` / `#EXT-X-CUE-IN` / `#EXT-X-CUE` | HLS | SCTE-35 ad/promo splice points |
| `#EXT-X-DISCONTINUITY` | HLS | timestamp discontinuity (often ad/credits boundary) |
| `#EXT-X-DATERANGE` (SCTE35) | HLS | program/date ranges |
| DASH `EventStream` / `scte35` | MPD | splice events |
| MP4 `elst` (edit list) | MP4 | initial offset / advertising-free start |

These are **provider-supplied**. If present, they are the cheapest and most reliable source of inserted-segment boundaries. **[I]**

### 5.2 Player-controlled CSAI

`AdsMediaSource` + `AdPlaybackState` lets the **player** insert ad media at defined positions and report ad group state. **[V]** Because the app controls both insertion points, a fused timeline could insert the same ad media on both tracks. The app has no `AdsLoader` implementation, so this is unavailable today. **[V]**

### 5.3 SSAI

`ServerSideAdInsertionMediaSource` accepts an `AdPlaybackStateUpdater` and `setAdPlaybackStates`, and corrects load-data positions against the ad state. **[V]** This is the correct primitive if the authorised video service stitches ads server-side. Unused by the app. **[V]**

### 5.4 Content-based detection (no markers)

| Technique | Signal | Cost | Reliability |
|---|---|---|---|
| Black-frame + silence detection | ad breaks often start/end with black frames and audio dips | low | moderate (false positives on dark scenes) |
| Scene-cut density | ad blocks have many hard cuts | low | moderate |
| Logo/watermark detection | channel idents | medium | high for idents, needs templates |
| Audio fingerprint vs known ad library | match ad creatives | high | high if a library exists |
| ASR + transcript matching | detect promo scripts | high | not on-device friendly |
| Manual per-title marker table | human-annotated | labour | exact |

All content-based methods require **new DSP that the app does not have** (no native media library; Media3 `MediaExtractorCompat` can supply PCM but no matching algorithm). **[V]** for absence.

### 5.5 What must **not** be done

- **No fixed-second trimming.** Trimming "the first 90 seconds" or "5 minutes at 12:00" assumes a layout that varies per title, per source and per broadcast. It silently corrupts content and is not a detection strategy. **[I]**
- **No hardcoded ad timestamps.** Same reason. **[I]**
- **No removal of provider advertising** to "clean" a stream — that would interfere with provider advertising restrictions. **[V]** for the constraint.

---

## 6. Distinguishing content from inserted material

A robust classifier needs at least two independent signals:

```
signal 1: container/manifest markers (authoritative if present)
signal 2: audiovisual features (black frames, silence, cut density, logo)
signal 3: duration/structure priors (ad blocks are typically 15/30/60 s;
          promos 5-20 s; idents 3-10 s)
decision:  marker wins; else feature vote; else unknown → treat as content
```

**Unknown must default to "content"**, not "ad". Mistakenly clipping content is worse than leaving an ad in place. **[I]**

### 6.1 Hypothetical detection example [A]
```
Video timeline (HLS) with markers:
  00:00:00  #EXT-X-CUE-OUT   (pre-roll ad, 00:00:00-00:00:20)
  00:00:20  #EXT-X-CUE-IN
  00:48:10  #EXT-X-DISCONTINUITY
  00:48:10  #EXT-X-CUE-OUT   (mid-roll block, 00:48:10-00:50:30)
  00:50:30  #EXT-X-CUE-IN
  02:05:00  #EXT-X-CUE-OUT   (post-roll, 02:05:00-end)
Audio (dub) timeline: no markers, but feature detector finds
  black+silence at 00:47:55-00:50:45 and a 12 s ident at 00:12:30.
→ marker-based map for video; feature-based candidate for audio;
  cross-check the two at the shared 00:48 break; if they agree within
  ~2 s, treat 00:48:10-00:50:30 as a shared inserted segment.
```

---

## 7. Handling inserted segments in a fused timeline

| Situation | Policy |
|---|---|
| Inserted segment present in **both** tracks at the same place | keep it; it is shared content (e.g. a theatrical trailer bumper) |
| Inserted segment only in **video** | either play it with the dub's audio continuing (ducking) or skip it and pad the audio; **policy decision** |
| Inserted segment only in **audio** | skip it and hold/freeze the video, or play it as audio-only |
| Positions differ | build a piecewise map: video segment ↔ audio segment, with the inserted blocks as boundaries |
| Markers absent | fall back to feature detection; if confidence is low, treat as content and accept possible desync |

**The app has none of these policies.** Its only segment mechanism is IntroDB intro/outro/recap seek. **[V]**

---

## 8. Media3 primitives relevant to ads (bundled, unused)

| Primitive | Verified API | Use |
|---|---|---|
| `ServerSideAdInsertionMediaSource` | `AdPlaybackStateUpdater`, `setAdPlaybackStates`, `SharedMediaPeriod`, `canUpdateMediaItem`, `correctMediaLoadData` | SSAI timelines |
| `AdsMediaSource` | `AdsLoader`, `AdViewProvider`, `adMediaSourceFactory` | CSAI insertion |
| `AdPlaybackState` | `withAdGroupTimeUs`, `withAdCount`, `withAdDurationsUs`, `withIsServerSideInserted`, `withContentDurationUs`, `withAdResumePositionUs`, `AD_STATE_*` | ad state model |
| `DefaultMediaSourceFactory` | `setServerSideAdInsertionMediaSourceFactory`, `setAdsLoaderProvider`, `setAdViewProvider`, `setLocalAdInsertionComponents` | wiring |

**[V]** for all APIs. **None referenced by app code.** **[V]**

---

## 9. Summary

- The app shows **no ads** (`requestAndDisplayAd()` is a no-op; ad prefs forced off) and bundles **no ad SDK** beyond the advertising-ID client. **[V]**
- The ad problem for fusion is **ads/promos baked into third-party streams**, which are unlabelled. **[I]**
- Marker-based detection (HLS SCTE-35 / discontinuity, DASH events, MP4 edit lists) is the only exact method; content-based detection needs DSP the app lacks. **[V]** for absence, **[I]** for methods.
- **Fixed-second or hardcoded trimming is explicitly rejected** as a strategy. **[I]**
- Media3's CSAI/SSAI primitives exist but are unused; the app has no `AdsLoader`. **[V]**
- Unknown segments must default to "content". **[I]**
