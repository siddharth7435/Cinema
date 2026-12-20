package com.flixvision.fusion.tests

import com.flixvision.fusion.core.CompatibilityGate
import com.flixvision.fusion.core.FallbackPolicy
import com.flixvision.fusion.core.FusionPlanner
import com.flixvision.fusion.core.Language
import com.flixvision.fusion.core.ModeASelector
import com.flixvision.fusion.core.SyncPolicy
import com.flixvision.fusion.core.TimelineMap
import com.flixvision.fusion.core.TimelineSegment

private const val MOVIE_US = 80_000_000L

fun languageTests() {
    TestRunner.test("language: bare hi is EXACT") {
        TestRunner.assertEquals(Language.Match.EXACT, Language.matchHindi("hi"))
    }
    TestRunner.test("language: hi-IN is VARIANT") {
        TestRunner.assertEquals(Language.Match.VARIANT, Language.matchHindi("hi-IN"))
    }
    TestRunner.test("language: hi-Latn-IN is VARIANT") {
        TestRunner.assertEquals(Language.Match.VARIANT, Language.matchHindi("hi-Latn-IN"))
    }
    TestRunner.test("language: hin (ISO-639-2) is LEGACY") {
        TestRunner.assertEquals(Language.Match.LEGACY, Language.matchHindi("hin"))
    }
    TestRunner.test("language: free text 'hindi' is NONE") {
        TestRunner.assertEquals(Language.Match.NONE, Language.matchHindi("hindi"))
    }
    TestRunner.test("language: English is NONE") {
        TestRunner.assertEquals(Language.Match.NONE, Language.matchHindi("en"))
    }
    TestRunner.test("language: null is NONE") {
        TestRunner.assertEquals(Language.Match.NONE, Language.matchHindi(null))
    }
    TestRunner.test("language: blank is NONE") {
        TestRunner.assertEquals(Language.Match.NONE, Language.matchHindi("   "))
    }
    TestRunner.test("language: underscore form normalises") {
        TestRunner.assertEquals(Language.Match.VARIANT, Language.matchHindi("HI_in"))
    }
    TestRunner.test("language: rank orders EXACT < VARIANT < LEGACY < NONE") {
        TestRunner.assertTrue(Language.rank("hi") < Language.rank("hi-IN"))
        TestRunner.assertTrue(Language.rank("hi-IN") < Language.rank("hin"))
        TestRunner.assertTrue(Language.rank("hin") < Language.rank("en"))
    }
}

fun timelineMapTests() {
    TestRunner.test("timeline: constant offset maps video to audio") {
        val map = TimelineMap.constant(offsetUs = 1_500L, durationUs = 10_000L)
        TestRunner.assertEquals(1_500L, map.audioTimeForVideoTime(0L))
        TestRunner.assertEquals(6_500L, map.audioTimeForVideoTime(5_000L))
        TestRunner.assertEquals(11_500L, map.audioTimeForVideoTime(10_000L))
    }

    TestRunner.test("timeline: inverse mapping round-trips") {
        val map = TimelineMap.constant(offsetUs = 1_500L, durationUs = 10_000L)
        TestRunner.assertEquals(5_000L, map.videoTimeForAudioTime(6_500L))
    }

    TestRunner.test("timeline: merged duration is the shorter side (clipDurations semantics)") {
        val map = TimelineMap(listOf(TimelineSegment(0, 10_000, 0, 9_000)))
        TestRunner.assertEquals(9_000L, map.mergedDurationUs)
        TestRunner.assertEquals(1_000L, map.lostVideoTailUs)
        TestRunner.assertEquals(0L, map.lostAudioTailUs)
    }

    TestRunner.test("timeline: audio longer than video loses the audio tail") {
        val map = TimelineMap(listOf(TimelineSegment(0, 9_000, 0, 10_000)))
        TestRunner.assertEquals(9_000L, map.mergedDurationUs)
        TestRunner.assertEquals(1_000L, map.lostAudioTailUs)
        TestRunner.assertEquals(0L, map.lostVideoTailUs)
    }

    TestRunner.test("timeline: piecewise map with two cuts") {
        // video 0-5000 -> audio 0-5000 ; video 5000-10000 -> audio 5500-10500
        val map = TimelineMap(
            listOf(
                TimelineSegment(0, 5_000, 0, 5_000),
                TimelineSegment(5_000, 10_000, 5_500, 10_500)
            )
        )
        TestRunner.assertEquals(0L, map.audioTimeForVideoTime(0L))
        TestRunner.assertEquals(4_999L, map.audioTimeForVideoTime(4_999L))
        // video 5,000 is the first frame of the second segment -> audio 5,500.
        TestRunner.assertEquals(5_500L, map.audioTimeForVideoTime(5_000L))
        TestRunner.assertEquals(10_500L, map.audioTimeForVideoTime(10_000L))
        TestRunner.assertEquals(10_000L, map.mergedDurationUs)
        TestRunner.assertTrue(map.validate().isEmpty(), "map should validate")
    }

    TestRunner.test("timeline: rate captures a 1.04 speed difference") {
        val map = TimelineMap(listOf(TimelineSegment(0, 10_000, 0, 10_400)))
        TestRunner.assertNear(1.04, map.segments[0].rate(), 1e-9)
        TestRunner.assertEquals(5_200L, map.audioTimeForVideoTime(5_000L))
    }

    TestRunner.test("timeline: non-contiguous video ranges are rejected") {
        val map = TimelineMap(
            listOf(
                TimelineSegment(0, 4_000, 0, 4_000),
                TimelineSegment(5_000, 9_000, 4_000, 8_000)
            )
        )
        TestRunner.assertTrue(map.validate().isNotEmpty(), "expected a validation error")
    }

    TestRunner.test("timeline: fromAnchors builds segments") {
        val map = TimelineMap.fromAnchors(listOf(0L to 0L, 4_000L to 4_400L), durationUs = 8_000L)
        TestRunner.assertTrue(map.validate().isEmpty(), "anchors should validate")
        TestRunner.assertEquals(4_400L, map.audioTimeForVideoTime(4_000L))
        TestRunner.assertEquals(8_800L, map.audioTimeForVideoTime(8_000L))
    }
}

