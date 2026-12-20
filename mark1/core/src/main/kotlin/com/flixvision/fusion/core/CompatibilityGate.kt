package com.flixvision.fusion.core

import kotlin.math.abs

/**
 * Compatibility gate for separate audio/video pairs (Mark I, Mode B).
 *
 * Tiers:
 *   T1 - directly compatible (same edition, no correction needed)
 *   T2 - compatible after a correction that playback can apply
 *   T3 - requires reliable segment-level timeline information
 *   T4 - incompatible, or insufficient evidence -> never merge
 *
 * Hard rules (Mark I.1):
 *  - the gate never silently merges different editions;
 *  - missing evidence is never treated as compatibility;
 *  - a correction is only accepted when the playback path can actually apply
 *    it. [Report.playbackReady] is false for every pair that needs a correction
 *    this build cannot perform, and the Android session refuses those pairs.
 *
 * Corrections that `MergingMediaSource` cannot perform (an arbitrary initial
 * offset, a segment map, resampling, codec transcoding) are therefore **rejected**
 * rather than silently ignored.
 */
class CompatibilityGate(
    private val supportedAudioCodecs: Set<String> = DEFAULT_SUPPORTED_AUDIO,
    private val unsupportedAudioCodecs: Set<String> = DEFAULT_UNSUPPORTED_AUDIO,
    /** |dv| / duration below this is "no correction needed". */
    private val tightToleranceFrac: Float = 0.005f,
    /** |dv| / duration above this needs a segment map. */
    private val correctionToleranceFrac: Float = 0.02f
) {

    enum class Tier { T1, T2, T3, T4 }

    enum class Correction {
        /** A constant A/V shift. NOT supported by MergingMediaSource. */
        CONSTANT_OFFSET,
        /** Clip the merged timeline to the shorter child (supported). */
        CLIP,
        /** Sample-rate conversion (not implemented in this build). */
        RESAMPLE,
        /** Segment-level timeline (not implemented in this build). */
        SEGMENT_MAP,
        /** Confidence downgrade only; never blocks playback. */
        EDITION_CHECK,
        /** Codec support could not be verified. */
        CODEC_SUPPORT;

        /**
         * True when the supported playback path cannot apply this correction.
         * Only [CLIP] and [EDITION_CHECK] are safe; everything else blocks.
         */
        val blocksPlayback: Boolean get() = this != CLIP && this != EDITION_CHECK
    }

    enum class RecommendedMode { MODE_A, MODE_B, REJECT }

    data class Report(
        val tier: Tier,
        val reasons: List<String>,
        val confidence: Float,
        val requiredCorrections: List<Correction>,
        val recommendedMode: RecommendedMode
    ) {
        val acceptable: Boolean get() = tier != Tier.T4

        /**
         * True only when playback can reproduce this pair with the supported
         * Media3 path:
         *  - T1 always;
         *  - T2 only when every correction it needs is one playback can apply
         *    (a pure duration clip, handled by `clipDurations = true`);
         *  - T3/T4 never.
         */
        val playbackReady: Boolean
            get() = (tier == Tier.T1 || tier == Tier.T2) &&
                requiredCorrections.none { it.blocksPlayback }
    }

    data class Input(
        val pair: FusionPair,
        val videoMetadata: MediaMetadata,
        val audioMetadata: MediaMetadata
    )

    fun evaluate(input: Input): Report {
        val pair = input.pair
        val video = input.videoMetadata
        val audio = input.audioMetadata
        val reasons = mutableListOf<String>()
        val corrections = mutableListOf<Correction>()
        var confidence = 1.0f
        var tier = Tier.T1

        // ---- hard gates -------------------------------------------------
        if (!pair.authorised) {
            return reject("source is not authorised for this application", confidence)
        }
        if (Language.matchHindi(pair.requestedAudioLanguage) == Language.Match.NONE) {
            return reject("requested audio language '${pair.requestedAudioLanguage}' is not Hindi", confidence)
        }

        // DRM on either side is a hard refusal: merging a clear separate source
        // with protected media would require decryption.
        if (audio.hasDrm) {
            return reject("audio source is DRM-protected; separate-source merge would require decryption", confidence)
        }
        if (!pair.audioInManifest && video.hasDrm) {
            return reject(
                "video is DRM-protected and audio is a separate source; merging would require decryption",
                confidence
            )
        }

        // ---- edition identity -------------------------------------------
        val vEdition = pair.videoEditionId
        val aEdition = pair.audioEditionId
        if (vEdition != null && aEdition != null && vEdition != aEdition) {
            return reject(
                "video edition '$vEdition' and audio edition '$aEdition' are different cuts",
                confidence
            )
        }
        val editionId = pair.edition?.editionId
        if (editionId == null && vEdition == null && aEdition == null) {
            // Confidence downgrade only: timing equality can still support T1.
            corrections += Correction.EDITION_CHECK
            confidence *= 0.85f
            reasons += "edition/cut identifier missing; equality inferred from timing only"
        }

        // ---- separate-source language -----------------------------------
        if (!pair.audioInManifest) {
            val langMatch = Language.matchHindi(audio.languageTag)
            if (langMatch == Language.Match.NONE) {
                if (audio.hasLanguageMetadata) {
                    return reject("audio language '${audio.languageTag}' is not Hindi", confidence)
                }
                return reject(
                    "audio language metadata is missing; refusing to pair on a label",
                    confidence * 0.5f
                )
            }
        }

        // ---- codec support ----------------------------------------------
        val audioCodec = normalizeCodec(audio.audioCodec)
        if (audioCodec == null) {
            tier = worst(tier, Tier.T3)
            corrections += Correction.CODEC_SUPPORT
            confidence *= 0.7f
            reasons += "audio codec unknown; device support unverified"
        } else if (audioCodec in unsupportedAudioCodecs) {
            return reject("audio codec '$audioCodec' is not supported by the target devices", confidence)
        } else if (audioCodec !in supportedAudioCodecs) {
            tier = worst(tier, Tier.T3)
            corrections += Correction.CODEC_SUPPORT
            confidence *= 0.8f
            reasons += "audio codec '$audioCodec' is not in the verified supported set"
        }

        // ---- duration ----------------------------------------------------
        val vDur = video.durationUs
        val aDur = audio.durationUs
        if (vDur == null || aDur == null || vDur <= 0L || aDur <= 0L) {
            tier = worst(tier, Tier.T3)
            corrections += Correction.SEGMENT_MAP
            confidence *= 0.6f
            reasons += "duration metadata missing; cannot prove runtime equality"
        } else {
            val deltaFrac = abs(vDur - aDur).toDouble() / vDur.toDouble()
            when {
                deltaFrac > correctionToleranceFrac -> {
                    if (pair.timeline != null && pair.timeline.validate().isEmpty()) {
                        tier = worst(tier, Tier.T3)
                        corrections += Correction.SEGMENT_MAP
                        reasons += "runtime differs by ${(deltaFrac * 100).toInt()}%; segment map required"
                    } else {
                        return reject(
                            "runtime differs by ${(deltaFrac * 100).toInt()}% and no valid segment map is available",
                            confidence * 0.7f
                        )
                    }
                }
                deltaFrac > tightToleranceFrac -> {
                    tier = worst(tier, Tier.T2)
                    // clipDurations=true limits the merged timeline to the shorter side.
                    corrections += Correction.CLIP
                    reasons += "runtime differs by ${(deltaFrac * 100).toInt()}%; " +
                        "merged timeline will be clipped to the shorter side"
                }
            }
        }

        // ---- initial offset ---------------------------------------------
        // MergingMediaSource has no initial-offset parameter: adjustPeriodTimeOffsets
        // aligns period *starts*, it cannot apply an arbitrary A/V shift. Refuse.
        if (pair.initialOffsetUs != null && pair.initialOffsetUs != 0L) {
            return reject(
                "constant A/V offset of ${pair.initialOffsetUs}us is not supported by MergingMediaSource; refusing to guess",
                confidence * 0.7f
            )
        }

        // ---- frame rate --------------------------------------------------
        val vFps = video.frameRate
        val eFps = pair.edition?.frameRate
        if (vFps != null && eFps != null && vFps > 0f) {
            val ratio = kotlin.math.max(vFps, eFps) / kotlin.math.min(vFps, eFps)
            if (ratio > 1.01f) {
                if (pair.timeline != null && pair.timeline.validate().isEmpty()) {
                    tier = worst(tier, Tier.T3)
                    corrections += Correction.SEGMENT_MAP
                    reasons += "frame rate differs (video $vFps vs edition $eFps); segment map required"
                } else {
                    return reject(
                        "frame rate differs (video $vFps vs edition $eFps) and no segment map is available",
                        confidence * 0.7f
                    )
                }
            }
        }

        // ---- sample rate / channels -------------------------------------
        if (audio.sampleRateHz != null && audio.sampleRateHz > 0) {
            if (audio.sampleRateHz != 48000) {
                tier = worst(tier, Tier.T2)
                corrections += Correction.RESAMPLE
                reasons += "audio sample rate ${audio.sampleRateHz} Hz needs resampling to 48 kHz"
            }
        }

        // ---- inserted segments ------------------------------------------
        val asymmetric = pair.insertedSegments.filter {
            it.presentInVideo != it.presentInAudio && it.authoritative
        }
        if (asymmetric.isNotEmpty()) {
            if (pair.timeline != null && pair.timeline.validate().isEmpty()) {
                tier = worst(tier, Tier.T3)
                corrections += Correction.SEGMENT_MAP
                reasons += "${asymmetric.size} inserted segment(s) differ between video and audio"
            } else {
                return reject(
                    "${asymmetric.size} inserted segment(s) differ between video and audio and no segment map is available",
                    confidence * 0.7f
                )
            }
        }

        // ---- timeline sanity --------------------------------------------
        if (pair.timeline != null) {
            val errors = pair.timeline.validate()
            if (errors.isNotEmpty()) {
                return reject("timeline map is invalid: ${errors.first()}", confidence * 0.6f)
            }
        }

        if (reasons.isEmpty()) reasons += "metadata consistent; no correction required"
        val mode = when {
            pair.audioInManifest -> RecommendedMode.MODE_A
            tier == Tier.T4 -> RecommendedMode.REJECT
            else -> RecommendedMode.MODE_B
        }
        return Report(tier, reasons, confidence.coerceIn(0f, 1f), corrections.distinct(), mode)
    }

    private fun reject(reason: String, confidence: Float): Report =
        Report(Tier.T4, listOf(reason), confidence.coerceIn(0f, 1f), emptyList(), RecommendedMode.REJECT)

    private fun worst(a: Tier, b: Tier): Tier = if (b.ordinal > a.ordinal) b else a

    companion object {
        val DEFAULT_SUPPORTED_AUDIO = setOf(
            "mp4a-latm", "aac", "mpeg", "mp3", "ac3", "eac3", "opus", "vorbis", "flac", "raw", "pcm"
        )
        val DEFAULT_UNSUPPORTED_AUDIO = setOf("vnd.dts", "dts", "truehd", "dts-hd", "mlp")

        fun normalizeCodec(mimeOrCodec: String?): String? {
            if (mimeOrCodec.isNullOrBlank()) return null
            return mimeOrCodec.trim().lowercase()
                .removePrefix("audio/")
                .removePrefix("video/")
        }
    }
}
