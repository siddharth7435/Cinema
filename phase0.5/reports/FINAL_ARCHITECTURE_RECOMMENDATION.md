# 09 — Final Architecture Recommendation (Phase 0.5)

**Report:** FINAL_ARCHITECTURE_RECOMMENDATION.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Status:** recommendation only. **Nothing is implemented.** No approval to start Phase 1 is given or implied by this document.

> **Verification legend:** **[V]** verified in the APK · **[I]** inferred · **[U]** unverifiable · **[A]** assumption · **[R]** redacted.

---

## 1. Decision

**Adopt a two-track strategy:**

1. **Primary: Mode A — in-manifest multi-track audio selection.** Lowest risk, reuses verified app features, compliant.
2. **Secondary (gated): Mode B — separate authorised audio merged with `MergingMediaSource` + a piecewise timeline map + a drift engine.** Only for titles that pass a strict compatibility gate, with an instant fallback to original audio.

**Do not** build a custom `MediaSource`/`MediaPeriod` in the first iteration, and **do not** build on-device transcoding or on scraped audio. **[I]**

---

## 2. Approaches compared

### Approach A — In-manifest multi-track (track selection)

```
DASH/HLS manifest (video + Hindi audio adaptation)
        │
        ▼
DefaultMediaSourceFactory.createMediaSource(item)      [bucket 1: already used]
        │
        ▼
DefaultTrackSelector + TrackSelectionOverride("hi")    [bucket 1: already used]
        │
        ▼
existing player (SimpleVideoPlayer / BetterVideoPlayer)
```

| Dimension | Assessment |
|---|---|
| Engineering effort | **low** — generalise the existing `setAudioTrack` path |
| Player risk | **low** — no new source graph |
| Content requirement | a licensed manifest that carries the Hindi track |
| Compliance | **good** — no decryption, provider-controlled |
| Sync risk | **none** — one timeline |
| Fallback | trivial: select the original track |
| Testability | **high** — measurable with a single manifest |
| Verdict | **preferred** |

### Approach B — Separate audio merged client-side

```
videoSource (video, no audio)  ─┐
                                ├─► MergingMediaSource(adjustPeriodTimeOffsets=true,
audioSource (audio only)       ─┘              clipDurations=true)
        │
        ▼
ClippingMediaSource (optional trim)  →  SilenceMediaSource (optional pad)
        │
        ▼
BetterVideoPlayer + SyncEngine (drift monitor / corrector)
```

| Dimension | Assessment |
|---|---|
| Engineering effort | **high** — pair model, metadata analyzer, timeline map, sync engine, fallback |
| Player risk | **medium-high** — two sources, two clocks |
| Content requirement | a licensed separate Hindi audio file/stream |
| Compliance | **good if authorised**, forbidden if scraped |
| Sync risk | **high** — offset, drift, ads, cuts |
| Fallback | required: revert to original audio |
| Testability | **medium** — needs authorised media and a sync measurement rig |
| Verdict | **gated secondary** |

### Approach C — Custom `MediaSource`/`MediaPeriod`

```
CustomFusionSource extends BaseMediaSource
  └─ CustomFusionPeriod implements MediaPeriod
       ├─ child video period
       └─ child audio period
       └─ applies TimelineMap in seekToUs / getBufferedPositionUs / loading
```

| Dimension | Assessment |
|---|---|
| Engineering effort | **very high** — reimplements scheduling, buffering, seek |
| Player risk | **high** |
| Benefit | full control over piecewise mapping and inserted segments |
| Verdict | **defer** until Approach B's limits are measured |

### Approach D — Server-side remux

| Dimension | Assessment |
|---|---|
| Engineering effort | outside the app |
| Player risk | low (one stream) |
| Content requirement | an authorised media service |
| Verdict | **out of app scope** |

---

## 3. Trade-off summary

| Criterion | A | B | C | D |
|---|---|---|---|---|
| Time to value | ✅ fast | ⚠️ slow | ❌ slowest | ⚠️ external |
| Risk | ✅ low | ⚠️ high | ❌ high | ✅ low |
| Needs new Media3 wiring | ✅ none | ⚠️ some | ❌ much | ✅ none |
| Handles separate audio | ❌ | ✅ | ✅ | ✅ |
| Sync correctness | ✅ exact | ⚠️ needs engine | ⚠️ needs engine | ✅ exact |
| Compliance (authorised) | ✅ | ✅ if authorised | ✅ if authorised | ✅ |
| Uses verified app features | ✅ | ⚠️ mixed | ❌ | ✅ |
| Recommended | **yes** | **gated** | no | external |