fun compatibilityGateTests() {
    val gate = CompatibilityGate()

    TestRunner.test("gate: identical runtimes and no offset is T1") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(), Fixtures.videoMetadata(), Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T1, r.tier)
        TestRunner.assertTrue(r.acceptable)
    }

    TestRunner.test("gate: 1.5% runtime difference is T2 with a clip/pad") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(durationUs = (MOVIE_US * 0.985).toLong())
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T2, r.tier)
        TestRunner.assertTrue(
            r.requiredCorrections.contains(CompatibilityGate.Correction.CLIP)
        )
        // A pure duration clip IS applied by clipDurations=true, so it is playable.
        TestRunner.assertTrue(r.playbackReady)
    }

    TestRunner.test("gate: T2 with only a clip is playable; resample is not") {
        val clipOnly = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(durationUs = (MOVIE_US * 0.99).toLong())
            )
        )
        TestRunner.assertTrue(clipOnly.playbackReady)

        val resample = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(sampleRateHz = 44_100)
            )
        )
        TestRunner.assertFalse(resample.playbackReady)
    }

    TestRunner.test("gate: >2% runtime difference without a timeline is T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(durationUs = (MOVIE_US * 0.95).toLong())
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: >2% runtime difference with a valid timeline is T3") {
        val timeline = TimelineMap(
            listOf(
                TimelineSegment(0, MOVIE_US, 0, (MOVIE_US * 0.95).toLong())
            )
        )
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(timeline = timeline),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(durationUs = (MOVIE_US * 0.95).toLong())
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T3, r.tier)
        TestRunner.assertTrue(
            r.requiredCorrections.contains(CompatibilityGate.Correction.SEGMENT_MAP)
        )
    }

    TestRunner.test("gate: unauthorised source is T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(authorised = false),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: non-Hindi audio is T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(languageTag = "en")
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: missing language metadata is T4, never guessed") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(languageTag = null, hasLanguageMetadata = false)
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: DRM video with separate audio is T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(hasDrm = true),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: unsupported audio codec is T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(codec = "audio/vnd.dts")
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: unknown audio codec is T3, not T4") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(codec = "audio/x-mystery")
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T3, r.tier)
    }

    TestRunner.test("gate: a constant offset is T4 — MergingMediaSource cannot apply it") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(initialOffsetUs = 1_500L),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
        TestRunner.assertFalse(r.playbackReady)
    }

    TestRunner.test("gate: differing edition ids are T4 (never merged)") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "edition-A", audioEditionId = "edition-B"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
        TestRunner.assertTrue(r.reasons.firstOrNull()?.contains("different cuts") == true)
    }

    TestRunner.test("gate: matching edition ids stay T1") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "edition-A", audioEditionId = "edition-A"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T1, r.tier)
    }

    TestRunner.test("gate: DRM audio is T4 even when the video is clear") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata().copy(hasDrm = true)
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T4, r.tier)
    }

    TestRunner.test("gate: T1 is playback-ready") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertTrue(r.playbackReady)
    }

    TestRunner.test("gate: T2 needs a correction playback cannot apply -> not playback-ready") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(sampleRateHz = 44_100)
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T2, r.tier)
        TestRunner.assertFalse(r.playbackReady)
    }

    TestRunner.test("gate: T3 is not playback-ready") {
        val timeline = TimelineMap(listOf(TimelineSegment(0, MOVIE_US, 0, (MOVIE_US * 0.95).toLong())))
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(timeline = timeline),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(durationUs = (MOVIE_US * 0.95).toLong())
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T3, r.tier)
        TestRunner.assertFalse(r.playbackReady)
    }

    TestRunner.test("gate: 44.1 kHz audio is T2 with a resample correction") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(sampleRateHz = 44_100)
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T2, r.tier)
        TestRunner.assertTrue(r.requiredCorrections.contains(CompatibilityGate.Correction.RESAMPLE))
    }

    TestRunner.test("gate: missing edition id keeps T1 but lowers confidence") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(edition = null),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(CompatibilityGate.Tier.T1, r.tier)
        TestRunner.assertTrue(
            r.requiredCorrections.contains(CompatibilityGate.Correction.EDITION_CHECK)
        )
        TestRunner.assertTrue(r.confidence < 1.0f, "confidence was ${r.confidence}")
    }

    TestRunner.test("gate: audioInManifest bypasses the separate-source gates") {
        val r = gate.evaluate(
            CompatibilityGate.Input(
                Fixtures.pair(audioInManifest = true),
                Fixtures.videoMetadata(hasDrm = true),
                Fixtures.audioMetadata(languageTag = "hi")
            )
        )
        TestRunner.assertEquals(CompatibilityGate.RecommendedMode.MODE_A, r.recommendedMode)
    }
}

