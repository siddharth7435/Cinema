# Mark I.1 — Source Locator Report (BLOCKER)

**Verdict: the real FlixVision Android application source project is NOT
available in any authorised location.** Only the APK and decompiled evidence
exist. Mark I.1 therefore **cannot integrate into the actual player, cannot
compile an Android module, and cannot produce an APK.**

This is stated plainly rather than worked around. Per the milestone rules, the
missing-source dependency is identified exactly below.

---

## 1. What was searched

### 1.1 Authorised Google Drive

Shared drives: **0** (`list_drives` returned an empty list), so the whole
authorised storage is one My Drive.

**Folder `Cinema`** (id `1biPV7iFdi2IYfT89DU_NaDGYcOFHtGN5`, 29 items) — the
authorised FlixVision analysis folder. Contents:

| Type | Count | Notes |
|---|---|---|
| `FlixVision_v4.5.0r.apk` | 1 | 66,600,894 B — the analysed binary |
| Markdown reports | 28 | Phase 0 / Phase 0.5 / Mark I docs |

**No** `settings.gradle`, `build.gradle`, `gradle.properties`, `app/` module,
`AndroidManifest.xml`, `.kt`/`.java` source, or source archive. **[V]**

**Drive-wide searches (all files, including shared drives):**

| Query | Result |
|---|---|
| `name contains 'gradle'` / `'settings.gradle'` / `'build.gradle'` | **0 files** |
| `name contains 'FlixVision'` | **1 file** — the APK |
| `name contains 'vision'` / `'fv26'` / `'apk source'` | **2 files** — APK + `APK_SOURCE_COMPARISON.md` |
| `mimeType` zip/apk (all) | 50 files, all school archives / unrelated APKs / the CINEMAX shell |

**Other Drive locations checked** (the "another authorised project location"
check):

- `CINEMAX-VR` and `CINEMAX-VR-PROJECT` — a **different application**: an
  Android VR cinema for a Redmi Note 10. `02_SOURCE_CODE` contains a 10,046 B
  archive that unpacks to `settings.gradle.kts`, `build.gradle.kts`,
  `app/build.gradle.kts`, `AndroidManifest.xml` and **two** Kotlin files
  (`CalibrationView.kt`, `MainActivity.kt`). Its own README says: *"Source draft
  only. No APK has been built and no Android runtime execution has occurred."*
  It is not FlixVision and does not correspond to `flix.com.vision` 4.5.0r.
- `CLOUD SSD SOURCE CODE` — `CloudPlayX` installer + source zip. Unrelated.
- `07_BACKUPS`, `08_BUILDS`, `09_RELEASES`, `11_REFERENCE_MATERIAL` — no
  FlixVision material.

### 1.2 GitHub

- `siddharth7435/Cinema`: branches `main`, `arena/edb997be-cinema`. Root tree of
  the working branch is exactly `.gitignore`, `README.md`, `mark1`, `phase0`,
  `phase0.5`. `git log --all --name-only` contains **no** `gradle`, `.kts`,
  `AndroidManifest` or `app/src` path. **[V]**
- `tf237/fv26`, `tf237/fv`, `fvision8/fv1`: README + release assets only (Phase 0
  finding, unchanged). No source tree.
- GitHub repository search for FlixVision: third-party RE/patch forks only.

### 1.3 Prior conclusion (unchanged)

`phase0/reports/SOURCE_CODE_ARCHITECTURE_AUDIT.md` §1 already recorded:
*"There is no authoritative source repository for this app."* This milestone
re-verified that from the Drive side and found nothing new.

---

## 2. What "source" currently exists (and why it is not a project)

`phase0/analysis/src/` and `src05/` hold **decompiled Java** derived from the
DEX bytecode. It is evidence about the shipped binary, not the original
project:

- R8 full mode renamed app classes (`compilation-mode: "release"`), so package
  names, field names and locals are obfuscated.
- There is no resource project, no Gradle module, no manifest source, no
  dependency manifest, no signing config, no ProGuard/R8 mapping for app code.
- Reconstructing 641 app classes would be a rewrite, not an integration, and the
  milestone explicitly forbids spending the milestone on it.

## 3. Exact missing dependency

To integrate Mark I.1 into the real player, the following must be supplied:

1. **The original Android Studio / Gradle project**, at minimum:
   - `settings.gradle` or `settings.gradle.kts`
   - root `build.gradle`/`build.gradle.kts`, `gradle.properties`
   - `app/build.gradle`/`app/build.gradle.kts`
   - `app/src/main/AndroidManifest.xml`
   - the `flix.com.vision.*` source tree (641 app classes) and `res/`
2. **A revision that corresponds to the analysed binary** — `flix.com.vision`
   4.5.0r, versionCode 97, minSdk 23 / targetSdk 34 / compileSdk 36. A tag or
   commit id is needed so the integration can be diffed against what was
   analysed.
3. **Signing configuration** (or agreement to build a debug-signed APK).
4. **Dependency lockfile / versions** for Media3-ExoPlayer 1.9.2 and the other
   app dependencies, so the build is reproducible.

**Minimum viable alternative:** a source archive (`zip`/`tar`) of the above
project, plus the revision identifier, placed in the authorised Drive folder.

## 4. What was NOT done

- No claim that the decompiled Java is the application source.
- No fabricated Gradle project, no fabricated APK, no fabricated build log.
- No attempt to reconstruct the 641 obfuscated classes.
- No modification of the original APK.

## 5. What WAS done in this milestone

With integration blocked, the work that is genuinely achievable and verifiable
was completed on the existing Mark I module:

- Mode B audited and corrected in `mark1/android/.../HindiAudioSession.kt`
  (headers, DRM, offset, T2/T3 gating, shorter-child duration, real fallback,
  position preservation, prepare/transition). See
  [MARK1.1_MODE_B_AUDIT.md](MARK1.1_MODE_B_AUDIT.md).
- Two real compile-breaking defects fixed in that file (it referenced non-existent
  `EditionRef`/`SourcePair` types and an undeclared `player`).
- Tests corrected and strengthened: **69 core unit tests pass** (was 54).
- Real, self-made test media generated (multi-track `hi`+`eng` Matroska, 4K H.264
  video, separate Hindi/English audio, a shorter-audio clip case, an untagged
  negative case). See [MARK1.1_TEST_RESULTS.md](MARK1.1_TEST_RESULTS.md).
- Android integration tests rewritten against those real assets.

None of the Android/device work has a result, because it cannot be executed
here.
