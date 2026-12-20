# Source-Code Architecture Audit — FlixVision v4.5.0r

**Report:** SOURCE_CODE_ARCHITECTURE_AUDIT.md
**Target:** `flix.com.vision` 4.5.0r (versionCode 97)
**Date:** 2026-12-20
**Method:** Static analysis of the APK only. There is **no authoritative source repository** for this app (see `APK_SOURCE_COMPARISON.md`); "source" here means the decompiled/derived Java representation of the DEX bytecode in `phase0/analysis/src/`, plus DEX-level class/string evidence.

> **Verification legend:** **[V]** verified in APK; **[I]** inferred; **[U]** unverifiable; **[R]** redacted. Decompiled identifiers (field names, local variable names, some class names) are R8-renamed and are reported as they appear.

---

## 1. Availability of source

| Source | Status | Status code |
|---|---|---|
| `siddharth7435/Cinema` (workspace remote) | README only, single commit, no app source | [V] |
| `tf237/fv26` | README + APK release assets only, no source tree | [V] |
| `tf237/fv` | README + `cg.json` remote-config asset only | [V] |
| `fvision8/fv1` | referenced by the app for `adult.json`, not a source repo | [V] |
| GitHub repo search "FlixVision" | third-party RE/patch forks only | [V] |

**Conclusion:** all architecture statements below are derived from the shipped binary. They are accurate to the binary but may differ from whatever private source produced it. **[V]**

## 2. Codebase shape

- **21,066** classes total across 3 DEX files; **641** app-owned classes (`Lflix.com.vision.*`). **[V]**
- R8 **full mode** (`compilation-mode: "release"`, `has-checksums: false`, R8 9.0.32). Library packages are preserved; app packages are renamed. **[V]**
- App package distribution (641 classes): **[V]**

| Package | Classes | Role |
|---|---|---|
| `flix.com.vision.activities` | 312 | UI layer (mobile + TV/leanback + player + adult) |
| `flix.com.vision.models` | 71 | DTOs / view models |
| `flix.com.vision.extractors` | 46 | host-specific stream extractors |
| `flix.com.vision.processors.english` | 44 | obfuscated source processors (`A`–`Z`, `a`–`z`) + `BaseProcessor` |
| `flix.com.vision.helpers` | 28 | utilities, constants, external-player launchers, Stremio add-on manager |
| `flix.com.vision.subtitles` | 28 | subtitle providers and download UIs |
| `flix.com.vision.materialsearchview` | 22 | vendored search UI library |
| `flix.com.vision.api` | 17 | Retrofit/Volley service interfaces + debrid/tmdb/trakt/simkl/mdblist/introdb clients |
| `flix.com.vision.tv` | 16 | live-TV / IPTV |
| `flix.com.vision.dialog` | 12 | dialogs |
| `flix.com.vision.bvp` | 10 | `BetterVideoPlayer`, `BetterVideoPlayer2`, `CaptionsView`, touch listener |
| `flix.com.vision.services` | 5 | `FVDownloadService`, `DownloadUtil`, obfuscated helpers |
| `flix.com.vision.utils`, `cast`, `ui`, `adapters`, `customviews`, `events`, `sync` | 3–1 each | misc |
| root | `App`, `R`, `R$*`, `a` | application class + resources |

## 3. Application entry point and lifecycle

`flix.com.vision.App` (`analysis/src/flix_com_vision_App.java`, 792 lines) is the `android.app.Application` subclass. Verified behaviours: **[V]**

- Holds a process-wide `SharedPreferences s` opened on the `"flix.com.vision"` file; this is the app's primary local store.
- `getInstance()` exposes the singleton.
- Builds an OkHttp client with a **100 MB** `okhttp3.Cache` and `retryOnConnectionFailure(true)` (~line 346).
- Exposes a Volley `RequestQueue` (`getRequestQueue()`) used for fire-and-forget calls (e.g. AllDebrid host refresh, Premiumize list).
- `initTech(Activity)` (~line 564) initialises the HopMon SDK with publisher id `flixview3`, seed servers, a privacy-policy URL and `withBandwidthOptReporting()`.
- `parseRemoteConfig(JsonObject)` (~line 639) applies the remote config to SharedPreferences: `anime_domain`, `pref_ml_host`, `pref_allmvland_hst`, `MovieRulzHindi_url`, `autoembed_url`, `adult_z_url`, `iptv_url`, `pref_show_ads=0`, `show_unity_ads=0`, `pref_show_ads_delay`, `pref_load_logos`, `remote_sync_enabled`, `framex_*`, etc.
- Schedules a periodic WorkManager job `FlixVisionDbSync` every 30 minutes (`flix.com.vision.sync.SyncWorker`, network-constrained).
- Loads the `hosts` string-array into a static list `App.M`.
- Reads debrid/torbox/offcloud API keys from SharedPreferences (`prem_apikey`, `all_debrid_apikey`, `torbox_apikey`, `offcloud_apikey`) and refreshes the Real-Debrid token.
- `parseRemoteConfig` also downloads/reads `adult.json` (bundled asset fallback, remote URL override).