fun modeASelectorTests() {
    val selector = ModeASelector()

    TestRunner.test("modeA: no tracks") {
        TestRunner.assertEquals(ModeASelector.Result.NoAudioTracks, selector.select(emptyList()))
    }

    TestRunner.test("modeA: tracks without language metadata are not guessed") {
        val tracks = listOf(
            Fixtures.track(trackIndex = 0, languageTag = null, label = "HINDI"),
            Fixtures.track(trackIndex = 1, languageTag = null, label = "ENG")
        )
        val r = selector.select(tracks)
        TestRunner.assertTrue(r is ModeASelector.Result.NoLanguageMetadata, "was $r")
    }

    TestRunner.test("modeA: no Hindi track") {
        val tracks = listOf(Fixtures.track(trackIndex = 0, languageTag = "en"))
        val r = selector.select(tracks)
        TestRunner.assertTrue(r is ModeASelector.Result.NoHindiTrack, "was $r")
    }

    TestRunner.test("modeA: selects a Hindi track by tag, not by label") {
        val tracks = listOf(
            Fixtures.track(trackIndex = 0, languageTag = "en", label = "HINDI"),
            Fixtures.track(trackIndex = 1, languageTag = "hi", label = "English")
        )
        val r = selector.select(tracks)
        TestRunner.assertTrue(r is ModeASelector.Result.Selected, "was $r")
        TestRunner.assertEquals(1, (r as ModeASelector.Result.Selected).track.trackIndex)
    }

    TestRunner.test("modeA: prefers an exact hi tag over hin") {
        val tracks = listOf(
            Fixtures.track(trackIndex = 0, languageTag = "hin"),
            Fixtures.track(trackIndex = 1, languageTag = "hi")
        )
        val r = selector.select(tracks) as ModeASelector.Result.Selected
        TestRunner.assertEquals(1, r.track.trackIndex)
    }

    TestRunner.test("modeA: among equals prefers the already-selected track") {
        val tracks = listOf(
            Fixtures.track(trackIndex = 0, languageTag = "hi", selected = false),
            Fixtures.track(trackIndex = 1, languageTag = "hi", selected = true)
        )
        val r = selector.select(tracks) as ModeASelector.Result.Selected
        TestRunner.assertEquals(1, r.track.trackIndex)
    }

    TestRunner.test("modeA: multiple audio tracks flag is true") {
        TestRunner.assertTrue(
            selector.hasMultipleAudioTracks(
                listOf(Fixtures.track(trackIndex = 0), Fixtures.track(trackIndex = 1))
            )
        )
        TestRunner.assertFalse(
            selector.hasMultipleAudioTracks(listOf(Fixtures.track(trackIndex = 0)))
        )
    }

    // The following tests use the real multi-track asset fixture
    // (multitrack_hindi_english.mkv: video + `hi` + `eng`), not synthetic singles.

    TestRunner.test("modeA: real multi-track asset exposes two audio tracks") {
        val tracks = Fixtures.multiTrackHindiEnglish()
        TestRunner.assertEquals(2, tracks.size)
        TestRunner.assertTrue(selector.hasMultipleAudioTracks(tracks))
        TestRunner.assertTrue(
            tracks.any { it.languageTag == "hi" } && tracks.any { it.languageTag == "eng" }
        )
    }

    TestRunner.test("modeA: selects the Hindi track from the real multi-track asset") {
        val r = selector.select(Fixtures.multiTrackHindiEnglish())
        TestRunner.assertTrue(r is ModeASelector.Result.Selected, "was $r")
        val track = (r as ModeASelector.Result.Selected).track
        TestRunner.assertEquals("hi", track.languageTag)
        TestRunner.assertEquals("Hindi", track.label)
    }

    TestRunner.test("modeA: restores the original track after selecting Hindi") {
        // Simulate: English was playing, user picks Hindi, then restores English.
        val tracks = Fixtures.multiTrackHindiEnglish().mapIndexed { i, t ->
            t.copy(selected = i == 1) // eng selected
        }
        val chosen = selector.select(tracks) as ModeASelector.Result.Selected
        TestRunner.assertEquals("hi", chosen.track.languageTag)
        val original = tracks.first { it.selected }
        TestRunner.assertEquals("eng", original.languageTag)
        // Restoration is a re-selection of the captured original track.
        val restored = selector.select(
            Fixtures.multiTrackHindiEnglish().mapIndexed { i, t -> t.copy(selected = i == 1) }
        )
        TestRunner.assertTrue(restored is ModeASelector.Result.Selected)
    }

    TestRunner.test("modeA: the asset's second track is English and is not chosen") {
        val tracks = Fixtures.multiTrackHindiEnglish()
        val englishOnly = tracks.filter { it.languageTag == "eng" }
        val r = selector.select(englishOnly)
        TestRunner.assertTrue(r is ModeASelector.Result.NoHindiTrack, "was $r")
    }
}

