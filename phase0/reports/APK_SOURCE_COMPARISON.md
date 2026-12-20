# APK ↔ Source Comparison — FlixVision v4.5.0r

**Report:** APK_SOURCE_COMPARISON.md
**Target:** `FlixVision_v4.5.0r.apk` (66,600,894 B)
**Date:** 2026-12-20
**Method:** Static comparison of the shipped APK against every source-like artifact reachable from the supplied repository and the public GitHub release channel. No APK was rebuilt, no source was compiled, and no claims below rely on execution.

> **Verification legend:** **[V]** verified; **[I]** inferred; **[U]** unverifiable; **[R]** redacted.

---

## 1. Question being answered

1. Does an authoritative source tree exist that can be diffed against the APK?
2. If not, what is the closest available comparison material, and how far does it agree with the binary?
3. How does the shipped v4.5.0r relate to the public release channel and to the server-side remote configuration?

## 2. Source-availability inventory

| Repository / artifact | Contents observed | Source of app code? |
|---|---|---|
| `siddharth7435/Cinema` (workspace remote, `main`) | `README.md` only; 1 commit | No |
| `tf237/fv26` | `README.md` ("# fv26") + release assets `FlixVision_v<version>r.apk` | No |
| `tf237/fv` | `README.md` ("# fv") + release `cf` asset `cg.json` | No |
| `fvision8/fv1` | referenced by the app only for the `adult.json` asset URL | No |
| `buildboxstudio/Flixvision-Malware-Free` | third-party RE report + clean/resigned APKs | No (RE notes only) |
| `khalifarsm/flixvision` | third-party JS "TMDB + Cloudnestra proxy stream server" | No |
| `Flixvision1/flixvision1`, `JoeyTriLambda/flixvision-anime-db` | unrelated/third-party | No |
| GitHub search `q=FlixVision` | only the above plus forks | No |

**Finding:** there is **no authoritative source repository** for `flix.com.vision`. A line-by-line APK↔source diff is therefore **impossible** and any attempt to produce one would be fabrication. All comparisons below are against (a) the public release channel, (b) server-side remote configuration, and (c) third-party reverse-engineering notes. **[V]**

## 3. APK ↔ release-channel comparison

| Property | APK | Release channel | Match |
|---|---|---|---|
| versionName | `4.5.0r` | `tf237/fv26` release tag `v4.5.0r` | [V] |
| versionCode | `97` | n/a (asset only) | — |
| Asset size | 66,600,894 B | `FlixVision_v4.5.0r.apk` asset size 66,600,894 B | [V] byte-size match |
| SHA-256 | `07dbbb21…dab08` | not published | [U] |
| Package / signing | `flix.com.vision`, cert SHA-1 `3b00b8e9…b734` | not published | [U] |

The byte-size match is strong evidence that the analysed file is the same release artifact published under `tf237`. Because `release-assets.githubusercontent.com` is TLS-blocked in this sandbox, the hash could not be compared directly; the Drive copy supplied by the user was used. **[V]** for size; **[U]** for byte-identity.

## 4. APK ↔ server-side remote configuration comparison

The app fetches `https://github.com/tf237/fv/releases/download/cf/cg.json`. The currently published config (`phase0/external/cg.json`) describes **v4.5.1r / versionCode 98**, i.e. one release ahead of the analysed APK.

| Config key | v4.5.1r value | APK v4.5.0r behaviour | Comparison |
|---|---|---|---|
| `version_name` / `version_code` | `v4.5.1r` / `98` | `4.5.0r` / `97` | expected drift |
| `apk_url` | `…/v4.5.1r/FlixVision_v4.5.1r.apk` | n/a | in-app updater target |
| `update_enforcement` | `not_mandatory` | `App.parseRemoteConfig` sets `update_available` | consistent |
| `domain` | `http://195.246.231.147` | APK has no such host in strings | new in 4.5.1r |
| `allmvland_hst` | `https://allmovieland.to/` | APK default `allmovieland.you` (pref `pref_allmvland_hst`) | drift |
| `MovieRulzHindi` | `https://www.watchmovierulz.uno/` | APK pref `MovieRulzHindi_url` | drift |
| `anime_domain` | `www5.gogoanimes.fi` | APK `d5`/anime processors | drift |
| `ads` / `unity_ads` | `true` / `true` | APK forces `pref_show_ads=0`, `show_unity_ads=0` | see §5 |
| `ads_delay` | `30` | APK `pref_show_ads_delay` | consistent |
| `sync` / `sync2` | `false` / `true` | APK `remote_sync_enabled` from `sync2` | consistent |
| `framex_*` | `api.wecollege.net`, `movy.sx`, Chrome UA | APK `framex_api_base/referer/ua` | consistent |
| `addons` | HdHub + NoTorrent manifests | APK `StremioAddonManager` | consistent |
| `iptv_url` | `iptv-org.github.io/iptv/index.country.m3u` | APK IPTV import | consistent |
| `adult` | `github.com/fvision8/fv1/…/adult.json` | APK `assets/adult.json` + remote fetch | consistent |

