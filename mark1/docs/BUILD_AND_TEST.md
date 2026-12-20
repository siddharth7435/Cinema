# Mark I — Build & Test

## 0. Environment reality (read this first)

This sandbox has **no Android SDK, no Gradle, no adb, no Media3 artefacts**, and
the **real FlixVision application source project is not available** (see
[MARK1.1_SOURCE_LOCATOR_REPORT.md](MARK1.1_SOURCE_LOCATOR_REPORT.md)). Therefore:

| Deliverable | Status |
|---|---|
| Pure-JVM core compiled | **yes** (Kotlin 2.5.0, JVM target 17) |
| Core unit tests executed | **yes — 69 passed / 0 failed** |
| Real test media generated | **yes — 7 H.264/AAC assets** |
| Android/Media3 module compiled | **no — impossible here** |
| Instrumentation tests run on a device | **no — impossible here** |
| Installable APK | **no — impossible here** |

Nothing here claims otherwise.

## 1. One-time toolchain setup

```bash
cd mark1
bash tools/setup-toolchain.sh
```

Downloads (network required, first run only) a Temurin 25 JRE from PyPI
(`jdk4py`) and the Kotlin compiler from npm (`kotlin-compiler`) into
`mark1/.toolchain/`, and writes `env.sh` exporting `JAVA`, `KOTLINC_JAR`,
`KOTLIN_STDLIB`. `mark1/.toolchain/` and `mark1/build/` are git-ignored.

Verified versions: Temurin **25.0.5.1**, Kotlin **2.5.0**.

Optional, for real test media: `pip install imageio-ffmpeg` (a static ffmpeg
binary). `make_test_media.sh` also uses a `ffmpeg` found on `PATH`.

## 2. Build the core

```bash
bash mark1/tools/build.sh        # -> mark1/build/classes
```

## 3. Run the core unit tests

```bash
bash mark1/tools/test.sh
```

Result in this milestone:

```
Mark I core tests: 69 passed, 0 failed, 69 total
```

No JUnit on the classpath, so a small `TestRunner` collects assertions; failures
exit non-zero.

## 4. Generate the real test media

```bash
bash mark1/tools/make_test_media.sh          # -> mark1/build/test-media
bash mark1/tools/sync_test_assets.sh         # -> mark1/android/src/androidTest/assets
```

Assets (all self-made, no third-party content):

| File | Content | Used for |
|---|---|---|
| `multitrack_hindi_english.mkv` | 10 s 720p + audio `hi` + audio `eng` | Mode A |
| `video_4k_noaudio.mp4` | 5 s 3840x2160 H.264 | 4K decode |
| `video_10s_noaudio.mp4` | 10 s 720p H.264 | Mode B |
| `audio_hindi.mkv` | 5 s AAC `hi` | Mode B compatible |
| `audio_hindi_10s.mkv` | 10 s AAC `hi` | header test |
| `audio_hindi_4_95s.mkv` | 4.97 s AAC `hi` | T2 clip / shorter-child |
| `audio_hindi_short.mkv` | 4 s AAC `hi` | >2% difference → reject |
| `audio_english.mkv` | 5 s AAC `eng` | wrong language |
| `audio_notag.mkv` | 5 s AAC, no tag | missing-language negative |

The binaries are **not committed**; the two scripts regenerate them.

## 5. Android build (not possible in this sandbox)

Needed: the real FlixVision Gradle project (see the source locator report), an
Android SDK (compileSdk 36, minSdk 23, targetSdk 34), Media3 1.9.2 and Gradle.
Then place `mark1/android/src/main/kotlin/...` and
`mark1/android/src/androidTest/kotlin/...` into the project, add the
`androidTest` dependencies (`androidx.test:core`, `androidx.test.ext:junit`,
`androidx.media3:media3-exoplayer`), and run:

```bash
./gradlew :app:assembleDebug
./gradlew :app:connectedAndroidTest
adb shell am instrument -w <pkg>.test/androidx.test.runner.AndroidJUnitRunner
```

**Not executed here.**

## 6. Test inventory

| Suite | Count | Covers | Run? |
|---|---|---|---|
| `core` | 69 | language tags, Mode A selection/restoration, timeline maths, gate tiers, playback-readiness, planner, fallback, sync | **yes, 69/69** |
| `androidTest` | 14 | real multi-track asset, Hindi selection + restore, seek/resume, Mode B merge/refusal, metadata failure, header propagation, status honesty | **no — pending a device** |

## 7. Reproducing

```bash
cd /home/user/Cinema
bash mark1/tools/build.sh
bash mark1/tools/test.sh
bash mark1/tools/make_test_media.sh
```

Deterministic; no network needed after `setup-toolchain.sh`.