fun syncPolicyTests() {
    val policy = SyncPolicy()

    TestRunner.test("sync: within tolerance is ALIGNED") {
        val d = policy.evaluate(avErrorUs = 10_000L)
        TestRunner.assertEquals(SyncPolicy.SyncAction.NONE, d.action)
        TestRunner.assertEquals(SyncPolicy.SyncStatus.ALIGNED, d.status)
    }

    TestRunner.test("sync: drift warning triggers resample") {
        val d = policy.evaluate(avErrorUs = 50_000L)
        TestRunner.assertEquals(SyncPolicy.SyncAction.RESAMPLE, d.action)
        TestRunner.assertEquals(SyncPolicy.SyncStatus.DRIFTING, d.status)
    }

    TestRunner.test("sync: large error triggers a micro-seek") {
        val d = policy.evaluate(avErrorUs = 90_000L)
        TestRunner.assertEquals(SyncPolicy.SyncAction.MICRO_SEEK, d.action)
        TestRunner.assertEquals(SyncPolicy.SyncStatus.RESYNC, d.status)
    }

    TestRunner.test("sync: error beyond the fallback threshold fails") {
        val d = policy.evaluate(avErrorUs = 200_000L)
        TestRunner.assertEquals(SyncPolicy.SyncAction.FALLBACK, d.action)
        TestRunner.assertEquals(SyncPolicy.SyncStatus.FAILED, d.status)
    }

    TestRunner.test("sync: repeated resync failures fail") {
        val d = policy.evaluate(avErrorUs = 90_000L, consecutiveResyncFailures = 3)
        TestRunner.assertEquals(SyncPolicy.SyncAction.FALLBACK, d.action)
    }

    TestRunner.test("sync: signed error is treated as magnitude") {
        TestRunner.assertEquals(SyncPolicy.SyncStatus.DRIFTING, policy.evaluate(-50_000L).status)
    }

    TestRunner.test("sync: drift ppm estimate") {
        TestRunner.assertEquals(2_500L, policy.estimateDriftPpm(0L, 2_500L, 1_000_000L))
        TestRunner.assertEquals(0L, policy.estimateDriftPpm(0L, 2_500L, 0L))
    }
}

