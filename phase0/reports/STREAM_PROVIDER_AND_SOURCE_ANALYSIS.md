# Stream Provider and Source Analysis — FlixVision v4.5.0r

**Report:** STREAM_PROVIDER_AND_SOURCE_ANALYSIS.md
**Target:** `flix.com.vision` 4.5.0r
**Date:** 2026-12-20
**Method:** Static analysis of the source-resolution layer (`LinksActivity`, `VideoSource`, `processors.english.*`, `extractors.*`, `helpers.*`, `api.*`) and DEX/string evidence.

> **Verification legend:** **[V]** verified; **[I]** inferred; **[U]** unverifiable; **[R]** redacted.

---

## 1. The unit of playback: `VideoSource`

`flix.com.vision.models.VideoSource` is the single model passed to the player. Verified fields: **[V]**

| Field | Meaning (from usage) |
|---|---|
| `label` | display label, e.g. `1080p - [FVSTREAM] - [DIRECT] - English` |
| `streamUrl` | the playable URL |
| `source` | provider id, e.g. `FVSTREAM` |
| `sizeStr`, `quality` | human size, numeric quality (360/480/720/1080/4000) |
| `isHindi`, `isHindiDirect` | Hindi audio flags |
| `isSplitted` | "split" stream flag (see §6) |
| `is_embed`, `is_stream_link_set` | embed vs direct |
| `external_link` | non-streamable external page |
| `headers`, `referer`, `mimeType` | request metadata |
| `originalFileName` | debrid file name (used for quality/language inference) |
| `language` | declared language |
| `streamable` | can be played in-app |
| `requireVLC`, `requireMXPlayer` | force external player |
| `isRealDebrid`, `isPremiumize`, `isAllDebrid`, `isTorbox`, `isOffCloud` | debrid source |
| `isStremioAddon` | Stremio add-on source |
| `isTorrentMagnet` | magnet/torrent source |
| `isPremiumSupported`, `isChecked`, `isFvDirectStream`, `rd_checked` | resolution state |
| `filename`, `type` | misc |

```
isSplitable() = streamUrl != null && isHindiDirect
```

**There is no field for a paired audio URL, no duration, no language-list, and no per-source timeline metadata.** This is the single most important gap for the fusion feature. **[V]**

## 2. Source scoring and ordering

`LinksActivity.getStreamScore(VideoSource)` computes an integer score; `VideoSource.compareTo` sorts by score then quality. Verified logic: **[V]**

```
score = 0
if (is_embed || label contains "embed")  score = -2_000_000_000
else if (!streamable)                     score = 0
else                                      score = 500_000_000

quality = parsed from label: 4k/2160 -> 4000, 1080 -> 1080, 720 -> 720,
          480 -> 480, 360 -> 360
score += quality

if (pref_show_hindi_dubbed_direct
    || label has none of {hindi, tamil, telugu, malayalam, kannada, bengali}) {
    if (label contains "english") score += 10_000

    priority = pref_direct_stream_priority (default 1)
    isDebridLabel   = label contains [real-debrid]/[alldebrid]/[premiumize]/[torbox]/[offcloud]/debrid
    isFvDirectLabel = label contains [fvstream]/[vidrift]/[flixer]
    isAddonLike     = isStremioAddon || label contains [addon] || (!isDebridLabel && !isFvDirectLabel)

    if ((priority==0 && isFvDirectLabel) ||
        (priority==1 && isAddonLike)    ||
        (priority==2 && isDebridLabel))  score += 100_000_000

    // provider-specific bonus
    [fvstream 6] -> 45M, [fvstream 3] -> 40M, [fvstream 5] -> 35M,
    [fvstream 4]/[fvstream4] -> 30M, [fvstream 2] -> 25M, [fvstream] -> 20M,
    [reelix] -> 18M, [vidrift] -> 15M, [flixer] -> 10M
}
else score = -1   // South-Asian-language labelled source when the
                 // hindi-dubbed-direct preference is off
```

Observations: **[V]** for the algorithm; **[I]** for interpretation.
- Scoring is **label-string driven**, not metadata driven. Quality labels for embeds are guessed (see §5).
- There is an explicit **English-preference bias** (`+10_000` for "english") and a **South-Asian-language demotion** (`-1`).
- `pref_show_hindi_dubbed_direct` is the switch that surfaces the Hindi-direct providers.

## 3. Source categories

