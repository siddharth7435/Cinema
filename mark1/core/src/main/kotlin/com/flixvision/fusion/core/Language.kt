package com.flixvision.fusion.core

/**
 * BCP-47 language handling for audio-track selection (Mark I, Mode A).
 *
 * Design rule (from the Mark I mission): **never** infer the audio language from
 * a provider label such as `"1080p - HINDI - FVSTREAM"`. Only a real language
 * tag carried by the media metadata is accepted. Free text such as `"hindi"` is
 * therefore deliberately rejected: it is a label, not a language code.
 */
object Language {

    const val HINDI = "hi"
    const val HINDI_ISO639_2 = "hin" // legacy 639-2 code, accepted for compatibility

    enum class Match { EXACT, VARIANT, LEGACY, NONE }

    /** Lower-case, `_` -> `-`, trimmed. Returns null for blank input. */
    fun normalize(tag: String?): String? {
        if (tag.isNullOrBlank()) return null
        val t = tag.trim().replace('_', '-')
        return if (t.isEmpty()) null else t.lowercase()
    }

    /**
     * Match a language tag against Hindi.
     *
     * - `hi`        -> EXACT
     * - `hi-IN`     -> VARIANT
     * - `hi-Latn`   -> VARIANT
     * - `hin`       -> LEGACY
     * - `hindi`     -> NONE  (free text, not a code)
     * - null/blank  -> NONE
     */
    fun matchHindi(rawTag: String?): Match {
        val t = normalize(rawTag) ?: return Match.NONE
        val primary = t.substringBefore('-')
        val hasSubtags = t.contains('-')
        return when {
            primary == HINDI && !hasSubtags -> Match.EXACT
            primary == HINDI && hasSubtags -> Match.VARIANT
            t == HINDI_ISO639_2 -> Match.LEGACY
            else -> Match.NONE
        }
    }

    /** True when the tag is a Hindi code worth selecting. */
    fun isHindi(rawTag: String?): Boolean = matchHindi(rawTag) != Match.NONE

    /** Rank used to choose between several Hindi tracks: lower is better. */
    fun rank(rawTag: String?): Int = when (matchHindi(rawTag)) {
        Match.EXACT -> 0
        Match.VARIANT -> 1
        Match.LEGACY -> 2
        Match.NONE -> Int.MAX_VALUE
    }
}
