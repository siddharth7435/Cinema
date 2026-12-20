# Mark I — Security Notes (observed, not remediated)

These findings come from Phase 0 / Phase 0.5 of this project (reports preserved
in `phase0/reports/` and `phase0.5/reports/`). **Mark I does not change any of
them.** They are recorded because they are pre-existing liabilities in the
target build and because the original brief listed security as part of Mark I;
this milestone does not perform the remediation, so the state is stated
explicitly rather than implied.

## 1. Trust-all TLS

`bvp.BetterVideoPlayer` (FlixVision 4.5.0r), below SDK 28:

- installs a no-op `TrustManager` (`M4.g` / `o5.c`) and an always-true
  `HostnameVerifier` (`M4.d`).

Any HTTPS stream is then vulnerable to a man-in-the-middle. This is on the
playback path. **Not fixed in Mark I.**

## 2. Cleartext traffic

`AndroidManifest.xml`: `android:usesCleartextTraffic="true"`, and
`networkSecurityConfig` → `res/8G.xml` permits cleartext. **Not fixed.**

## 3. Proxy / tunnel SDKs

- `io.hopmonsdk.*` (HopMon / Moneytiser): `libhopmn.so` is 3proxy-derived HTTP/
  SOCKS proxy code (`hopmnproxy-0.9.3.2`); `io.hopmonsdk.service.MoneytiserService`
  is a foreground service; `q5.a` writes `hopmnproxy.cfg`.
- `com.ax.altpop.*` (AltPop / Neupop): `libalt.so` (~1.7 MB arm64) is a tunnel
  engine; `AltSrvc` is a foreground service; `BootReceiver` starts the SDK on
  `BOOT_COMPLETED`.

These are **not** on the streaming path, but they run on the device and are a
privacy/security liability independent of fusion. **Not removed in Mark I** —
removing them changes app behaviour and needs a build/test cycle that is not
possible here.

## 4. Unused reflection

`l5.a.enable` reflects `com.imsdk.IMSDK`, which is absent from this build, so
the call is a no-op. No action needed, noted for completeness.

## 5. Secrets

The Phase 0/0.5 reports list embedded credentials (Trakt, TMDB, mdblist, Simkl,
AllDebrid, AltPop seed key). They are **redacted** in the reports and must not
be reproduced. **Mark I introduces no new secrets and no network calls.**

## 6. What Mark I does and does not do

- Does **not** add dependencies, endpoints, network calls or permissions.
- Does **not** add or weaken any TLS, cleartext or proxy behaviour.
- Does **not** circumvent DRM; DRM-protected sources are refused by the gate.
- Does **not** strip, bypass or alter advertising.
- Pure-JVM core is fully offline; the Android layer only reads local metadata
  for a URL the caller already supplies.

## 7. Required remediation (separate task)

1. Remove the below-SDK-28 trust-all `TrustManager` and always-true
   `HostnameVerifier`.
2. Set `usesCleartextTraffic="false"` and remove the cleartext permit.
3. Decide on the HopMon/AltPop SDKs: remove them, or justify and isolate them.
4. Rotate the embedded credentials and move them out of the binary.
5. Rebuild and re-run the playback suite after each change.

These are listed as the next milestone's security work, not as Mark I results.
