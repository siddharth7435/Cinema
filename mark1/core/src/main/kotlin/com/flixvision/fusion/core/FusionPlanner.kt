package com.flixvision.fusion.core

/**
 * Turns a candidate pair into a concrete plan, or a rejection.
 *
 * The planner never invents a mode: if the audio is already inside the video
 * manifest it is Mode A; otherwise it is Mode B and only if the compatibility
 * gate accepts the pair.
 */
class FusionPlanner(
    private val gate: CompatibilityGate = CompatibilityGate(),
    private val fallbackPolicy: FallbackPolicy = FallbackPolicy()
) {

    enum class Mode { MODE_A, MODE_B, REJECT }

    data class Plan(
        val mode: Mode,
        val report: CompatibilityGate.Report,
        val timeline: TimelineMap?,
        val corrections: List<CompatibilityGate.Correction>,
        val fallback: FallbackPolicy.Decision?,
        val pairId: String,
        /** The pair as planned, including the headers that must reach both sources. */
        val pair: FusionPair
    ) {
        /**
         * True only when the pair can actually be played by the supported
         * Media3 path. A rejected pair, and any pair that needs a correction
         * playback cannot apply, is NOT playable — it must fall back.
         */
        val playable: Boolean get() = mode != Mode.REJECT && report.playbackReady
    }

    fun plan(input: CompatibilityGate.Input): Plan {
        val report = gate.evaluate(input)
        val pair = input.pair

        if (report.tier == CompatibilityGate.Tier.T4) {
            return Plan(
                mode = Mode.REJECT,
                report = report,
                timeline = null,
                corrections = report.requiredCorrections,
                fallback = fallbackPolicy.decide(
                    FallbackPolicy.FailureKind.COMPATIBILITY_REJECTED,
                    report.reasons.firstOrNull() ?: ""
                ),
                pairId = pair.id,
                pair = pair
            )
        }

        val mode = when {
            pair.audioInManifest -> Mode.MODE_A
            else -> Mode.MODE_B
        }

        val timeline = when (mode) {
            Mode.MODE_A -> null
            else -> pair.timeline ?: TimelineMap.constant(
                offsetUs = pair.initialOffsetUs ?: 0L,
                durationUs = input.videoMetadata.durationUs ?: input.audioMetadata.durationUs ?: 0L
            )
        }

        return Plan(
            mode = mode,
            report = report,
            timeline = timeline,
            corrections = report.requiredCorrections,
            fallback = null,
            pairId = pair.id,
            pair = pair
        )
    }
}
