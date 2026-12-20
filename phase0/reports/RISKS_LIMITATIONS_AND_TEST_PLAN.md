# Risks, Limitations and Test Plan — FlixVision v4.5.0r

**Report:** RISKS_LIMITATIONS_AND_TEST_PLAN.md
**Date:** 2026-12-20
**Scope:** Phase 0 investigation limitations, risk register, and the test strategy for any future fusion work. No tests were executed in Phase 0.

> **Verification legend:** **[V]** verified; **[I]** inferred/estimate; **[U]** unverifiable.

---

## 1. Limitations of this Phase 0 investigation

| # | Limitation | Consequence | Mitigation for later phases |
|---|---|---|---|
| L1 | **No authoritative source repository** exists for `flix.com.vision` | APK↔source diff impossible; architecture is inferred from bytecode | treat decompiled code as the specification; re-verify after any rebuild |
| L2 | **No runtime execution** (no device/emulator, no Java/Android toolchain) | no behavioural or performance measurements | on-device Phase 1 measurement (G5) |
| L3 | **No licensed/authorised Hindi audio** available | authorisation-dependent conclusions are untestable | legal/content gate G2–G4 before Mode B |
| L4 | **No access to provider backends** | source availability, ad markers, offsets unknown | use authorised manifests; treat provider behaviour as external |
| L5 | Third-party RE notes are **untrusted external content** | their claims may be wrong or malicious | only IOCs independently re-verified against the APK were adopted (`APK_SOURCE_COMPARISON.md` §5) |
| L6 | R8 full-mode obfuscation | original identifiers/structure lost | rely on types, call sites and string constants |
| L7 | Decompiled local variable types are noisy | some statements could be misread | cross-check with string evidence and multiple call sites |
| L8 | Remote config is live and may change | findings may drift from the live product | record the config version/date; re-check on change |
| L9 | Only one build analysed (v4.5.0r) | other versions may differ | re-run the analysis for any new build |

## 2. Risk register

### 2.1 Legal / authorisation risks (highest)

| ID | Risk | Likelihood | Impact | Response |
|---|---|---|---|---|
| R-01 | Using scraped/unauthorised Hindi audio | high (if built on current providers) | feature illegal; app removal | **do not** use scraped audio; require authorised supply |
| R-02 | Pairing licensed video with licensed-but-non-dub audio | medium | copyright/derivative work issue | legal review per title |
| R-03 | Circumventing DRM to extract video for merging | medium (tempting) | illegal; violates constraints | forbidden; use manifest tracks only |
| R-04 | Redirecting traffic through a proxy/tunnel SDK | **confirmed present** | user traffic exposure; Play Protect removal | remove in WS-8; not part of fusion |

### 2.2 Content / matching risks

| ID | Risk | Likelihood | Impact |
|---|---|---|---|
| R-05 | Dub is a different edition/cut | high | fusion unusable for that title |
| R-06 | Dub has different ads/credits | high | audio mismatch at breaks |
| R-07 | Dub runtime differs (frame rate/censorship) | medium | linear drift; needs rate handling |
| R-08 | Hindi flag is wrong/coarse | medium | wrong language selected |
| R-09 | No mid-roll ad markers available | high | cannot align ads automatically |

### 2.3 Technical / performance risks

| ID | Risk | Likelihood | Impact |
|---|---|---|---|
| R-10 | A/V drift exceeds perceptual threshold | medium | poor quality; user complaints |
| R-11 | On-device DSP too expensive | medium | jank/battery on TV |
| R-12 | Dual-stream bandwidth/memory | medium | stalls on slow networks |
| R-13 | Incompatible audio codec/layout | medium | silence or wrong downmix |
| R-14 | Fusion breaks existing playback | low (isolated design) | regressions |
| R-15 | `SimpleCache` unbounded growth | medium | storage exhaustion |

### 2.4 Project / process risks

| ID | Risk | Response |
|---|---|---|
| R-16 | No source control of original code | keep investigation on a branch; never modify originals |
| R-17 | Feature scoped too broadly | gate Mode B behind G2–G4; ship Mode A first |
| R-18 | Fabricated test evidence | test plan below requires real, reproducible runs and labels estimates |

## 3. Test strategy — separating feasible from infeasible cases

The test plan is organised so that **infeasible** pairings are detected and rejected **before** playback, and **feasible** pairings are measured objectively.

### 3.1 Fixture classes

