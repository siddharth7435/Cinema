# Phase 0.5 — Smart Audio/Video Fusion Validation & Security Investigation

**Target:** `flix.com.vision` 4.5.0r (versionCode 97), Media3/ExoPlayer 1.9.2
**Date:** 2026-12-20
**Nature:** research / analysis / validation only. **No implementation, no player change, no APK change, no new dependency.**

## Deliverables — `phase0.5/reports/`

| # | Report | Question it answers |
|---|---|---|
| 1 | `SMART_FUSION_TECHNICAL_FEASIBILITY.md` | Can FlixVision combine a video source with a separate Hindi audio source? |
| 2 | `AUDIO_VIDEO_COMPATIBILITY_ANALYSIS.md` | What makes a video/audio pair compatible, and what are the tiers + fallbacks? |
| 3 | `ADVERTISEMENT_AND_INSERTED_CONTENT_DETECTION.md` | Why do Hindi sources carry ads/promos, and how can inserted material be detected? |
| 4 | `TIMELINE_MAPPING_AND_SYNCHRONISATION.md` | How to keep the two timelines aligned (offset, anchors, drift, seek, ads, cuts)? |
| 5 | `MEDIA3_IMPLEMENTATION_OPTIONS.md` | Which Media3 options exist, and which are already used / bundled-unused / custom / impractical? |
| 6 | `SECURITY_REVIEW.md` | What do HopMon/AltPop/proxy/tunnel/trust-all TLS do, and what is confirmed vs assumed? |
| 7 | `ANDROID_TV_PERFORMANCE_ASSESSMENT.md` | What are the memory/CPU/decode/buffering/network/latency/long-session/recovery costs? |
| 8 | `VALIDATION_AND_TEST_MATRIX.md` | How would fusion be validated, with what pass/fail criteria? |
| 9 | `FINAL_ARCHITECTURE_RECOMMENDATION.md` | Which approach is recommended, with what trade-offs and build order? |
| 10 | `PHASE_1_READINESS_ASSESSMENT.md` | Is Phase 1 genuinely ready? |

## Evidence

- Phase 0 reports (input, unmodified): `phase0/reports/`
- Phase 0.5 decompiled classes: `phase0/analysis/src05/` (Media3 primitives, HopMon, AltPop, TLS helpers)
- Remote config: `phase0/external/cg.json`
- APK: `google_drive/FlixVision_v4.5.0r.apk` (sha256 `07dbbb21118419f66d91920610e1ab63fd58380cd84ae32d703db1673b1dab08`)

## Verification legend used throughout

- **[V]** verified in the APK
- **[I]** inferred / domain knowledge
- **[U]** unverifiable in this environment
- **[A]** assumption or hypothetical example
- **[R]** redacted secret (never reproduced)

## Key findings (summary)

1. Every Media3 primitive needed for client-side merge/clip/pad/metadata/ad-state **is already in the APK** and unused. **[V]**
2. The app has **no** pairing model, **no** timeline map, **no** drift correction and **no** ad detection. **[V]**
3. The dominant blockers are **authorised content and timing metadata**, not Media3. **[U]**
4. The APK bundles **proxy/tunnel SDKs** (HopMon/Moneytiser, AltPop) and **trust-all TLS** paths — a security liability independent of fusion. **[V]**
5. **Phase 1 is conditionally ready**: content-independent groundwork can start; Mode B playback cannot. **[I]**

## Constraints honoured

- No implementation, no UI change, no new screens, no new playback functionality.
- Phase 0 reports unmodified; APK unmodified; no new dependencies; `main` untouched.
- No fabricated results; no test claimed as passed; no secrets in reports.
- Work committed on the session branch `arena/edb997be-cinema` (Arena fixes one branch per session; a separate branch cannot be created).