---

## 4. Recommended target architecture

```
┌──────────────────────────────────────────────────────────────┐
│ LinksActivity (existing)                                     │
│   builds VideoSource list (existing)                         │
└───────────────┬──────────────────────────────────────────────┘
                │
                ▼
┌──────────────────────────────────────────────────────────────┐
│ 1. Metadata Analyzer            [bucket 2: MetadataRetriever,│
│    duration/codec/rate/channels/language     MediaExtractor] │
└───────────────┬──────────────────────────────────────────────┘
                │
                ▼
┌──────────────────────────────────────────────────────────────┐
│ 2. Compatibility Gate          [bucket 3: new code]          │
│    T1 fully / T2 after correction / T3 partial / T4 reject   │
└───────────────┬──────────────────────────────────────────────┘
                │
        ┌───────┴────────┐
        ▼                ▼
┌──────────────┐  ┌────────────────────────────────────────────┐
│ Mode A       │  │ 3. Timeline Map      [bucket 3: new code]  │
│ track select │  │    piecewise {videoStart, audioStart, rate}│
│ (existing)   │  └───────────────┬────────────────────────────┘
└──────────────┘                  │
                                  ▼
                  ┌────────────────────────────────────────────┐
                  │ 4. Source Graph      [bucket 2: merge/clip/│
                  │    MergingMediaSource + Clipping + Silence │
                  └───────────────┬────────────────────────────┘
                                  │
                                  ▼
                  ┌────────────────────────────────────────────┐
                  │ 5. Sync Engine       [bucket 3: new code]  │
                  │    drift monitor / resample / micro-seek   │
                  └───────────────┬────────────────────────────┘
                                  │
                                  ▼
                  ┌────────────────────────────────────────────┐
                  │ 6. Fallback Manager  [bucket 3: new code]  │
                  │    revert to original audio on failure     │
                  └────────────────────────────────────────────┘
```

**[V]** for every bundled Media3 class named; **[I]** for the orchestration and the new-code components.

---

## 5. Build order (if Phase 1 is approved)

| Phase | Deliverable | Depends on | Risk |
|---|---|---|---|
| **1.0** | Authorised content supply + pairing metadata (edition id, offset, ad markers) | content partner | **blocks everything** |
| **1.1** | Metadata analyzer using `MetadataRetriever` / `MediaExtractorCompat` | 1.0 | low |
| **1.2** | Compatibility gate (T1–T4) | 1.1 | low |
| **1.3** | Mode A: generalise audio-track selection to language codes | 1.2 | low |
| **1.4** | Timeline map model + unit tests (synthetic maps) | 1.1 | medium |
| **1.5** | Mode B source graph (`MergingMediaSource` + clip/pad) | 1.4 | medium |
| **1.6** | Sync engine (drift monitor + correction) | 1.5 | high |
| **1.7** | Fallback manager + user messaging | 1.5 | medium |
| **1.8** | Ad/inserted-segment handling (markers first, features later) | 1.4 | high |
| **1.9** | Validation matrix execution on authorised media | 1.0–1.8 | — |
| **1.10** | Performance tuning on low-end TV | 1.9 | medium |

**Gate:** do not start 1.4+ until 1.0 supplies real timing metadata for at least one title. Without it, 1.4–1.6 are built on guesses. **[I]**

---

## 6. Non-goals (unchanged)

- No UI redesign beyond a small audio-choice entry. **[I]**
- No change to existing single-stream behaviour. **[V]** for the constraint.
- No DRM circumvention. **[V]**
- No scraped/unauthorised audio. **[V]**
- No on-device transcoding. **[V]**
- No new third-party dependency (everything needed is bundled). **[V]**

---

## 7. Summary

- **Mode A is the recommendation** for any title whose licensed manifest carries a Hindi audio track. **[I]**
- **Mode B is a gated secondary path** requiring a pair model, a compatibility gate, a timeline map, a sync engine and a fallback. **[I]**
- **Approaches C and D are deferred / out of scope.** **[I]**
- The build order is **metadata → gate → Mode A → timeline → Mode B → sync → fallback → ads → validation**. **[I]**
- The blocking precondition is **authorised content with timing metadata**, not player engineering. **[U]** until a content partner is named.
