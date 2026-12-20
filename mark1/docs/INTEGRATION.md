# Mark I — Integration Notes (existing FlixVision player)

Target: `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java`
(decompiled from FlixVision 4.5.0r; the only evidence path — no upstream
source exists). This file records the verified integration points. The actual
edits are made in the real project once it is available; nothing here has been
compiled or run.

## 1. Existing Mode A path (verified)

```
BetterVideoPlayer.getAvailableAudioTracks() -> ArrayList<M4.n>
  M4.n { int a; /* group */ int b; /* track */ String c; /* label */ boolean d; /* selected */ }
  from Tracks.getGroups(), filtered to type == 1 (audio)
  label = (language == null ? "Unknown" : language.toUpperCase()) + " (" + codec + ")"

BetterVideoPlayer.setAudioTrack(M4.n)
  setOverrideForType(new TrackSelectionOverride(groups.get(n.a).getMediaTrackGroup(), n.b))
```

The label is **language code + codec**, not provider text — so the existing
label is already safe for language display. What it lacks is: filtering by
language, remembering the original track, and a fallback path.

`getTracks()` handles only text (`type == 3`), so subtitle handling is separate.

## 2. Minimal Mode A change

Add a wrapper that reuses `getAvailableAudioTracks()` and `setAudioTrack()`:

```java
// Mark I Mode A: select by real language tag, keep the original restorable.
List<M4.n> tracks = player.getAvailableAudioTracks();
M4.n original = null;
for (M4.n t : tracks) if (t.d) { original = t; break; }

M4.n hindi = null;
for (M4.n t : tracks) {
    if (t.c != null && isHindiTag(t.c)) { hindi = t; break; }
}
if (hindi == null) { /* keep original, show "no Hindi track" */ }
else {
    player.setAudioTrack(hindi);
    // user can still switch back with the existing audio button
}
```

`isHindiTag` must accept `hi` and BCP-47 variants (`hi-IN`, `hi_Deva`,
`HI-in`) and must not match on words like "Hindi" in a provider label. The
Android module's `ModeATrackSelector` already does this against
`Format.language` (the real tag), which is better than parsing the label —
prefer it when the Android layer is wired in.

## 3. Mode B hook

`BetterVideoPlayer.prepare()` builds the source through `f(Uri, Map)` and
`setSource(Uri)` / `setSource(Uri, Map)` reset the offset. To fuse, replace the
single `MediaSource` with a `MergingMediaSource` **before** `prepare()`:

```
videoSource = factory.createMediaSource(MediaItem.fromUri(videoUri))
audioSource = factory.createMediaSource(MediaItem.fromUri(audioUri))
merged      = new MergingMediaSource(true /*adjustPeriodTimeOffsets*/,
                                      true /*clipDurations*/,
                                      videoSource, audioSource)
exoPlayer.setMediaSource(merged)
```

Rules observed:

- only when the gate returned T1/T2 with a report built from real metadata;
- `clipDurations = true` means the merged duration is the **shortest** child —
  the UI must not claim the full video runtime when audio is shorter;
- do not attempt `SilenceMediaSource` padding in Mark I;
- on any exception from the merge, discard it and re-prepare the original
  single source, then show `userMessage`.

## 4. Headers / DRM / caching

`BetterVideoPlayer` already stores headers in field `P` and passes them via
`f(Uri, Map)`; the cache path is `CacheDataSource` over `services.b.getCache`.
Mode B must reuse the same `MediaSource.Factory` the player uses so headers,
cache and DRM handling stay consistent. Mode B must refuse a pair where either
side has DRM (gate → T4); no DRM circumvention is implemented or intended.

## 5. Ads

No ad stripping, bypassing or alteration is implemented. If a pair's timeline
includes inserted segments, the gate requires an authoritative marker
(`authoritative = true`) or a verified provider segment list; otherwise the
pair is T4. Unknown segments are treated as content, never removed. The
existing `requestAndDisplayAd()` is an empty no-op in this build and is left
alone.

## 6. Security

Unrelated to fusion but recorded: `BetterVideoPlayer` installs a trust-all
`TrustManager` and an always-true `HostnameVerifier` below SDK 28, and the app
sets `usesCleartextTraffic="true"`. These are pre-existing liabilities and are
**not** introduced by Mark I; they are out of scope for this milestone and are
listed in [SECURITY_NOTES.md](SECURITY_NOTES.md).

## 7. What is intentionally not done

- no custom `MediaSource` / `MediaPeriod` (deferred: simple approach first);
- no on-device transcode;
- no active drift correction loop (policy defined only);
- no provider endpoint discovery, scraping or URL invention;
- no UI redesign (postponed by the user until this milestone is approved).
