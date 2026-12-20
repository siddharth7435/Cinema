package com.flixvision.fusion.core

import kotlin.math.abs
import kotlin.math.roundToLong

/**
 * Drift monitoring policy for fused playback.
 *
 * The thresholds below are **design targets**, not measured values: no Android
 * TV device was available in this environment. They are expressed in
 * microseconds of A/V error and are intended to sit inside the perceptibility
 * window described by ITU-R BT.1359 (±60 ms).
 */
class SyncPolicy(
    val warnUs: Long = 40_000L,
    val resyncUs: Long = 80_000L,
    val fallbackUs: Long = 150_000L,
    val maxConsecutiveResyncFailures: Int = 3
) {
    enum class SyncStatus { ALIGNED, DRIFTING, RESYNC, FAILED }

    enum class SyncAction { NONE, RESAMPLE, MICRO_SEEK, FALLBACK }

    data class Decision(
        val action: SyncAction,
        val status: SyncStatus,
        val reason: String
    )

    /**
     * Decide what to do given the current measured A/V error and how many
     * consecutive resync attempts have already failed.
     */
    fun evaluate(avErrorUs: Long, consecutiveResyncFailures: Int = 0): Decision {
        val e = abs(avErrorUs)
        return when {
            e >= fallbackUs || consecutiveResyncFailures >= maxConsecutiveResyncFailures ->
                Decision(SyncAction.FALLBACK, SyncStatus.FAILED, "A/V error ${e}us exceeds fallback threshold")
            e >= resyncUs ->
                Decision(SyncAction.MICRO_SEEK, SyncStatus.RESYNC, "A/V error ${e}us exceeds resync threshold")
            e >= warnUs ->
                Decision(SyncAction.RESAMPLE, SyncStatus.DRIFTING, "A/V error ${e}us exceeds drift warning")
            else ->
                Decision(SyncAction.NONE, SyncStatus.ALIGNED, "A/V error ${e}us within tolerance")
        }
    }

    /**
     * Estimate drift in parts-per-million from two successive error readings.
     * Returns 0 when the elapsed time is not positive.
     */
    fun estimateDriftPpm(previousErrorUs: Long, currentErrorUs: Long, elapsedUs: Long): Long {
        if (elapsedUs <= 0L) return 0L
        val delta = currentErrorUs - previousErrorUs
        return (delta.toDouble() / elapsedUs.toDouble() * 1_000_000.0).roundToLong()
    }

    /** True when the estimated drift is large enough to require correction. */
    fun driftRequiresCorrection(driftPpm: Long): Boolean = abs(driftPpm) >= 1_000L
}
