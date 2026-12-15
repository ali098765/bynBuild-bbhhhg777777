package com.alad.app.data.repository

/** Merges cumulative transcription snapshots and incremental chunks without
 * dropping genuine consecutive repeated words/phrases. */
internal object LiveTranscriptAssembler {
    fun append(current: String, incoming: String): String? {
        val next = incoming.trim()
        if (next.isEmpty()) return null
        if (current.isEmpty()) return next

        // Gemini may send a longer cumulative snapshot of the current turn.
        if (next.length > current.length && next.startsWith(current, ignoreCase = true)) return next
        // Ignore a stale shorter prefix snapshot, but do not suppress a repeated
        // suffix: "go" followed by "go" can be a real spoken repetition.
        if (current.length > next.length && current.startsWith(next, ignoreCase = true)) return null

        val separator = if (
            current.endsWith(" ") || next.startsWith(" ") ||
            next.startsWith(",") || next.startsWith(".") ||
            next.startsWith("!") || next.startsWith("?") ||
            next.startsWith("،") || next.startsWith("؟")
        ) "" else " "
        return current + separator + next
    }
}

