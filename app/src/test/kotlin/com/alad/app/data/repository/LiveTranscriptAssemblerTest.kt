package com.alad.app.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LiveTranscriptAssemblerTest {
    @Test fun cumulativeSnapshotReplacesCurrentTurn() {
        assertEquals("hello world", LiveTranscriptAssembler.append("hello", "hello world"))
    }

    @Test fun shorterStalePrefixIsIgnored() {
        assertNull(LiveTranscriptAssembler.append("hello world", "hello"))
    }

    @Test fun genuineRepeatedPhraseIsPreserved() {
        assertEquals("go go", LiveTranscriptAssembler.append("go", "go"))
    }

    @Test fun punctuationDoesNotGetAnExtraSpace() {
        assertEquals("hello,", LiveTranscriptAssembler.append("hello", ","))
    }
}
