# 06 — Security Review (Phase 0.5)

**Report:** SECURITY_REVIEW.md
**Target:** `flix.com.vision` 4.5.0r (versionCode 97), signed v1+v2
**Date:** 2026-12-20
**Scope:** static security review of the APK. No dynamic analysis, no network interception, no device run. Secrets are redacted.

> **Verification legend**
> **[V]** confirmed in the APK by decompilation / string / manifest / native-library inspection.
> **[A]** assumption or interpretation of confirmed artefacts — **not** proof of runtime behaviour.
> **[U]** unverifiable in this environment.
> **[R]** redacted secret; value not reproduced.

**Terminology note:** this report uses neutral terms ("proxy component", "tunnel component", "potentially unwanted component"). It does **not** label any code as malware, because no runtime proof of malicious intent was obtained. **[V]** for that limitation.

---

## 1. Executive summary

- The APK bundles **two third-party SDKs that run local proxy/tunnel networking code**: `io.hopmonsdk.*` (HopMon/Moneytiser) and `com.ax.altpop.*` (AltPop/Neupop). Both include foreground services, boot receivers and native libraries. **[V]**
- The app **initialises HopMon at startup** with a publisher id, seed servers and a privacy-policy URL, gated behind a consent flow. **[V]**
- The native libraries are a **3proxy-derived HTTP/SOCKS proxy** (`hopmnproxy-0.9.3.2`) and a **tunnel/peer component** (`Tunnel`, `peer_servers`, DoH, HTTP/2). **[V]** (strings)
- **TLS is weakened in two places:** (a) the player installs a no-op `X509TrustManager` + always-true `HostnameVerifier` on API < 28; (b) HopMon seed discovery uses a no-op trust manager + always-true hostname verifier for HTTPS. **[V]**
- **Cleartext traffic is permitted globally** (`usesCleartextTraffic=true`; network security config `cleartextTrafficPermitted="true"`, system trust anchors only). **[V]**
- **No ad SDK is bundled** beyond the advertising-ID client, and the app's own ad entry point is a no-op with ad prefs forced off — despite the remote config advertising `ads:true`/`unity_ads:true`. **[V]**
- **These components are not on the media streaming path** as far as static evidence shows; the player uses OkHttp/Media3 `DefaultDataSource`. Whether the proxy is actually used for traffic is **[A]**, not proven. **[V]** for absence of a streaming-path reference.

---

## 2. Confirmed components and entry points

### 2.1 HopMon / Moneytiser (`io.hopmonsdk.*`) **[V]**

| Artefact | Evidence |
|---|---|
| Initialisation | `flix.com.vision.App.initTech(Activity)` calls `new io.hopmonsdk.Hopmn$Builder().withPublisher("flixview3").withMobileForeground(TRUE).withSeedServersCsv("seed1-943u092.ddns.net,seed2-943u092.ddns.net").withPrivacyPolicyUrl("https://www.freeprivacypolicy.com/live/…").withBandwidthOptReporting().loggable().build(this).startWithConsent(p3)` |
| Core class | `io.hopmonsdk.Hopmn extends BroadcastReceiver`; consent-gated `start()` / `startWithConsent()`; `stop()` |
| Native bridge | `io.hopmonsdk.HopmnSrv` loads `hopmn` and exposes `native start(String[])`, `native stop()`, `native reload()` |
| Config writer | `q5.a.writeToFile(...)` writes `hopmnproxy.cfg` in `filesDir`; transforms `config:` → `proxy ` and `,` → `:` |
| Foreground service | `io.hopmonsdk.service.MoneytiserService` — `startForeground`, notification, `getProxyUpTime`, `/?domain=…&foreground=` request |
| Config sync | `m5.b` "ConfigSyncJob" — schedules sync, seed-mode path, calls `HopmnSrv.stop()` on shutdown |
| Seed discovery | `o5.e` — DoH via `https://cloudflare-dns.com`, `/v1/seeds`, fallback `https://pubs.abnetworks.io/postconsent` and `https://pubs.myrc.xyz/postconsent` |
| Activation worker | `io.hopmonsdk.imsdk.ImsdkQueryWorker` (WorkManager) — `/active.php?app=imsdk2&app2=appgain&pub=…&deviceid=…&ver=extpub` |
| Scheduling | `l5.a.enable(...)` enqueues `DownloaderSdkQueryWorkOnce` + periodic `DownloaderSdkQueryWork` (60 min); `startImsdk` reflects into `com.imsdk.IMSDK` (class **not present**) |
| Manifest | service `io.hopmonsdk.service.MoneytiserService`; receiver `io.hopmonsdk.support.NetworkStateReceiver` |

### 2.2 AltPop (`com.ax.altpop.*`) **[V]**

