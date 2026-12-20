# APK Complete Analysis — FlixVision v4.5.0r

**Report:** APK_COMPLETE_ANALYSIS.md
**Target artifact:** `google_drive/FlixVision_v4.5.0r.apk`
**Analysis date:** 2026-12-20
**Analyst:** Arena Agent Mode (static analysis, no execution)
**Method:** Static analysis only. APK unpacked, `AndroidManifest.xml` decoded with Androguard 4.1.4, DEX class/string enumeration, targeted decompilation with a custom Androguard DAD harness, ELF inspection of native libraries with pyelftools. The APK was **not** installed or run.

> **Verification legend used across all Phase 0 reports**
> - **[V]** Verified — directly observed in the APK (decoded manifest, DEX class/string evidence, decompiled bytecode, ELF symbols/strings).
> - **[I]** Inferred — reasoned from code structure/naming/convention; not directly observed.
> - **[U]** Unverifiable — cannot be determined from the supplied artifact (e.g. server-side behaviour, licence/entitlement state).
> - **[R]** Redacted — a credential or key value deliberately withheld.

---

## 1. Artifact identity

| Property | Value | Status |
|---|---|---|
| File | `FlixVision_v4.5.0r.apk` | [V] |
| Size | 66,600,894 bytes (63.5 MiB) | [V] |
| MD5 | `f1bf8b2858e5e398bbda5d80a8aa17f5` | [V] |
| SHA-256 | `07dbbb21118419f66d91920610e1ab63fd58380cd84ae32d703db1673b1dab08` | [V] |
| Package name | `flix.com.vision` | [V] |
| versionName | `4.5.0r` | [V] |
| versionCode | `97` | [V] |
| App label | `FLIX VISION` | [V] |
| minSdk / targetSdk / compileSdk | 23 / 34 / 36 | [V] |
| App class | `flix.com.vision.App` | [V] |
| Launcher activity | `flix.com.vision.activities.SplashScreenActivity` | [V] |

The versionName `4.5.0r` and versionCode `97` match the remote-update metadata described in `SOURCE_CODE_ARCHITECTURE_AUDIT.md` (see §Remote configuration) and the public release channel `tf237/fv26` (v4.5.0r asset byte-size equals this file). **[V]** for the byte-size match; the release channel's provenance is third-party and is treated as corroboration, not as the original source.

## 2. Packaging and signing

| Property | Value | Status |
|---|---|---|
| Signature schemes | v1 (JAR) + v2 (APK Signature Scheme) present; **no v3** block observed | [V] |
| Signing certificate SHA-1 | `3b00b8e912938794355b472353d35c12b774b734` | [V] |
| DEX files | `classes.dex` 8,577,188 B; `classes2.dex` 9,393,444 B; `classes3.dex` 1,264,564 B | [V] |
| Class count (all DEX) | 21,066 classes | [V] |
| App-owned classes | 641 | [V] |
| Native ABIs | `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64` (4 ABIs) | [V] |
| `extractNativeLibs` | `true` | [V] |
| R8 metadata | `~~R8{"backend":"cf","compilation-mode":"release","has-checksums":false,...,"version":"9.0.32"}` | [V] |
| Zip entries | 2,900 | [V] |

**Obfuscation:** The application is R8-processed in full mode with checksums disabled. Library and framework packages are largely intact (AndroidX, Media3, Firebase, Gson, OkHttp), while the app's own `flix.com.vision.*` and several helper packages (`E4.*`, `M4.*`, `d5.*`, `c5.*`, `helpers.*`, `processors.english.*`) are renamed to short identifiers. **[V]**

**Signature note:** The absence of an APK Signature Scheme v3 block on an app targeting SDK 34 is unusual; v3 is normally added for apps targeting Android 11+ where the signer key supports it. This is recorded as an observation, not a defect claim. **[V]** (observation) / **[I]** (interpretation).

## 3. Manifest and components

Decoded manifest: `phase0/analysis_manifest.txt` (287 lines). Component inventory: `phase0/analysis/components.txt`.

| Component type | Count | Status |
|---|---|---|
| Activities | 91 | [V] |
| Services | 14 | [V] |
| Receivers | 14 | [V] |
| Content providers | 5 | [V] |
| Declared permissions | 22 (21 `uses-permission` + 1 custom `permission`) | [V] |

### 3.1 Notable permissions [V]