**Remote configuration:** the app fetches `https://github.com/tf237/fv/releases/download/cf/cg.json` (found in the resource string pool and corroborated by the `tf237/fv` release asset). The v4.5.1r config retrieved during this investigation is stored at `phase0/external/cg.json`. **[V]** for URL and config contents; the config is server-controlled and may change. **[U]** for the server-side rollout logic.

## 4. Layering

The codebase is a **flat, activity-centric architecture** rather than a clean MVVM/clean-architecture stack. There is no app-owned Room database, no app-owned DataStore, and no app code referencing Koin (Koin, Room and DataStore classes are bundled transitively but unused by `flix.com.vision.*`). **[V]**

Observed layers:

```
UI (activities, 312 classes; mobile + leanback + player + adult)
  │  direct calls, static helpers, EventBus
  ▼
Domain / source-resolution (processors.english.*, extractors.*, helpers.*)
  │  Retrofit/OkHttp/Volley, jsoup HTML scraping
  ▼
Data (models.*, api.*, Firebase, Media3 offline DB, SharedPreferences)
```

- **Persistence:** `SharedPreferences` for settings/state; Media3 `DownloadManager`/`DefaultDownloadIndex` (`downloads_table`) for downloads; Firebase Realtime Database for cloud sync of history/watchlist/watched/collection; Room/DataStore present but unused. **[V]**
- **Networking:** Retrofit + OkHttp (API clients), Volley `RequestQueue` (bulk/fire-and-forget), loopj (AsyncHttpClient), direct `OkHttpClient` calls with custom `Referer`/`User-Agent` headers. **[V]**
- **DI:** none used; services are constructed inline or via static singletons. **[V]**
- **Eventing:** `org.greenrobot.eventbus.EventBus` is used across player and link activities (`PlayerEvent`, `SubEvent`, `SubtitleEvent`, `EpisodeEvent`, `SystemEvent`). **[V]**
- **Concurrency:** RxJava2 `Observable` for API calls; WorkManager for sync; `Handler`/threads for polling. **[V]**

## 5. Feature modules

| Module | Key classes | Notes |
|---|---|---|
| Movie/series browsing | `MainActivity`, `ModernMainActivity`, `MovieDetailActivity`, `SeriesDetailActivity`, leanback variants | TMDB-backed metadata |
| Links / source selection | `activities.LinksActivity` (1,771 lines) | scores and sorts `VideoSource`s; builds the source list |
| Playback | `bvp.BetterVideoPlayer`, `activities.player.SimpleVideoPlayer`, `WebPlayerActivity`, `AdultVideoPlayerActivity` | see `PLAYBACK_ENGINE_DEEP_ANALYSIS.md` |
| Live TV / IPTV | `tv.*`, `activities.player.PlayerActivityLiveTV` | M3U import, external player |
| Subtitles | `subtitles.OpenSubtitles`, `subtitles.StremioSubtitleFetcher`, `SubDownload*`, `SubtitlesWebViewActivity` | SRT/VTT |
| Downloads | `services.FVDownloadService`, `services.DownloadUtil` | Media3 offline |
| Sync | `sync.SyncWorker`, `ui.auth.*`, `TraktActivity`, `SimklActivity`, `MdbListActivity` | Firebase + Trakt/Simkl/MDBList |
| Adult section | `activities.adult.*`, `models.adult.*`, `f5.n` | PIN-gated |
| Cast | `cast.CastOptionsProvider`, `ExpandedControlsActivity` | Google Cast |
| Search | `materialsearchview.*` (vendored), `ModernSearchActivity` | |

