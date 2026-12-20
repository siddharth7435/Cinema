# Phase 1 Implementation Roadmap — Smart Audio-Video Fusion Engine

**Report:** PHASE_1_IMPLEMENTATION_ROADMAP.md
**Status:** **planning only.** Phase 1 has **not** been started and must not start without explicit approval.
**Date:** 2026-12-20
**Inputs:** all Phase 0 reports, especially `SMART_AUDIO_VIDEO_FUSION_FEASIBILITY.md` and `PROPOSED_TECHNICAL_ARCHITECTURE.md`.

> **Verification legend:** **[V]** verified; **[I]** inferred/estimate; **[U]** unverifiable. Effort figures are **rough order-of-magnitude estimates** for planning only, not commitments.

---

## 1. Gate: do not start until these are true

| # | Precondition | Owner | Status |
|---|---|---|---|
| G1 | Explicit approval to begin Phase 1 | user | pending |
| G2 | An **authorised** source of Hindi audio is identified (manifest track or licensed file) | content/legal | **[U]** — cannot be established by code analysis |
| G3 | At least one title with a verified same-edition 4K video + authorised Hindi audio | content | **[U]** |
| G4 | Legal sign-off that pairing the two is permitted | legal | **[U]** |
| G5 | A reference Android TV device is available for measurement | engineering | **[U]** |

**If G2/G3/G4 cannot be satisfied, Phase 1 should be limited to Mode A (in-manifest multi-track), which needs no separate audio asset.** **[I]**

## 2. Workstreams

| WS | Name | Components | Depends on | Est. effort |
|---|---|---|---|---|
| WS-0 | Foundations: fusion model + metadata analyzer | 1 | G1 | M |
| WS-1 | Compatibility analyzer | 2 | WS-0 | S |
| WS-2 | Mode A: in-manifest Hindi track selection | 5, 6 (partial) | WS-0 | S |
| WS-3 | Mode B: merged-source playback path | 6 | WS-1 | M |
| WS-4 | Timeline/content matcher | 3 | WS-3 | L |
| WS-5 | Sync engine | 4 | WS-4 | L |
| WS-6 | Failure/fallback manager | 7 | WS-3, WS-5 | M |
| WS-7 | Test harness + on-device measurement | — | WS-2..WS-6 | M |
| WS-8 | (Parallel, optional) security hardening: remove proxy/tunnel SDK | — | G1, separate approval | M |

Effort scale: S ≈ days, M ≈ 1–2 weeks, L ≈ 3+ weeks, per workstream, assuming a small team. **[I]**

## 3. Recommended sequence

```
G1 ──► WS-0 ──┬──► WS-1 ──► WS-3 ──► WS-4 ──► WS-5 ──► WS-6 ──► WS-7
              └──► WS-2 ─────────────────────────────► WS-7
WS-8 (parallel, gated separately)
```

**Rationale:** WS-0 is prerequisites for everything. WS-2 (Mode A) is cheapest and lowest-risk and can ship first. WS-3→WS-4→WS-5 is the hard core and should not be started until G2/G3/G4 are satisfied. WS-6 wraps the risky path. WS-7 runs continuously. **[I]**

## 4. Phase details

### Phase 1.0 — Foundations (WS-0)
- Add a `FusionPair`/`FusionCandidate`/`TimelineMap` model (new package, no change to `VideoSource` behaviour).
- Wire Media3 `MetadataRetriever`/`MediaExtractorCompat` on a worker thread to extract duration/language/sample rate.
- Add an authorised-source abstraction (manifest audio adaptation **or** licensed file URI).
- **Exit:** metadata extraction works for a sample of existing sources; unit tests for the model.

### Phase 1.1 — Compatibility analyzer (WS-1)
- Implement the checks in `PROPOSED_TECHNICAL_ARCHITECTURE.md` §3.2.
- Emit `CompatibilityReport` with reasons.
- **Exit:** analyzer correctly rejects mismatched editions and unsupported codecs on a fixture set.

### Phase 1.2 — Mode A: in-manifest track selection (WS-2)
- Extend the existing audio-track menu to show manifest audio adaptations (language labels).
- Use `TrackSelectionParameters`/`TrackSelectionOverride` with `hi` preference.
- **Exit:** a multi-track DASH/HLS fixture plays with Hindi audio selected; no regression in existing track switching.