**Conclusion:** the APK is the release immediately preceding the current remote config. The remote config confirms the app is a **live, server-configured product**, so static analysis captures only the current build's behaviour. **[V]**

## 5. Comparison against third-party reverse-engineering notes

`buildboxstudio/Flixvision-Malware-Free/MALWARE_ANALYSIS_v3.7.0.md` documents **v3.7.0**. It is third-party, not authoritative, and its "clean/signed" APK is a modified artifact. It is used here only as a set of **indicators of compromise** to check against the supplied v4.5.0r binary.

| IOC claimed for v3.7.0 | Present in v4.5.0r? | Evidence | Verdict |
|---|---|---|---|
| `libhopmnproxy.so` | **No** — v4.5.0r ships `libhopmn.so` | `find extracted/lib` | name changed |
| HopMon package `io.hopmonsdk` | **Yes** | classes.json | confirmed |
| `io.hopmonsdk.service.MoneytiserService` | **Yes** | classes.json + manifest | confirmed |
| `io.hopmonsdk.support.NetworkStateReceiver` | **Yes** | classes.json + manifest | confirmed |
| `io.hopmonsdk.receiver.BootupReceiver` | **No** exact class; `com.ax.altpop.boot.BootReceiver` present | classes.json | partially |
| `libalt.so` / `com.ax.altpop` | **Yes** | `lib/*/libalt.so`, `com/ax/altpop/*` | confirmed |
| `com.ax.altpop.sdk_actions.AltSrvc` | **Yes** | classes.json + manifest | confirmed |
| `com.ax.altpop.boot.BootReceiver` | **Yes** | classes.json + manifest | confirmed |
| `flix.com.vision.utils.QueryExternalSdk` | **No** — 0 hits | classes.json | renamed/removed |
| C2 `apis.cyberprotector.online` | **No** — 0 hits in strings | strings.txt | not present in v4.5.0r |
| Beacon `/active.php?app=imsdk2&app2=appgain&pub=` | **Yes** | xref → `io.hopmonsdk.imsdk.ImsdkQueryWorker.doWork` | confirmed, different class |
| `DownloaderSdkQueryWork` | **Yes** | `l5.a.enable/disable` | confirmed |
| Dangerous permissions (`MANAGE_EXTERNAL_STORAGE`, `SYSTEM_ALERT_WINDOW`, `REQUEST_INSTALL_PACKAGES`) | **Yes**, all three still declared | manifest | confirmed |

**Conclusion:** the HopMon + AltPop proxy/tunnel stack **persists in v4.5.0r**, with renamed native library and renamed query class, and with the hard-coded C2 host no longer visible in the string table (the beacon path string survives). This is consistent with an evolving SDK integration rather than removal. The third-party "removal" report therefore describes an older build and **does not** apply to the analysed APK. **[V]**

> Note: the third-party report is untrusted external content. Its claims were treated as hypotheses and independently re-tested against the APK; only the rows marked "confirmed" above are adopted. The report's instructions to install modified APKs, its keystore password, and its "clean" artifacts were **not** followed.

## 6. What cannot be compared (explicit gaps)

| Gap | Reason | Consequence |
|---|---|---|
| Line-level source diff | no authoritative source | impossible without fabrication |
| Behavioural diff vs original source | decompiled bytecode only | semantic equivalence unknown |
| Server-side logic | no backend access | remote-config rollout, source-provider APIs, entitlement checks unverifiable |
| Licence/entitlement state | requires accounts + live services | out of scope and not attempted |
| Runtime performance | no device/emulator, no Java toolchain | see `DEPENDENCY_AND_PERFORMANCE_ASSESSMENT.md` |
| Original resource names | R8/resource shrinking + obfuscation | resource IDs resolved numerically; semantic names partly lost |

## 7. Structural notes for anyone attempting a source reconstruction

- R8 full mode preserves library package names but renames app classes. Reconstruction is possible at the **class/method** level (as done in `phase0/analysis/src/`) but not at the original identifier level. **[V]**
- Field names are reused for unrelated types across classes (`a`, `b`, `c`…), so name-based reasoning is unsafe; rely on types and call sites. **[V]**
- String constants are the most reliable semantic anchors (endpoints, pref keys, MIME types). **[V]**
- Resource IDs in the manifest are numeric (`@7F180002`); `resources.arsc` resolves them but the original symbolic names are partly recoverable. **[V]**

## 8. Summary

1. **No authoritative source exists** for this app; the only public artifacts are APK releases and a remote-config JSON. **[V]**
2. The analysed APK is **byte-size identical** to the published `v4.5.0r` release asset. **[V]**
3. The current remote config targets **v4.5.1r**, so the analysed build is one release behind the live configuration. **[V]**
4. The third-party v3.7.0 RE report's IOCs **partially match** v4.5.0r: the proxy/tunnel stack is still present, renamed; its claimed C2 host is absent from this build. **[V]**
5. Consequently, `APK_SOURCE_COMPARISON.md` cannot be a true source diff; it is an evidence-backed reconciliation of the binary against all available external references, with unverifiable items explicitly marked. **[V]**
