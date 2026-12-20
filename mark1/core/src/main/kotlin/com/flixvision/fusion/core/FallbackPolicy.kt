package com.flixvision.fusion.core

/**
 * Fallback decisions. Normal playback must never be sacrificed for fusion.
 */
class FallbackPolicy {

    enum class FailureKind {
        AUDIO_LOAD_FAILED,
        AUDIO_DECODE_FAILED,
        SYNC_UNRELIABLE,
        SOURCE_UNAVAILABLE,
        METADATA_FAILED,
        COMPATIBILITY_REJECTED,
        DRM_ERROR
    }

    enum class FallbackAction {
        /** Revert to the original audio track inside the same source. */
        RESTORE_ORIGINAL_AUDIO,

        /** Drop fusion and play the video source exactly as before. */
        SINGLE_SOURCE_PLAYBACK,

        /** Metadata could not be read; retry once, then fall back. */
        RETRY_METADATA,

        /** Nothing playable; surface a message through the existing UI. */
        ABORT_WITH_MESSAGE
    }

    data class Decision(
        val action: FallbackAction,
        /** Key for a user-facing string; the Android layer owns the text. */
        val messageKey: String,
        val reason: String
    )

    fun decide(kind: FailureKind, detail: String = ""): Decision {
        val reason = if (detail.isBlank()) kind.name else "${kind.name}: $detail"
        return when (kind) {
            FailureKind.AUDIO_LOAD_FAILED ->
                Decision(FallbackAction.RESTORE_ORIGINAL_AUDIO, "fusion_audio_load_failed", reason)
            FailureKind.AUDIO_DECODE_FAILED ->
                Decision(FallbackAction.RESTORE_ORIGINAL_AUDIO, "fusion_audio_decode_failed", reason)
            FailureKind.SYNC_UNRELIABLE ->
                Decision(FallbackAction.RESTORE_ORIGINAL_AUDIO, "fusion_sync_unreliable", reason)
            FailureKind.SOURCE_UNAVAILABLE ->
                Decision(FallbackAction.SINGLE_SOURCE_PLAYBACK, "fusion_source_unavailable", reason)
            FailureKind.METADATA_FAILED ->
                Decision(FallbackAction.RETRY_METADATA, "fusion_metadata_failed", reason)
            FailureKind.COMPATIBILITY_REJECTED ->
                Decision(FallbackAction.SINGLE_SOURCE_PLAYBACK, "fusion_incompatible", reason)
            FailureKind.DRM_ERROR ->
                Decision(FallbackAction.ABORT_WITH_MESSAGE, "fusion_drm_error", reason)
        }
    }
}