- Storage: `READ_EXTERNAL_STORAGE`, `WRITE_EXTERNAL_STORAGE`, `MANAGE_EXTERNAL_STORAGE`
- Install: `REQUEST_INSTALL_PACKAGES`
- Overlay: `SYSTEM_ALERT_WINDOW`
- Boot: `RECEIVE_BOOT_COMPLETED`
- Foreground service types: `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_DATA_SYNC`, `FOREGROUND_SERVICE_SPECIAL_USE`
- Advertising identifiers: `AD_ID`, `ACCESS_ADSERVICES_ATTRIBUTION`, `ACCESS_ADSERVICES_AD_ID`
- Legacy install referrer: `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- WiFi/multicast: `ACCESS_WIFI_STATE`, `CHANGE_WIFI_MULTICAST_STATE`

### 3.2 Application attributes [V]

`allowBackup="true"`, `largeHeap="true"`, `requestLegacyExternalStorage="true"`, `usesCleartextTraffic="true"`, `networkSecurityConfig="@7F180002"` (decoded resource `res/8G.xml`), `appComponentFactory="androidx.core.app.CoreComponentFactory"`.

`res/8G.xml` (network security config) sets `cleartextTrafficPermitted="true"` and trusts **system** (not user) CA certificates. **[V]**

### 3.3 App-declared services and receivers of interest [V]

| Component | Package | Purpose (from class evidence) |
|---|---|---|
| `flix.com.vision.services.FVDownloadService` | app | Media3 `DownloadService` subclass |
| `io.hopmonsdk.service.MoneytiserService` | third-party SDK | HopMon/Moneytiser ad/proxy service |
| `com.ax.altpop.sdk_actions.AltSrvc` | third-party SDK | AltPop tunnel service |
| `io.hopmonsdk.support.NetworkStateReceiver` | third-party SDK | connectivity receiver |
| `com.ax.altpop.boot.BootReceiver` | third-party SDK | boot receiver |

## 4. Native libraries

Only three native libraries are shipped, replicated across all four ABIs. **[V]**

| Library | Size (arm64-v8a) | Assessment |
|---|---|---|
| `libalt.so` | 1,734,216 B | AltPop/Neupop tunnel engine (JNI exports `Java_com_ax_altpop_sdk_1actions_AltSdkEngine_setParam`, `getParamLong`, `getParamBool`; symbols/strings `Tunnel`, `ServerConnectionHandler`, `LBConnectionHandler`, `peer_servers`) |
| `libhopmn.so` | 51,928 B | HopMon proxy: 3proxy-derived HTTP/SOCKS proxy (`hopmnproxy-0.9.3.2`, "hopmn allows to share and control Internet connection and count traffic"; imports `socket`, `bind`, `listen`, `accept`, `send`, `recv`) |
| `libpl_droidsonroids_gif.so` | 41,040 B | Benign GIF decoder for `pl.droidsonroids.gif` |

**No media-native library is present.** There is no FFmpeg, no Chromaprint, no audio-fingerprint library, and no custom `MediaCodec`/`MediaExtractor` JNI bridge. **[V]**

### 4.1 FFmpeg extension — not bundled [V]

`androidx.media3.exoplayer.DefaultRenderersFactory` contains reflective lookups for `androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer` / `ExperimentalFfmpegVideoRenderer` (standard Media3 behaviour), but those classes are **not defined** in the APK and there is no `libffmpeg.so`. Therefore the Media3 FFmpeg extension is **not** part of this build; only platform `MediaCodec` decoders and the platform audio renderers are available. **[V]**

## 5. Assets and resources

| Asset | Notes | Status |
|---|---|---|
| `assets/adult.json` | bundled adult-section catalogue; also fetched remotely from `github.com/fvision8/fv1/releases/download/11/adult.json` | [V] |
| `assets/goyt2.html` | YouTube WebView player shim, referenced as `/ext/goyt2.html?link=` by `flix.com.vision.activities.player.YouTubeWebviewActivity` and `D1`/`v1`/`e1` click handlers | [V] |
| `assets/fonts/*` | Product Sans / Raleway / CommunityMaterial fonts | [V] |
| `assets/org/threeten/bp/TZDB.dat` | threetenbp timezone database | [V] |
| `assets/pgl.yoyo.org.txt` | adblock-style host list (Peter Lowe's list) | [V] |
| `assets/dexopt/baseline.prof`, `baseline.profm` | ART baseline profiles | [V] |
| `res/Ao.mp4` | 4,935,682 B video asset; no class reference found by string xref | [V] (asset) / [U] (purpose) |

The `resources.arsc` string pool contains a `hosts` string-array (137 entries) enumerating file-hoster domains (`hulkshare.com`, `rapidgator.net`, `real-debrid.com`, `streamtape.com`, …), plus HopMon configuration keys (`hopmon`, `hopmon.publisher`, `hopmon.countryid`, `hopmon.uuid`), the remote-config URL `https://github.com/tf237/fv/releases/download/cf/cg.json`, and `https://trinstor297undoint.com`. **[V]** for presence; purpose of the host array is **[I]** (hoster allow-list/indicator).

## 6. Third-party SDK surface [V]

Confirmed from DEX class enumeration and version markers:

- **Media3 / ExoPlayer 1.9.2** (`[AndroidXMedia3/1.9.2]`) — core, DASH, HLS, SmoothStreaming, DRM, offline, source, trackselection, mediacodec, upstream, metadata, image, scheduler.
- **AndroidX** — activity 1.8.0, leanback 1.2.0, room 2.5.0, datastore 1.0.0 (from `META-INF/*.version`), plus core/appcompat/recyclerview/workmanager/profileinstaller/startup.
- **Google Cast** (`com.google.android.gms.cast.framework`, `CastOptionsProvider`).
- **Firebase** — auth, storage, database, appcheck, analytics, remoteconfig, crashlytics; project `total-c8612`.
- **Play ads** (`com.google.android.gms.ads`); ad consent endpoints `pubs.abnetworks.io`, `pubs.myrc.xyz`.
- **RxJava2**, **Retrofit**, **OkHttp**, **Volley**, **loopj** (Android Async HTTP), **Gson**, **Jackson**, **Glide**, **Lottie**, **Room**, **WorkManager**, **Koin** (DI), **EventBus**, **jsoup**, **threetenbp**, **Trakt5**, **droidsonroids GIF**, **PowerSpinner**, **MaterialFABMenu**.

### 6.1 Media3 capability inventory relevant to the fusion work [V]

Present and defined:
- `androidx.media3.exoplayer.MetadataRetriever` (experimental metadata/thumbnail retriever) — **bundled but not referenced by app code**.
- `androidx.media3.exoplayer.MediaExtractorCompat` / `MediaExtractorCompatInternal` (in-band metadata/track extraction over `MediaExtractor`).
- `androidx.media3.exoplayer.source.MergingMediaSource`, `ClippingMediaSource`, `ConcatenatingMediaSource(2)`, `FilteringMediaSource`, `SilenceMediaSource`, `SingleSampleMediaSource`, `ads.AdsMediaSource`, `ads.ServerSideAdInsertionMediaSource`.
- `androidx.media3.exoplayer.source.DefaultMediaSourceFactory` with DASH/HLS/Progressive/SmoothStreaming factories.
- DRM: `MediaDrm`, Widevine `WIDEVINE_UUID`, `CLEARKEY_UUID`, `OfflineLicenseHelper`, `SimpleCache`/`CacheDataSource`.
- `androidx.media3.common.Tracks` / `TrackGroup` / `TrackSelectionOverride` / `TrackSelectionParameters`.
- **Not present:** `androidx.media3.transform.*`, `androidx.media3.effect.*`, any FFmpeg decoder, any audio-fingerprint library. **[V]**

## 7. Credentials and secrets handling [V]

The following constants are embedded in the APK. They are **public client identifiers**, not privileged secrets, but they are recorded here for completeness and are redacted in any externally shared copy.

| Constant | Where | Nature | Status |
|---|---|---|---|
| TMDB API key | `E4.a` (used as `api_key` query param), `activities.K0` | Public TMDB v3 API key (client-side TMDB apps ship this) | [V] value present; **[R]** in shared copies |
| Trakt client_id | `E4.o` (`new TraktV2(client_id, client_secret, "urn:ietf:wg:oauth:2.0:oob")`), `TraktSignInActivity`, `activities.V2`, `activities.W2` | Public Trakt API v2 OAuth client credentials | [V] |
| Trakt client_secret | same | Public client secret (Trakt issues these to public clients) | [V] |
| Real-Debrid / AllDebrid / Premiumize / TorBox / OffCloud | `api.*` packages | **No embedded keys**; the app uses OAuth/device flows and user-entered API keys (`AllDebridApiKeyEntryActivity`, `PremApiKeyEntryActivity`, `TorBoxApiKeyEntryActivity`, `OffCloudApiKeyEntryActivity`, `RealDebridLoginActivity`) | [V] |
| Stremio addons | `StremioAddonManager`, remote config | No embedded keys | [V] |
| Firebase | `total-c8612` project, `google-services` config | Firebase web API key is client-side by design | [V] |

**Conclusion:** no privileged server-side credential was found embedded. Secrets handling is client-key only, consistent with a client application. **[V]**

## 8. Security and privacy posture

### 8.1 Ad/proxyware SDKs [V]

`flix.com.vision.App.initTech(Activity)` constructs and starts the HopMon SDK:

```
new io.hopmonsdk.Hopmn$Builder()
  .withPublisher("flixview3")
  .withMobileForeground(TRUE)
  .withSeedServersCsv("seed1-943u092.ddns.net,seed2-943u092.ddns.net")
  .withPrivacyPolicyUrl(freeprivacypolicy)
  .withBandwidthOptReporting()
  .loggable()
  .build(this)
  .startWithConsent(...)
```

Companion evidence:
- Native `libhopmn.so` = 3proxy-derived HTTP/SOCKS proxy.
- Native `libalt.so` = AltPop/Neupop tunnel engine.
- Manifest services/receivers `io.hopmonsdk.service.MoneytiserService`, `com.ax.altpop.sdk_actions.AltSrvc`, `io.hopmonsdk.support.NetworkStateReceiver`, `com.ax.altpop.boot.BootReceiver`.
- `io.hopmonsdk.imsdk.ImsdkQueryWorker.doWork` contains the beacon string `/active.php?app=imsdk2&app2=appgain&pub=`.
- `l5.a.enable/disable` schedule `DownloaderSdkQueryWork` / `DownloaderSdkQueryWorkOnce`.
- `io.hopmonsdk.HopmnSrv.<clinit>` references `HopmnProxy`.

**Interpretation [I]:** the HopMon/AltPop stack is a bandwidth-sharing / proxy-tunnel SDK family. It is **not** part of the video streaming or audio path (no class reference from playback, source, or subtitle code). It is the reason such apps are flagged/removed by Play Protect. This is the prime removal target if a Phase 1 hardening pass is authorised.

### 8.2 Ad display [V]

`SimpleVideoPlayer.requestAndDisplayAd()` is an **empty no-op** (method body returns without showing an ad). App preferences `pref_show_ads` and `show_unity_ads` are forced to `0` in `App` (~lines 721–724). Remote config flags `ads`, `unity_ads`, `ads_delay` exist. This suggests ad display is currently disabled in this build while the SDK plumbing remains. **[V]** for the code; **[I]** for intent.

### 8.3 Cleartext and network posture [V]

`usesCleartextTraffic="true"` plus a network security config permitting cleartext and trusting only system CAs means plain-HTTP stream sources are allowed and user-installed CA certificates are not trusted for the app's own connections. Many observed stream hosts are HTTP/HTTPS mixed. **[V]**

## 9. Evidence index

| Evidence | Path |
|---|---|
| Decoded manifest | `phase0/analysis_manifest.txt` |
| Component inventory | `phase0/analysis/components.txt` |
| Class inventory (21,066) | `phase0/analysis/classes.json` (large; not committed) |
| App class list (641) | `phase0/analysis/app_classes.txt` |
| String dump (114,614) | `phase0/analysis/strings.txt` (large; not committed) |
| URL list (239) | `phase0/analysis/urls.txt` |
| Decompiled sources | `phase0/analysis/src/` |
| Native library analysis | §4 above; `phase0/analysis/xref_*.txt` |
| Remote config (v4.5.1r) | `phase0/external/cg.json` |

## 10. Summary of APK-level findings

1. The APK is a legitimate build of a third-party streaming client (`flix.com.vision` 4.5.0r, versionCode 97), R8-obfuscated, signed v1+v2, 4-ABI, 21k classes. **[V]**
2. It embeds a **proxy/tunnel SDK stack (HopMon + AltPop)** with native proxy and tunnel libraries — unrelated to streaming playback but a security and policy liability. **[V]**
3. It embeds **no media-processing native code** and **no FFmpeg extension**; all playback is platform MediaCodec + Media3. **[V]**
4. It uses **client-side public API keys** only; debrid services use user OAuth/API keys. **[V]**
5. Cleartext traffic is permitted and only system CAs are trusted. **[V]**
6. Ad display code exists but is currently a no-op with ads disabled in preferences. **[V]**
7. No DRM circumvention code was found; DRM is handled through Media3's standard `MediaDrm`/`OfflineLicenseHelper` path. **[V]**
