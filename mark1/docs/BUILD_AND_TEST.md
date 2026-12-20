# Mark I — Build & Test

## 0. Environment reality (read this first)

This sandbox has **no Android SDK, no Gradle, no adb, no Media3 artefacts**.
`apt-get` cannot reach the network. Therefore:

| Deliverable | Status |
|---|---|
| Pure-JVM core compiled | **yes** (Kotlin 2.5.0, JVM target 17) |
| Core unit tests executed | **yes — 54 passed / 0 failed** |
| Android/Media3 module compiled | **no — impossible here** |
| Instrumentation tests run on a device | **no — impossible here** |
| Installable APK | **no — impossible here** |

Nothing in this document claims otherwise. The Android sources are authored
against the Media3 1.9.2 API surface verified from the target APK in Phase 0.5
and are expected to compile once a normal Android build environment is used,
but that is **unverified**.

## 1. One-time toolchain setup

```bash
cd mark1
bash tools/setup-toolchain.sh
```

This downloads (network required, first run only):

- a Temurin 25 JRE from PyPI (`jdk4py`) → `mark1/.toolchain/jre/`
- the Kotlin compiler from npm (`kotlin-compiler`) → `mark1/.toolchain/kotlinc/`

and writes `mark1/.toolchain/env.sh` exporting `JAVA`, `KOTLINC_JAR` and
`KOTLIN_STDLIB`. `mark1/.toolchain/` and `mark1/build/` are git-ignored.

Verified versions in this run: Temurin **25.0.5.1**, Kotlin **2.5.0**.

## 2. Build the core

```bash
bash mark1/tools/build.sh
```

Output: `mark1/build/classes` (46 `.class` files, 13 Kotlin sources).

## 3. Run the core unit tests

```bash
bash mark1/tools/test.sh
```

Result in this run:

```
Mark I ? pure-JVM core unit tests
===========================================================
Mark I core tests: 54 passed, 0 failed, 54 total
```

There is no JUnit on the classpath, so a small `TestRunner` collects
assertions and prints a per-test summary. Failures exit non-zero.

## 4. Generate local test media (optional, for device tests)

```bash
bash mark1/tools/make_test_media.sh
```

- With `ffmpeg`: creates 10 s H.264 `video_a.mp4`, a 10 s Hindi-tagged AAC
  `audio_a_hindi.mp4`, and a 9 s `audio_other.mp4`.
- Without `ffmpeg` (this sandbox): creates uncompressed PCM WAV fixtures.
  These prove the parser and gate, **not** a 4K decode.

No third-party or unauthorised media is used.

## 5. Android build (not possible in this sandbox)

To build the real app you need the FlixVision project, the Android SDK
(compileSdk 36, minSdk 23, targetSdk 34 per the manifest), Media3 1.9.2 and
Gradle. Then place `mark1/android/src/main/kotlin/...` and
`mark1/android/src/androidTest/kotlin/...` into the project and add the
`androidTest` dependencies (`androidx.test:core`, `androidx.test.ext:junit`,
`androidx.media3:media3-exoplayer`, Robolectric if used).

Expected commands on a normal machine:

```bash
./gradlew :app:assembleDebug
./gradlew :app:connectedAndroidTest     # or run the instrumentation tests
adb shell am instrument -w <pkg>.test/androidx.test.runner.AndroidJUnitRunner
```

**These commands were not executed here.** The instrumentation tests in
`mark1/android/src/androidTest/kotlin/com/flixvision/fusion/android/FusionDeviceTests.kt`
are the device test suite; every one of them is a real device test and none of
them has a result in this environment.

## 6. What each test covers

| Suite | Count | Covers | Run? |
|---|---|---|---|
| `core` unit tests | 54 | language tags, mode A selection/fallback, timeline maths, gate tiers, planner, fallback, sync policy, metadata mapping | **yes, 54/54** |
| `androidTest` | 9 | track listing, Hindi selection + restore, Mode B merge/refusal, metadata failure fallback, status honesty, gate invariants | **no — pending a device** |

## 7. Reproducing the exact run

```bash
cd /home/user/Cinema
bash mark1/tools/build.sh
bash mark1/tools/test.sh
```

Both are deterministic and need no network after `setup-toolchain.sh`.