| Artefact | Evidence |
|---|---|
| Entry point | `com.ax.altpop.AltPop.initialize(Context, AltConfig)` → `start()`/`stop()` |
| Config | `AltConfig`: `publisher`, `fg`, `onBoot`, `loggable`, `bwLimit`, `delay`, `timeOut`, notification config; `setPublisher` rejects a reserved name |
| Foreground service | `com.ax.altpop.sdk_actions.AltSrvc` — `startForeground`, notification, `onTimeout` handling |
| Native engine | `com.ax.altpop.sdk_actions.AltSdkEngine` — `native setParam(...)`, `getParamBool`, `getParamLong`, `stopSDK` |
| Boot persistence | `com.ax.altpop.boot.BootReceiver` starts the SDK on `BOOT_COMPLETED` if the pref is set |
| Manifest | service `com.ax.altpop.sdk_actions.AltSrvc`; receiver `com.ax.altpop.boot.BootReceiver` |

### 2.3 Native libraries **[V]**

| Library | Size (arm64-v8a) | Confirmed strings |
|---|---|---|
| `libhopmn.so` | 51,928 B | `hopmnproxy-0.9.3.2`, `hopmn allows to share and control Internet connection and count traffic`, `start peer`, `HTTP/1.0 407 Proxy Authentication Required`, `Proxy-Authenticate: Basic realm="proxy"`, `502 Bad Gateway`, `Java_io_hopmonsdk_HopmnSrv_start/stop/reload` |
| `libalt.so` | 1,734,216 B | `Tunnel%lu`, `peer_servers`, `https://lb.`, `DnsOverHttpsProvider`, `HTTP/2`, `HttpResponseParser`, `Java_com_ax_altpop_sdk_1actions_AltSdkEngine_*` |
| `libpl_droidsonroids_gif.so` | 41,040 B | benign GIF decoder |

Present for **all four ABIs** (arm64-v8a, armeabi-v7a, x86, x86_64). **[V]**

---

## 3. Confirmed vs assumed

### 3.1 Confirmed **[V]**

1. The HopMon and AltPop SDKs are present, initialised (HopMon) / initialisable (AltPop), and register services/receivers.
2. `libhopmn.so` is a 3proxy-derived proxy; `libalt.so` contains tunnel/peer/DoH/HTTP2 code.
3. HopMon writes a proxy configuration file and starts a foreground service.
4. Seed discovery and the activation worker contact external endpoints with a publisher id and `android_id`.
5. TLS trust is disabled in two code paths (player API < 28; HopMon seed discovery).
6. Cleartext traffic is permitted app-wide.
7. The app's own ad path is a no-op; no ad SDK beyond the advertising-ID client is bundled.
8. The remote config (`cg.json`, v4.5.1r) advertises `ads:true`, `unity_ads:true`, `ads_delay:30` — **not implemented** in this build.

### 3.2 Assumed / not proven **[A]**

| Assumption | Why it is not proven |
|---|---|
| The proxy/tunnel is actually started at runtime | HopMon is consent-gated (`isConsentGiven`, `startWithConsent`); no device run was possible |
| The proxy routes the app's streaming traffic | the player uses OkHttp/`DefaultDataSource`; no static reference from the player to HopMon/AltPop was found |
| The components exfiltrate a specific data set | only endpoints and parameter names were observed statically |
| The seed servers are reachable / serve a particular payload | no network access to them was attempted |
| The components are "malware" | no runtime proof of malicious intent; labelled neutral here |
| The remote config is fetched and honoured | `cg.json` was retrieved from a public release, not from the running app |

### 3.3 Third-party reports

A public reverse-engineering repository (`buildboxstudio/Flixvision-Malware-Free`) documents HopMon/Moneytiser and AltPop as proxyware and references a `cyberprotector.online` C2. **In this APK, `QueryExternalSdk` and `cyberprotector.online` were not found.** **[V]** Third-party reports are treated as **leads only** and were not used as evidence of behaviour.

---

## 4. TLS and transport security

### 4.1 Trust-all TLS in the player (API < 28) **[V]**

`BetterVideoPlayer.e(Map)`:
```
if (SDK_INT < 28) {
    TrustManager[] tm = { new M4.g() };            // no-op X509TrustManager
    SSLContext ctx = SSLContext.getInstance("SSL");
    ctx.init(null, tm, new SecureRandom());
    okHttpBuilder.sslSocketFactory(ctx.getSocketFactory(), (X509TrustManager) tm[0]);
    okHttpBuilder.hostnameVerifier(new M4.d(0));    // always true
}
```
`M4.g.checkServerTrusted` returns without validation; `M4.d.verify` returns `1` for every case. **[V]**

**Impact [A]:** on Android < 9, any network actor can present a forged certificate for streaming/API traffic. This is a real weakness on legacy devices. On Android ≥ 9 the block is skipped.

### 4.2 Trust-all TLS in HopMon seed discovery **[V]**

`o5.e.e(String)` installs `new o5.c()` (no-op `X509TrustManager`) and `new M4.d(...)` (always-true hostname verifier) on `HttpsURLConnection`. **[V]**

### 4.3 Cleartext and network security config **[V]**