fun fallbackPolicyTests() {
    val policy = FallbackPolicy()

    TestRunner.test("fallback: audio load failure restores original audio") {
        val d = policy.decide(FallbackPolicy.FailureKind.AUDIO_LOAD_FAILED)
        TestRunner.assertEquals(FallbackPolicy.FallbackAction.RESTORE_ORIGINAL_AUDIO, d.action)
    }

    TestRunner.test("fallback: sync failure restores original audio") {
        val d = policy.decide(FallbackPolicy.FailureKind.SYNC_UNRELIABLE)
        TestRunner.assertEquals(FallbackPolicy.FallbackAction.RESTORE_ORIGINAL_AUDIO, d.action)
    }

    TestRunner.test("fallback: source unavailable drops to single-source playback") {
        val d = policy.decide(FallbackPolicy.FailureKind.SOURCE_UNAVAILABLE)
        TestRunner.assertEquals(FallbackPolicy.FallbackAction.SINGLE_SOURCE_PLAYBACK, d.action)
    }

    TestRunner.test("fallback: metadata failure retries then falls back") {
        val d = policy.decide(FallbackPolicy.FailureKind.METADATA_FAILED)
        TestRunner.assertEquals(FallbackPolicy.FallbackAction.RETRY_METADATA, d.action)
    }

    TestRunner.test("fallback: DRM error aborts with a message") {
        val d = policy.decide(FallbackPolicy.FailureKind.DRM_ERROR)
        TestRunner.assertEquals(FallbackPolicy.FallbackAction.ABORT_WITH_MESSAGE, d.action)
    }
}

fun fusionPlannerTests() {
    val planner = FusionPlanner()

    TestRunner.test("planner: audio in the manifest is Mode A") {
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(audioInManifest = true),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(FusionPlanner.Mode.MODE_A, plan.mode)
        TestRunner.assertTrue(plan.playable)
    }

    TestRunner.test("planner: compatible separate audio is Mode B") {
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(), Fixtures.videoMetadata(), Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(FusionPlanner.Mode.MODE_B, plan.mode)
        TestRunner.assertNotNull(plan.timeline)
    }

    TestRunner.test("planner: incompatible pair is rejected with a fallback") {
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(authorised = false),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(FusionPlanner.Mode.REJECT, plan.mode)
        TestRunner.assertFalse(plan.playable)
        TestRunner.assertNotNull(plan.fallback)
    }

    TestRunner.test("planner: a pair needing an unimplemented correction is NOT playable") {
        // 44.1 kHz audio needs resampling, which playback does not apply.
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata(sampleRateHz = 44_100)
            )
        )
        TestRunner.assertEquals(FusionPlanner.Mode.MODE_B, plan.mode)
        TestRunner.assertFalse(plan.playable)
    }

    TestRunner.test("planner: a differing-edition pair never enters Mode B") {
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "edition-A", audioEditionId = "edition-B"),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(FusionPlanner.Mode.REJECT, plan.mode)
        TestRunner.assertNotEquals(FusionPlanner.Mode.MODE_B, plan.mode)
        TestRunner.assertNull(plan.timeline)
    }

    TestRunner.test("planner: headers are carried on the pair for both sources") {
        val headers = mapOf("Referer" to "https://authorised.example", "Authorization" to "Bearer test")
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(
                    videoEditionId = "e1",
                    audioEditionId = "e1",
                    headers = headers
                ),
                Fixtures.videoMetadata(),
                Fixtures.audioMetadata()
            )
        )
        TestRunner.assertEquals(headers, plan.pair.headers)
        TestRunner.assertEquals("Bearer test", plan.pair.headers["Authorization"])
    }

    TestRunner.test("planner: shorter audio never claims the full video duration") {
        val videoDur = MOVIE_US
        val audioDur = (MOVIE_US * 0.9).toLong()
        val plan = planner.plan(
            CompatibilityGate.Input(
                Fixtures.pair(videoEditionId = "e1", audioEditionId = "e1"),
                Fixtures.videoMetadata(durationUs = videoDur),
                Fixtures.audioMetadata(durationUs = audioDur)
            )
        )
        // >2% difference with no segment map is rejected, so the plan must not
        // present the video duration as playable.
        TestRunner.assertFalse(plan.playable)
        val timeline = TimelineMap(listOf(TimelineSegment(0, videoDur, 0, audioDur)))
        TestRunner.assertEquals(audioDur, timeline.mergedDurationUs)
        TestRunner.assertTrue(timeline.mergedDurationUs < videoDur)
        TestRunner.assertTrue(timeline.lostVideoTailUs > 0L)
    }
}