| Category | How it reaches playback | Evidence |
|---|---|---|
| Embed | WebView (`WebPlayerActivity`) | `is_embed`, label `[EMBED]` |
| Direct stream | `BetterVideoPlayer` progressive/HLS/DASH | `isFvDirectStream`, FVSTREAM/vidrift/flixer |
| Debrid | resolve via Real-Debrid/AllDebrid/Premiumize/TorBox/OffCloud then play | `api.*` packages, `is*Debrid` flags |
| Torrent/magnet | add magnet to debrid, then play | `models.torrent.*`, `E4.a.addMagnetTorbox`, `addLinkOffcloud` |
| Stremio add-on | `StremioAddonManager` + `StremioSubtitleFetcher` | `isStremioAddon`, remote config `addons` |
| Hindi direct | `d5.*`, `c5.*` processors | `isHindiDirect` |
| Live TV / IPTV | `tv.*`, external player | M3U import, `ServerIPTV` |
| External player | VLC / MX Player / generic intent | `requireVLC`, `requireMXPlayer` |

## 4. Hosts and providers observed

From `strings.txt`, `urls.txt` and processor classes. **[V]** for presence; categorisation is **[I]**.

**Direct-stream / embed hosts:** `vidsrc.to`, `vidsrc.cc`, `vidsrc.pm`, `vidsrc.sh`, `vixsrc.to/api`, `vixcloud.cc`, `multiembed.mov`, `autoembed.co`, `doodstream.com`, `embed.vidrift.net`, `streamcool.pro`, `vidstream.pro`, `vsembed.ru`, `azm.to`, `closeload.top`, `play.xpass.top`, `rmz.cr`, `filemoon` (extractor), `mp4upload.com`, `streamtape.com`, `mixdrop.co`, `voe.sx`.

**Torrent indexers:** `solidtorrents.to`, `thepiratebay.party`, `torrentz2.nz`, `search.rlsbb.to`, `1337x`-style mirrors.

**South-Asian / Hindi providers:** `hindilinks4u.guru` (`d5.b`), `hindimoviestv.com` (`d5.d`), `watchmovierulz.ws`/`watchmovierulz.uno` (`d5.f`, pref `MovieRulzHindi_url`), `movies123.pk` (`d5.h`), `allmovieland.you`/`.to` (`c5.f`/`c5.l`, pref `pref_allmvland_hst`), `kissasiantv.to`, `cinejoy.pk`, `7movies.ws`, `ridomovies.tv`, `movy.sx`, `reelix.ac`, `cno.to`, `flixer.gd`, `solarmoviehd.ru`, `scene-rls.net`, `movies123.pk`.

**Metadata / companion APIs:** `api.themoviedb.org`, `image.tmdb.org`, `api.trakt.tv`, `api.simkl.com`, `api.mdblist.com`, `api.introdb.app`, `rest.opensubtitles.org`.

**Debrid services:** `real-debrid.com`, `alldebrid.com`, `premiumize.me`, `torbox`, `offcloud`.

**Other:** `api.ipify.org` (public IP), `api.qrserver.com` (QR), `link.flixvision.tv/terms`, Firebase `total-c8612`.

## 5. Processor layer

`flix.com.vision.processors.english` contains 44 single-letter classes plus `BaseProcessor` (`processors.english.m`). Verified behaviours of the base class: **[V]**

