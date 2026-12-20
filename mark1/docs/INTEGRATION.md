# Mark I — Integration Notes (existing FlixVision player)

Target: `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java`
(decompiled from FlixVision 4.5.0r; the only evidence path — **no upstream
source project exists**, see
[MARK1.1_SOURCE_LOCATOR_REPORT.md](MARK1.1_SOURCE_LOCATOR_REPORT.md)).

These are the verified integration points and the concrete call sites. Nothing
here has been compiled or run against the real app.

## 1. Existing Mode A path (verified in the binary)

```
BetterVideoPlayer.getAvailableAudioTracks() -> ArrayList<M4.n>
  M4.n { int a; /* group */ int b; /* track */ String c; /* label */ boolean d; /* selected */ }
  from Tracks.getGroups(), filtered to type == 1 (audio)
  label = (language == null ? "Unknown" : language.toUpperCase()) + " (" + codec + ")"

BetterVideoPlayer.setAudioTrack(M4.n)
  setOverrideForType(new TrackSelectionOverride(groups.get(n.a).getMediaTrackGroup(), n.b))
```

The label is language code + codec, not provider text. What is missing:
language-based filtering, original-track memory, and a fallback path.

## 2. Mode A — minimal change

Reuse the existing API; the new `ModeATrackSelector` already does this against
`Format.language` (the real tag):

```java
List<M4.n> tracks = player.getAvailableAudioTracks();
M4.n original = null;
for (M4.n t : tracks) if (t.d) { original = t; break; }   // remember

M4.n hindi = null;
for (M4.n t : tracks) {
    // match the language tag only: hi, hi-IN, hi_Deva, hin
    if (t.c != null && isHindiTag(t.c)) { hindi = t; break; }
}
if (hindi == null) { /* keep original; show "no Hindi track" */ }
else player.setAudioTrack(hindi);   // existing call, unchanged
```

`isHindiTag` must accept `hi` and BCP-47 variants and must **not** match the word
"Hindi" in a provider label. Prefer `ModeATrackSelector` (Android module), which
reads `Format.language` directly.

A `TrackSelectionOverride` persists across seek/pause/resume, so no re-apply is
needed after a seek.

## 3. Mode B — source factory (headers, cache, DRM)

Build **one** factory from the app's existing components and use it for both
sources:

```kotlin
val factory = FusionSourceFactoryBuilder.build(
    context       = context,
    headers       = headers,                 // Referer / Authorization
    cache         = services.b.getCache(),   // the app's existing SimpleCache
    drmSessionManager = drmSessionManager,   // the app's existing DRM manager
    userAgent     = "FlixVision"
)
```

`FusionSourceFactoryBuilder` mirrors `BetterVideoPlayer`'s own chain
(`DefaultHttpDataSource` → `DefaultDataSource` → `CacheDataSource` →
`DefaultMediaSourceFactory`), so network, cache and DRM behaviour is unchanged;
the only addition is request headers on the HTTP source.

## 4. Mode B — session

```kotlin
val session = HindiAudioSession(
    player      = player,          // the ExoPlayer inside BetterVideoPlayer
    videoFactory = factory,
    audioFactory = factory,
    analyzer     = AndroidMediaMetadataAnalyzer(context, factory, factory)
)

session.rememberOriginal()         // captures item, position, selected track
val ok = session.tryModeB(videoSource, audioSource, edition, headers)
if (!ok) {
    // session already restored the original MediaItem at the saved position,
    // prepared it and restored playWhenReady. Show session.userMessage.
}
// session.status == MODE_B only after both sources were analysed, the gate
// approved, and MergingMediaSource was built without throwing.
// session.mergedDurationUs is min(video, audio) — never present the longer one.
```

`tryModeB` uses `MergingMediaSource(adjustPeriodTimeOffsets = true,
clipDurations = true)`. It refuses, and falls back, for: differing editions,
DRM on either side, a non-Hindi or untagged audio track, a runtime difference
above 2% without a segment map, any non-zero initial offset, and any pair whose
required correction is not one playback can apply (resample, segment map,
unverified codec).

## 5. Fallback

`restoreOriginalPlayback()` re-sets the **original `MediaItem`** at the saved
position, calls `prepare()` and restores `playWhenReady`. It is invoked on every
failure path. `Status.MODE_B_FAILED` / `MODE_A_FAILED` always carry a non-blank
`userMessage`; `isVerifiedHindiPlayback()` is true only for `MODE_A`/`MODE_B`.

## 6. Ads / DRM

No ad stripping, bypassing or alteration. A pair needing an authoritative
segment map is refused rather than merged. DRM-protected sources are refused. The
existing `requestAndDisplayAd()` no-op is untouched.

## 7. Pre-existing security liabilities (not introduced, not fixed)

`BetterVideoPlayer` installs a trust-all `TrustManager` and an always-true
`HostnameVerifier` below SDK 28; the app sets `usesCleartextTraffic="true"`; the
HopMon/AltPop proxy SDKs are bundled. See
[SECURITY_NOTES.md](SECURITY_NOTES.md). **Mark I.1 does not change any of these.**

## 8. Deliberately not done

- no custom `MediaSource`/`MediaPeriod` — everything it cannot do is rejected;
- no on-device transcode;
- no active drift-correction loop (policy defined only);
- no provider endpoint discovery, scraping or URL invention;
- no UI redesign;
- no reconstruction of the 641 obfuscated app classes.
