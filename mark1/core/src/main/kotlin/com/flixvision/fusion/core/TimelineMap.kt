package com.flixvision.fusion.core

import kotlin.math.abs
import kotlin.math.roundToLong

/**
 * Piecewise-affine alignment between a video timeline and an audio timeline.
 *
 *   audioTime = (videoTime - videoStartUs) * rate + audioStartUs
 *
 * A single constant offset is only the degenerate case (one segment, rate 1.0).
 * Different cuts, PAL speed-up and inserted segments all need several segments.
 *
 * Duration semantics are deliberately explicit and match the verified Media3
 * behaviour: `MergingMediaSource(clipDurations = true)` limits the merged
 * timeline to the **shortest** child. This map therefore reports
 * `mergedDurationUs = min(video, audio)` and does NOT claim that a runtime
 * difference is "fixed" — the tail of the longer source is lost. Keeping the
 * full video while padding a shorter audio track requires a custom Media3
 * `MediaSource`, which is not part of Mark I (see docs/TEST_RESULTS.md).
 *
 * Pure JVM: no Media3 types, so the maths is unit-testable.
 */
class TimelineMap(val segments: List<TimelineSegment>) {

    init {
        require(segments.isNotEmpty()) { "TimelineMap needs at least one segment" }
    }

    val videoExtentUs: Long
        get() = segments.last().videoEndUs - segments.first().videoStartUs

    val audioExtentUs: Long
        get() = segments.last().audioEndUs - segments.first().audioStartUs

    /**
     * Duration the merged timeline will actually have under Media3's
     * `clipDurations = true` semantics: the shorter of the two extents.
     */
    val mergedDurationUs: Long
        get() = kotlin.math.min(videoExtentUs, audioExtentUs)

    /** Positive when the audio is shorter than the video and its tail is lost. */
    val lostAudioTailUs: Long get() = audioExtentUs - mergedDurationUs

    /** Positive when the video is shorter than the audio and its tail is lost. */
    val lostVideoTailUs: Long get() = videoExtentUs - mergedDurationUs

    /** Map a video position to an audio position, or null when outside the map. */
    fun audioTimeForVideoTime(videoUs: Long): Long? {
        val s = segmentForVideo(videoUs) ?: return null
        return (s.audioStartUs + (videoUs - s.videoStartUs) * s.rate()).roundToLong()
    }

    /** Inverse of [audioTimeForVideoTime]. */
    fun videoTimeForAudioTime(audioUs: Long): Long? {
        val s = segmentForAudio(audioUs) ?: return null
        val rate = s.rate()
        if (rate == 0.0) return null
        return (s.videoStartUs + (audioUs - s.audioStartUs) / rate).roundToLong()
    }

    /** True when every video position in [0, mergedDurationUs) is covered. */
    fun coversMergedDuration(): Boolean {
        val first = segments.first().videoStartUs
        val last = segments.last().videoEndUs
        return first <= 0L && last >= mergedDurationUs
    }

    /** Structural validation. Empty list means the map is sound. */
    fun validate(): List<String> {
        val errors = mutableListOf<String>()
        if (segments.isEmpty()) {
            errors += "no segments"
            return errors
        }
        if (segments.first().videoStartUs != 0L) {
            errors += "first segment must start at video 0 (was ${segments.first().videoStartUs})"
        }
        for (i in segments.indices) {
            val s = segments[i]
            if (s.videoEndUs <= s.videoStartUs) errors += "segment $i has non-positive video duration"
            if (s.audioEndUs <= s.audioStartUs) errors += "segment $i has non-positive audio duration"
            if (i > 0) {
                val p = segments[i - 1]
                if (s.videoStartUs != p.videoEndUs) {
                    errors += "segment $i video range is not contiguous with segment ${i - 1}"
                }
                if (s.audioStartUs < p.audioEndUs) {
                    errors += "segment $i audio range overlaps segment ${i - 1}"
                }
            }
        }
        return errors
    }

    private fun segmentForVideo(videoUs: Long): TimelineSegment? =
        segments.firstOrNull { videoUs >= it.videoStartUs && videoUs < it.videoEndUs }
            ?: segments.lastOrNull { videoUs == it.videoEndUs }

    private fun segmentForAudio(audioUs: Long): TimelineSegment? =
        segments.firstOrNull { audioUs >= it.audioStartUs && audioUs < it.audioEndUs }
            ?: segments.lastOrNull { audioUs == it.audioEndUs }

    companion object {
        /** A constant offset: the common case, expressed as a one-segment map. */
        fun constant(offsetUs: Long, durationUs: Long): TimelineMap {
            require(durationUs > 0) { "durationUs must be positive" }
            return TimelineMap(
                listOf(TimelineSegment(0, durationUs, offsetUs, offsetUs + durationUs))
            )
        }

        /** Build a map from aligned anchor pairs; each pair becomes a segment. */
        fun fromAnchors(anchors: List<Pair<Long, Long>>, durationUs: Long): TimelineMap {
            require(anchors.size >= 2) { "at least two anchors are required" }
            require(anchors.first().first == 0L) { "first anchor must be at video 0" }
            val sorted = anchors.sortedBy { it.first }
            val segs = mutableListOf<TimelineSegment>()
            for (i in 0 until sorted.size - 1) {
                val (v0, a0) = sorted[i]
                val (v1, a1) = sorted[i + 1]
                segs += TimelineSegment(v0, v1, a0, a1)
            }
            val last = sorted.last()
            if (last.first < durationUs) {
                // Extend the final anchor's rate rather than assuming 1.0.
                val tailVideo = durationUs - last.first
                val lastRate = segs.last().rate()
                val tailAudio = (tailVideo * lastRate).roundToLong()
                segs += TimelineSegment(last.first, durationUs, last.second, last.second + tailAudio)
            }
            return TimelineMap(segs)
        }
    }
}

/** One affine piece of a [TimelineMap]. */
data class TimelineSegment(
    val videoStartUs: Long,
    val videoEndUs: Long,
    val audioStartUs: Long,
    val audioEndUs: Long
) {
    fun rate(): Double {
        val v = (videoEndUs - videoStartUs).toDouble()
        val a = (audioEndUs - audioStartUs).toDouble()
        return if (v == 0.0) 0.0 else a / v
    }

    /** Absolute A/V offset at the start of this segment. */
    fun offsetUs(): Long = audioStartUs - videoStartUs
}

/** Absolute difference between two offsets, in microseconds. */
fun offsetDeltaUs(a: Long, b: Long): Long = abs(a - b)