| Fixture | Purpose | Expected verdict |
|---|---|---|
| F-A1: DASH manifest, 4K video + Hindi audio adaptation, same edition | Mode A golden path | **feasible** |
| F-A2: HLS manifest with `#EXT-X-MEDIA` Hindi audio | Mode A golden path | **feasible** |
| F-B1: separate video + audio, same edition, same duration, no ads | Mode B golden path | **feasible** |
| F-B2: separate video + audio, same edition, audio shorter | padding case | **feasible with padding** |
| F-B3: separate video + audio, same edition, audio longer | clipping case | **feasible with clipping** |
| F-B4: separate video + audio, different editions | mismatch | **infeasible** |
| F-B5: separate video + audio, different frame rates | rate mismatch | **infeasible / needs rate map** |
| F-B6: video + audio with different ad positions | ad mismatch | **infeasible without markers** |
| F-B7: audio codec unsupported by device | codec | **infeasible** |
| F-B8: audio language not Hindi | language | **infeasible** |
| F-B9: DRM-protected video, no exposed Hindi track | DRM | **infeasible (do not circumvent)** |
| F-B10: audio from scraped host | authorisation | **infeasible (policy)** |
| F-S1: induced buffer stall mid-playback | sync recovery | feasible; must recover |
| F-S2: induced clock drift | drift correction | feasible; must correct |
| F-S3: user seek to a landmark | seek mapping | feasible; must stay aligned |

### 3.2 Test layers

**L1 — Unit tests (no device):**
- `CompatibilityReport` verdicts for every fixture class above.
- `TimelineMap` piecewise offset math.
- `VideoSource`/fusion model serialisation.
- Rule: a fixture whose verdict is not the expected one fails the build.

**L2 — Component tests (JVM/Robolectric-style, no device):**
- Metadata analyzer against local manifest/file fixtures.
- Compatibility analyzer against synthetic duration/language/codec inputs.
- Fallback manager state machine.

**L3 — On-device integration tests (real device, required):**
- Golden-path playback for F-A1/F-A2/F-B1.
- Fallback on F-B4..F-B10 (must not crash, must fall back).
- Seek/stall behaviour for F-S1..F-S3.
- Regression: existing playback tests unchanged.

**L4 — Subjective/quality tests:**
- Lip-sync acceptability (e.g. ITU-R BT.1359-style ±60 ms window) with human listeners on a sample.
- Not replaceable by objective metrics alone. **[I]** for the threshold.

**L5 — Performance tests:**
- Start-up, first-frame, memory, bandwidth, CPU for baseline vs fused.
- Must be measured on the reference device; synthetic microbenchmarks are not acceptable evidence. **[U]** until run.

### 3.3 Feasibility decision procedure (per title)

```
1. Discover candidates            → if none: STOP (infeasible)
2. Compatibility analyzer         → INCOMPATIBLE: STOP, hide option
3. Mode available? A → proceed; B → proceed
4. Timeline matcher               → low confidence: STOP or fallback
5. Play with sync engine          → drift/status monitored
6. Any failure                    → fallback manager → normal playback
```

The gate at step 2 is what keeps **infeasible** cases from ever reaching the user. **[P]**

## 4. Acceptance criteria (for any Phase 1 increment)

| Criterion | Threshold |
|---|---|
| Compatibility gate accuracy | 100% on the fixture set (no infeasible case reaches playback) |
| Golden-path playback | no crash, audio is the Hindi track |
| Lip-sync | within perceptual tolerance for the test clip |
| Drift | stays within tolerance over ≥ 30 min, or recovers |
| Fallback | ≤ bounded time, user-visible message, no crash |
| Regression | existing playback test suite passes unchanged |
| Performance | on-device numbers reported; no unexplained regression |

## 5. Reporting rules (to prevent fabricated evidence)

1. Every test result must record device, build, fixture id, and timestamp.
2. Estimates must be labelled **[I]**; unverifiable items **[U]**.
3. No hardcoded or synthetic "pass" may be presented as a real playback result.
4. Failed tests must be reported with the failure, not omitted.
5. Any test requiring licensed content must name the licence/source; if unavailable, the test is marked **blocked**, not passed.

## 6. Summary

- The investigation is limited by the absence of source, runtime, licensed audio and provider access; these are recorded as L1–L9. **[V]**
- The dominant risks are legal/authorisation (R-01..R-04) and content matching (R-05..R-09). **[I]**
- The test strategy is designed to **reject infeasible pairs before playback** and to measure feasible pairs objectively, with explicit rules against fabricated evidence. **[P]**
- No test was executed in Phase 0; the plan is ready for Phase 1.