- Manifest: `usesCleartextTraffic="true"`, `networkSecurityConfig="@7F180002"`.
- Resolved config (`res/8G.xml`):
```xml
<network-security-config>
  <base-config cleartextTrafficPermitted="true">
    <trust-anchors><certificates src="system"/></trust-anchors>
  </base-config>
</network-security-config>
```
**Impact [A]:** media/API traffic may travel over plaintext HTTP, exposed to injection and modification. User-added CAs are not trusted (system only), which is good.

---

## 5. Permissions and platform exposure **[V]**

| Permission / flag | Value | Note |
|---|---|---|
| `MANAGE_EXTERNAL_STORAGE` | granted at install (declared) | broad file access |
| `REQUEST_INSTALL_PACKAGES` | declared | can prompt to install APKs |
| `SYSTEM_ALERT_WINDOW` | declared | overlay capability |
| `allowBackup` | `true` | app data can be backed up |
| `largeHeap` | `true` | memory exposure |
| `usesCleartextTraffic` | `true` | see §4.3 |
| `extractNativeLibs` | `true` | native libs extracted |

**[A]** These are permission declarations; no misuse was observed.

---

## 6. Advertising and remote config **[V]**

| Fact | Evidence |
|---|---|
| `SimpleVideoPlayer.requestAndDisplayAd()` is empty | method body `return;` |
| Ad prefs forced off | `App` sets `pref_show_ads=0`, `show_unity_ads=0` |
| No ad SDK bundled | DEX scan: only `AdvertisingIdClient` (6 classes); no Unity/IronSource/AdColony/AppLovin |
| Remote config still advertises ads | `cg.json`: `ads:true`, `unity_ads:true`, `ads_delay:30` |
| Ad consent endpoints present | `o5.e.k` = `pubs.abnetworks.io/postconsent`, `pubs.myrc.xyz/postconsent` |

**Interpretation [A]:** the shipping build does not show ads; the remote config appears to describe a different/newer build. The ad-consent endpoints belong to the HopMon component, not to a real ad SDK.

---

## 7. Risk register

| # | Risk | Likelihood | Impact | Evidence class |
|---|---|---|---|---|
| S1 | Proxy/tunnel SDK runs with foreground service + boot persistence | high (code present) | bandwidth/CPU, privacy | **[V]** code, **[A]** runtime |
| S2 | Trust-all TLS on API < 28 (player) | high on old devices | MITM of streams/API | **[V]** |
| S3 | Trust-all TLS in seed discovery | high if component runs | MITM of config/seeds | **[V]** code, **[A]** runtime |
| S4 | Cleartext media/API traffic | high | injection/modification | **[V]** |
| S5 | Hardcoded seed servers + publisher id | high | traceability, pinning | **[V]** |
| S6 | Activation worker beacons device id hourly | medium | privacy | **[V]** code, **[A]** runtime |
| S7 | Broad permissions (install/overlay/storage) | medium | privilege abuse | **[V]** declarations |
| S8 | Remote config enables features not in build | medium | version skew | **[V]** |
| S9 | Third-party report of C2 not reproduced | low | — | **[V]** not found |

---

## 8. Recommendations (no action taken)

1. **Remove or disable the HopMon and AltPop SDKs.** They are not on the streaming path and are the largest security/privacy liability. **[I]**
2. **Delete the trust-all TLS blocks.** They are unnecessary on API ≥ 29 and harmful below it. **[I]**
3. **Restrict cleartext traffic** to the minimum required hosts. **[I]**
4. **Review permissions** (`REQUEST_INSTALL_PACKAGES`, `SYSTEM_ALERT_WINDOW`, `MANAGE_EXTERNAL_STORAGE`). **[I]**
5. **Re-verify after any change** with a clean rebuild; do not trust remote config flags. **[I]**

These are recommendations only. Nothing was modified in Phase 0.5.

---

## 9. Evidence index

| Claim | Evidence |
|---|---|
| HopMon init | `phase0/analysis/src/flix_com_vision_App.java` (`initTech`) |
| HopMon core | `phase0/analysis/src05/io_hopmonsdk_Hopmn.java`, `io_hopmonsdk_Hopmn$Builder.java`, `io_hopmonsdk_HopmnSrv.java` |
| Proxy config | `phase0/analysis/src05/q5_a.java`, `m5_b.java`, `p5_b.java`, `p5_d.java`, `j5_a.java` |
| Seed discovery | `phase0/analysis/src05/o5_e.java`, `o5_c.java` |
| Activation | `phase0/analysis/src05/io_hopmonsdk_imsdk_ImsdkQueryWorker.java`, `l5_a.java`, `l5_b.java`, `n5_a.java` |
| AltPop | `phase0/analysis/src05/com_ax_altpop_*.java` |
| Native libs | string scan of `lib/*/libhopmn.so`, `lib/*/libalt.so` (Phase 0.5) |
| Trust-all TLS | `phase0/analysis/src/flix_com_vision_bvp_BetterVideoPlayer.java`; `phase0/analysis/src05/M4_g.java`, `M4_d.java`, `o5_c.java` |
| Network config | `res/8G.xml` (resolved from `@7F180002`) |
| Manifest | `phase0/analysis_manifest.txt` |
| Remote config | `phase0/external/cg.json` |
