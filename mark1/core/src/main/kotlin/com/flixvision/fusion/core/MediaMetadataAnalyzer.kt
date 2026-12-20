package com.flixvision.fusion.core

/**
 * Source of real media metadata.
 *
 * The pure core only defines the contract. The Android layer implements it with
 * Media3 `MetadataRetriever` / `MediaExtractorCompat` (see the `android` module).
 * Implementations must read the container/manifest; they must never infer
 * language, quality or compatibility from a filename or a provider label.
 */
interface MediaMetadataAnalyzer {

    /** Read metadata for one source. Throws [MetadataException] on failure. */
    suspend fun analyze(source: SourceDescriptor): MediaMetadata

    class MetadataException(val url: String, message: String, cause: Throwable? = null) :
        Exception(message, cause)
}

/** Result of analysing a pair. */
data class PairMetadata(
    val video: MediaMetadata,
    val audio: MediaMetadata
)
