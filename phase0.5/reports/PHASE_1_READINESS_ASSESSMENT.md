# 10 — Phase 1 Readiness Assessment (Phase 0.5)

**Report:** PHASE_1_READINESS_ASSESSMENT.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Question:** Is Phase 1 (implementation) genuinely ready to start?
**Answer:** **No — not unconditionally.** The player-side primitives are ready; the content, timing metadata and validation environment are not.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred · **[U]** unverifiable here · **[A]** assumption · **[R]** redacted.

---

## 1. Readiness scoreboard

| Area | Readiness | Evidence |
|---|---|---|
| Media3 primitives for merge/clip/pad | ✅ **ready** | bundled and decompiled `[V]` |
| Metadata extraction primitives | ✅ **ready** | `MetadataRetriever`, `MediaExtractorCompat` `[V]` |
| Ad state primitives | ✅ **ready** | `AdPlaybackState`, `AdsMediaSource`, `ServerSideAdInsertionMediaSource` `[V]` |
| Existing audio-track selection | ✅ **ready** | `getAvailableAudioTracks` / `setAudioTrack` `[V]` |
| Existing error/fallback dialogs | ✅ **ready** | `SimpleVideoPlayer` error paths `[V]` |
| Pairing model (video ↔ audio) | ❌ **absent** | `VideoSource` has no audio fields `[V]` |
| Compatibility gate | ❌ **absent** | `getStreamScore` ranks labels only `[V]` |
| Timeline map / sync engine | ❌ **absent** | no drift or piecewise logic `[V]` |
| Ad/inserted-segment detection | ❌ **absent** | IntroDB intro/outro/recap only `[V]` |
| Authorised Hindi audio supply | ❌ **unknown** | no content partner `[U]` |
| Timing metadata (offset/ad markers) | ❌ **unknown** | depends on supplier `[U]` |
| Validation media + device | ❌ **absent** | no device, no authorised media `[V]`/`[U]` |
| Security remediation (proxy/tunnel/TLS) | ⚠️ **not started** | components present `[V]` |

**Overall: conditional go.** Phase 1 can begin on the **metadata analyzer and compatibility gate** (which need no licensed content to design and unit-test with synthetic data), but **Mode B playback work must not start until authorised content with timing metadata exists.** **[I]**

---

## 2. What is genuinely ready

1. **The Media3 building blocks exist in the APK.** `MergingMediaSource`, `ClippingMediaSource`, `SilenceMediaSource`, `MetadataRetriever`, `MediaExtractorCompat`, `PlaybackParameters`, `StandaloneMediaClock`, `DefaultAudioSink`, and the ad primitives are all present and their APIs verified. **[V]**
2. **No new dependency is needed** for the player-side work. **[V]**
3. **The existing audio-track API** (`getAvailableAudioTracks` / `setAudioTrack`) is a proven base for Mode A. **[V]**
4. **The app's error handling** provides a place to hook fallback behaviour. **[V]**

---

## 3. What is not ready

| Gap | Why it blocks | Needed from |
|---|---|---|
| No authorised Hindi audio | without it, Mode B is out of scope | content partner |
| No timing metadata (offset, ad markers, edition id) | the timeline map would be guesswork | content partner / provider API |
| No pairing model | cannot express a video+audio pair | app engineering (Phase 1.1) |
| No compatibility gate | risk of unusable merges | app engineering (Phase 1.2) |
| No sync engine | drift would make long films unusable | app engineering (Phase 1.6) |
| No ad detection | inserted segments would desync | content partner + engineering |
| No validation rig | nothing can be proven | device + authorised media |
| Proxy/tunnel + trust-all TLS | security liability, not blocking fusion | remediation (independent) |

**[V]** for the absences; **[I]** for the blocking logic.

---

## 4. Preconditions for a genuine go

| # | Precondition | Owner | Status |
|---|---|---|---|
| P1 | Named authorised source for Hindi audio (manifest track or licensed file) | content | **[U]** |
| P2 | Per-title timing metadata (offset, edition id, ad markers) or a licensed alignment service | content | **[U]** |
| P3 | A compatible reference Android TV device | testing | **[U]** |
| P4 | Authorised sample media for the validation matrix | content/legal | **[U]** |
| P5 | Decision on whether Mode A alone is sufficient | product | **[U]** |
| P6 | Security remediation plan for HopMon/AltPop/TLS | engineering | **[I]** |

**Gate rule:** if P1 or P2 cannot be satisfied, **Mode B must be descoped** and only Mode A pursued. **[I]**

---

## 5. Risk register (top)

| Risk | Likelihood | Impact | Mitigation |
|---|---|---|---|
| No authorised dub exists per title | high | fatal for Mode B | prefer Mode A; descope Mode B |
| Edition/cut mismatch undetectable | high | unusable sync | compatibility gate + refuse T4 |
| Drift over 2 h | high | poor UX | sync engine + fallback |
| Ad structure mismatch | high | desync | markers from supplier; else refuse |
| Low-end TV memory/CPU | medium | stalls | lower buffer target; fallback |
| Security liability (proxy/tunnel/TLS) | high | privacy/security | remediate independently |
| Over-claiming readiness | medium | wasted effort | this report's gate rule |

**[I]** for all likelihood/impact judgements.

---

## 6. What Phase 1 may start on safely **now**

These do **not** require licensed content and carry low risk:

1. **Metadata analyzer** design + unit tests with synthetic `Format`/`Timeline` objects. **[I]**
2. **Compatibility gate** model (T1–T4) + synthetic unit tests. **[I]**
3. **Pairing model** design (new fields/side model, no change to existing playback). **[I]**
4. **Mode A** generalisation of audio-track selection to BCP-47 language codes. **[I]**
5. **Security remediation** of the proxy/tunnel components and trust-all TLS. **[I]**

These **must wait** for content/device:

6. Timeline map with real offsets. **[I]**
7. Mode B source graph + sync engine. **[I]**
8. Ad/inserted-segment detection. **[I]**
9. Validation matrix execution. **[I]**

---

## 7. Honest bottom line

- **Technically**, the APK already contains everything Media3 needs for a client-side merge; that part is genuinely ready. **[V]**
- **Practically**, the feature cannot be built or validated without **authorised Hindi audio and timing metadata**, which do not exist in this environment. **[U]**
- **Therefore Phase 1 is not genuinely ready to deliver a working fusion feature.** It is ready to start the **low-risk, content-independent groundwork** (metadata analyzer, compatibility gate, Mode A, security remediation) while the content preconditions are resolved. **[I]**
- Any plan that claims a working fused playback feature without P1–P4 is **not supported by the evidence**. **[V]** for the evidence, **[I]** for the conclusion.

---

## 8. Evidence index

| Claim | Evidence |
|---|---|
| Primitives present and unused | `phase0/analysis/src05/` + grep of `phase0/analysis/src/flix_com_vision*.java` |
| No pairing fields | `phase0/analysis/src/flix_com_vision_models_VideoSource.java` |
| No sync/drift logic | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java` |
| Existing track API | same |
| No ad SDK / no-op ad path | `SimpleVideoPlayer.requestAndDisplayAd`, DEX scan |
| Security components | `phase0/analysis/src05/io_hopmonsdk_*.java`, `com_ax_altpop_*.java`, `M4_g.java`, `M4_d.java`, `o5_c.java`, `o5_e.java` |
| No device/toolchain | Phase 0.5 environment inspection |