- `b(JsonObject)` picks the **largest** `mp4`/`mkv`/`avi` file from a debrid file list.
- `isEnglishlang` uses a helper language set (`helpers.h.w` = {"rus","hun"} + English variants) to guess whether a file is English.
- `setRDQtyLabelNew` derives a quality label from `originalFileName`.
- `addLink` dispatches by host and appends `- [EMBED]` / `- [HINDI]` markers.
- `checkLinkLabel` assigns a **random** quality (`nextInt(10)`) and a `[domain]`/`[HLS]` marker — i.e. embed quality labels are not measured.
- `getDomainName`, `getEvalScriptFromHTML` (extracts JavaScript eval'd stream URLs), magnet/unrestrict helpers.

**`helpers.h`** holds base64-obfuscated provider keys (`t.ly/nlELZ`, `y_name`, `r_id`, `wizard_name`, `stream_list`, `stream_id`, `stream_url`, `token`, `logo_url`, `referer`, `player_headers`, `user_agent`), flagged-content ID arrays, categories/networks (id 999 = Bollywood) and `filterFlaggedContent`. **[V]** for presence; the decoded values are provider configuration and are not reproduced here. **[R]**

**Extractors** (`extractors.*`, 46 classes): `BaseExtractor`, `VidsrcExtractor`, `VidsrcToExtractor`, `VixSrcExtractor`, `VixcloudExtractor`, `DoodExtractor(+Extended)`, `RabbitStreamExtractor`, `CloudnestraExtractor`, `CloseloadExtractor(+Extended)`, `FileMoonExtractor`, `GogoExtractor`. These scrape host pages (jsoup / regex / `eval` unpacking) to obtain a playable URL and optional subtitles. **[V]**

## 6. The "split" concept (closest existing analogue to fusion)

`Y4.c` is the split-stream handler. Verified: **[V]**

- `addLink(url, quality, referer)` builds a `VideoSource` labelled `"<quality>p - [FVSTREAM] - [DIRECT] - English"` with `streamable=true`, `isSplitted=true`, `quality=<n>`.
- `addLinkHindiSplit(url, quality, referer)` builds a `VideoSource` labelled `"<quality>p"` with `isHindi=true`, `isHindiDirect=true`, `isSplitted=true`, `streamUrl=url`, `referer=referer`.
- `process(VideoSource, referer)` fetches an M3U/playlist via Volley with a `Referer` header; on success the callback `U4.g.OnM3USuccess(ArrayList<VideoSource>)` is invoked.
- `LinksActivity.OnM3USuccess` shows a **single-choice quality dialog** of the returned labels; `SimpleVideoPlayer.OnM3USuccess` merges them into its source list.

**Interpretation [I]:** the app already distinguishes an English direct stream and a "Hindi split" stream and can enumerate quality variants of the latter. However, playback still uses a **single `streamUrl`** per `VideoSource`; there is **no code path that combines a video URL with a separate audio URL**. `MergingMediaSource` exists in the Media3 library but is not referenced by app code. **[V]** for the absence of a pairing path.

## 7. Debrid / torrent services

| Service | Integration | Evidence |
|---|---|---|
| Real-Debrid | OAuth login (`RealDebridLoginActivity`), `RealDebridCommon`, `E4.a.getLinkRealDebrid` | [V] |
| AllDebrid | API-key entry activity, `AllDebridCommon` (`https://api.alldebrid.com/v4/hosts?agent=flixvision`) | [V] |
| Premiumize | API-key entry, `PremiumizeCommon`, `App` reads `prem_apikey` | [V] |
| TorBox | API-key entry, `TorboxApi`, `L4.b.b` | [V] |
| OffCloud | API-key entry, `OffcloudApi`, `I4.b.b` | [V] |

No embedded credentials for any debrid service; keys are user-supplied and stored in SharedPreferences. **[V]**

## 8. Stremio add-ons

`helpers.StremioAddonManager` plus `models.StremioAddon`, `subtitles.StremioSubtitleFetcher`. Remote config supplies an `addons` array (`url`, `name`, `active`). The analysed config lists `HdHub` and `NoTorrent` manifests. **[V]**

## 9. Live TV / IPTV

`tv.*` (16 classes) implements M3U import (`M3UImportActivity`, `MyImportActivity`), channel lists, categories, favourites, search, and playback through `PlayerActivityLiveTV`/`PlayerActivityLiveExtended`/`PlayerActivityLiveExternal`. Playlists come from the remote config (`iptv_url`, `playlists[]`). **[V]**

## 10. Downloads

`services.FVDownloadService` + `services.DownloadUtil` + `services.b` (Media3 `DownloadManager`/`SimpleCache`). Quality choices `Original/1080p/720p/480p`. The downloads DB schema is Media3's `downloads_table` (`movie_id`, season/episode numbers, `stream_url` UNIQUE, source label, `movie_json`, status, progress, file_path). **[V]**

## 11. Relevance to the Smart Audio-Video Fusion Engine

| Need | Available today | Gap |
|---|---|---|
| Identify Hindi audio streams | `isHindi`/`isHindiDirect` flags, `d5.*`/`c5.*` providers, `pref_show_hindi_dubbed_direct` | flags are coarse; no language code, no channel/layout metadata |
| Identify 4K original-language video | quality parsing from label (4k/2160), `pref_direct_stream_priority`, provider labels | label-derived; no measured resolution |
| Associate an audio source with a video source | `isSplitted` concept + quality chooser | **no pairing model, no shared id** |
| Timing/offset information | subtitle cue offset only | no per-source offset, no duration, no ad markers |
| Ad handling | IntroDB intro/outro/recap segments | only intro/outro/recap; no mid-roll, no per-provider ad metadata |
| Render two sources at once | Media3 `MergingMediaSource` bundled but unused | no implementation |

**Bottom line:** the source layer is rich in providers and labels but poor in machine-usable metadata. A fusion feature must add (a) a pairing/association model, (b) metadata extraction (duration, language, layout, offset), and (c) a dual-source playback path. None of these exist today. **[V]** for current state; **[I]** for the gap analysis.