## 6. Obfuscation and code-quality observations

- `processors.english` uses 44 single-letter classes (`A`–`Z`, `a`–`z`) plus `BaseProcessor`; `helpers` has 20 single-letter classes. This is deliberate flattening, not a decompiler artifact. **[V]**
- Multiple parallel UI generations coexist: mobile (`MainActivity`, `ModernMainActivity`, `MovieDetailActivity`), leanback (`MainActivityLeanback`, `MovieDetailActivityLeanBack`, `SeriesDetailActivityLeanBack`), and legacy TV (`tv.*`, `PlayerActivityLiveExtended`). **[V]**
- Two playback stacks coexist: `bvp.BetterVideoPlayer` (Media3/ExoPlayer) and `bvp.BetterVideoPlayer2` (legacy `android.media.MediaPlayer`). **[V]**
- `bvp.subtitle.CaptionsView` (Media3 path) and `CaptionsView2` (legacy path) both exist. **[V]**
- Ad code paths (`requestAndDisplayAd`) are present but inert; see `APK_COMPLETE_ANALYSIS.md` §8.2. **[V]**
- Several dead/legacy entry points remain (`v3.5.0`, `version 1.2.34`, `PlayerActivityLiveExtended`, `GIFActivity`, `DonationActvity`). **[V]** (strings) / **[I]** (dead code).

## 7. Architecture observations relevant to a fusion engine

1. **Single-player design.** All playback funnels through `SimpleVideoPlayer`/`BetterVideoPlayer` with one `VideoSource` at a time. There is no notion of a secondary audio track, no dual-source playback, and no timeline composition. **[V]**
2. **No media-processing layer.** No `MediaExtractor`/`MediaMuxer`/custom codec usage, no audio analysis, no fingerprinting. The only media APIs used are playback (Media3) and offline download. **[V]**
3. **Source model is a flat list of alternatives**, not a graph. `VideoSource` carries `isHindi`, `isHindiDirect`, `isSplitted`, `language`, `headers`, `mimeType`, debrid flags. Fusion would need a new model that pairs a video source with an audio source. **[V]** for the current model; **[I]** for the implication.
4. **Audio-track switching exists but only for tracks inside the same media.** `getAvailableAudioTracks()` enumerates `Tracks.Group` languages/codecs of the *current* media; `setAudioTrack()` applies a `TrackSelectionOverride`. There is no cross-file audio track. **[V]**
5. **Subtitle timing is adjustable** via `CaptionsView.setOffSet`/`getOffset`, applied as an offset in milliseconds to cue times. This is the closest existing analogue to a timeline offset mechanism. **[V]**
6. **No ads are actually shown** in this build, so the "handle ads" requirement currently reduces to handling source-level pre/mid-roll breaks and differing content durations rather than a live ad SDK. **[V]** for code; **[U]** for future builds.
7. **Heavy flat activity coupling** means a fusion feature would be best added as an isolated component (new model + new player path) rather than by modifying `LinksActivity`/`SimpleVideoPlayer` control flow. **[I]**

## 8. Evidence index

| Evidence | Path |
|---|---|
| App class | `phase0/analysis/src/flix_com_vision_App.java` |
| Links/source scoring | `phase0/analysis/src/flix_com_vision_activities_LinksActivity.java` |
| Player | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java`, `..._activities_player_SimpleVideoPlayer.java` |
| Models | `phase0/analysis/src/flix_com_vision_models_VideoSource.java` |
| Helpers/constants | `phase0/analysis/src/helpers_h.java`, `helpers_q.java` |
| API clients | `phase0/analysis/src/flix_com_vision_api_*.java`, `E4_a.java`, `E4_o.java` |
| Full app class list | `phase0/analysis/app_classes.txt` |
| Remote config | `phase0/external/cg.json` |

## 9. Summary

FlixVision is a large, flat, activity-centric Android TV/mobile streaming client (641 app classes, 21k total) built on Media3 1.9.2, TMDB metadata, a large scraped-stream extractor layer, debrid/torrent services, Stremio add-ons, and Firebase sync. It has **no** media-processing, audio-analysis, or multi-source playback capability today, and it ships a proxy/tunnel SDK stack unrelated to playback. Persistence is SharedPreferences + Media3 offline DB + Firebase. The architecture is workable as a host for a new fusion component, but the fusion feature must be additive and isolated.
