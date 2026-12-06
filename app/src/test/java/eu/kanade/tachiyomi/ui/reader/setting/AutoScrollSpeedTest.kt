package eu.kanade.tachiyomi.ui.reader.setting

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AutoScrollSpeedTest {

    @Test
    fun `slowest and fastest speeds take 30 and 1_5 seconds a screen`() {
        val speeds = ReaderPreferences.AUTO_SCROLL_SPEEDS
        assertEquals(30f, ReaderPreferences.autoScrollSecondsPerScreen(speeds.first), 0.001f)
        assertEquals(1.5f, ReaderPreferences.autoScrollSecondsPerScreen(speeds.last), 0.001f)
    }

    @Test
    fun `each speed is faster than the one before by the same ratio`() {
        val seconds = ReaderPreferences.AUTO_SCROLL_SPEEDS.map(ReaderPreferences::autoScrollSecondsPerScreen)
        val ratios = seconds.zipWithNext { slower, faster -> slower / faster }
        assertTrue(ratios.all { it > 1f })
        ratios.forEach { assertEquals(ratios.first(), it, 0.001f) }
    }
}