### Phase 1.3 — Mode B: merged-source path (WS-3)
- Add `BetterVideoPlayer.setFusionSource(MediaSource, FusionMetadata)` (new overload; existing `setSource` untouched).
- Build the source graph with `MergingMediaSource(adjustPeriodTimeOffsets=true, clipDurations=true)`, optional `SilenceMediaSource` padding, optional `ClippingMediaSource` trimming.
- **Exit:** a fixture pair plays with video from one source and audio from another.

### Phase 1.4 — Timeline/content matcher (WS-4)
- Implement metadata-based offset first (provider-supplied).
- Add anchor-based alignment (scene/silence) as a second method.
- Fingerprint/cross-correlation only if the above prove insufficient.
- **Exit:** alignment error within tolerance on the fixture set.

### Phase 1.5 — Sync engine (WS-5)
- Drift monitoring via `MediaClock`/`Player` callbacks.
- Correction via audio resampling / speed / micro-seek.
- Re-anchor at known anchors.
- **Exit:** sustained A/V alignment on a ≥ 30-minute fixture; recovery after induced stall.

### Phase 1.6 — Failure/fallback manager (WS-6)
- Implement the failure table from §3.7 of the architecture report.
- Fall back to the original audio track on any fusion error.
- **Exit:** injected failures all fall back cleanly with a user-visible message.

### Phase 1.7 — Test harness and measurement (WS-7)
- On-device performance comparison vs baseline.
- Lip-sync accuracy measurement.
- Regression suite for existing playback.
- **Exit:** performance report with real numbers (not estimates).

### Phase 1.8 — Optional security hardening (WS-8)
- Remove/replace the HopMon + AltPop proxy/tunnel stack (`libhopmn.so`, `libalt.so`, `io.hopmonsdk.*`, `com.ax.altpop.*`, `App.initTech`, `l5.a` scheduling).
- Replace the trust-all TLS manager (`M4.g`/`M4.d`) on API < 28.
- **This is independent of fusion and needs its own approval.** **[V]** for the targets; **[P]** for the work.

## 5. Milestones and exit criteria

| Milestone | Criteria |
|---|---|
| M0: approved foundations | G1 true; WS-0 exit met; no change to existing playback |
| M1: Mode A usable | Hindi track selectable on a multi-track fixture; no regressions |
| M2: Mode B usable | separate audio file plays merged with video; compatibility gate works |
| M3: sync acceptable | drift stays within tolerance on a long fixture |
| M4: safe | all failure modes fall back; performance measured |

## 6. Test gates (entry/exit per phase)

- **Fixture library:** licensed/authorised sample content with known offsets, plus synthetic fixtures with injected drift and duration mismatch.
- **Regression gate:** existing `SimpleVideoPlayer`/`BetterVideoPlayer` tests must pass unchanged before and after each phase.
- **Compatibility gate:** no fusion path may run without an approved `CompatibilityReport`.
- **Fallback gate:** any fusion error must resolve to normal playback within a bounded time.
- **Performance gate:** no phase may merge without on-device numbers (reject synthetic-only evidence).

## 7. Explicit non-goals for Phase 1

- No UI redesign beyond the audio-choice entry.
- No new screens.
- No change to existing source/streaming behaviour.
- No DRM circumvention, no scraping of unauthorised audio.
- No on-device transcoding.
- No server-side component unless separately approved.

## 8. Risks that could stop or reshape Phase 1

| Risk | Impact | Response |
|---|---|---|
| No authorised Hindi audio asset | blocks Mode B | ship Mode A only |
| Dubs are different cuts | makes Mode B unreliable | per-title compatibility gate; fallback |
| Provider refuses to expose Hindi track | blocks both modes | abandon feature for that provider |
| On-device DSP too expensive | makes sync unacceptable | move alignment server-side or pre-compute offsets |
| Legal objection to pairing | blocks | stop; do not proceed |

## 9. Immediate next actions (if approved)

1. Confirm G1–G5, especially the authorised audio source.
2. Produce a 5-title fixture list with verified edition/duration data.
3. Start WS-0 and WS-2 in parallel.
4. Schedule on-device measurement before WS-4.

**Do not begin until G1 is confirmed.**
