package com.alad.app.core.network

import org.junit.Assert.assertTrue
import org.junit.Test

class ArabicDialectInstructionsTest {
    @Test fun iraqiSelectionRequestsIraqiOnly() {
        val prompt = ArabicDialectInstructions.forDialect("Iraqi Arabic")
        assertTrue(prompt.contains("Iraqi Arabic"))
        assertTrue(prompt.contains("اللهجة العراقية"))
    }

    @Test fun blankSelectionDefaultsToModernStandardArabic() {
        assertTrue(ArabicDialectInstructions.forDialect("").contains("Modern Standard Arabic"))
    }

    @Test fun hassaniyaSelectionIsRecognized() {
        assertTrue(ArabicDialectInstructions.forDialect("Hassaniya Arabic").contains("Hassaniya"))
    }
}
