package com.splitmate.presentation.util

import com.splitmate.domain.model.Money
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtensionsTest {

    // ── toBRL ──────────────────────────────────────────────────────────────────

    @Test
    fun `toBRL formats integer value`() {
        assertEquals("R$ 100,00", Money(10_000).toBRL())
    }

    @Test
    fun `toBRL formats decimal value with two places`() {
        assertEquals("R$ 49,90", Money(4_990).toBRL())
    }

    @Test
    fun `toBRL formats zero`() {
        assertEquals("R$ 0,00", Money.ZERO.toBRL())
    }

    @Test
    fun `toBRL pads single digit cents`() {
        assertEquals("R$ 0,01", Money(1).toBRL())
    }

    @Test
    fun `toBRL formats large value`() {
        assertEquals("R$ 1.000,00", Money(100_000).toBRL())
        assertEquals("R$ 1.234.567,89", Money(123_456_789).toBRL())
    }

    @Test
    fun `toBRL formats negative value`() {
        assertEquals("R$ -50,00", Money(-5_000).toBRL())
    }

    // ── toFormattedDate ────────────────────────────────────────────────────────

    @Test
    fun `toFormattedDate returns Hoje for timestamp within last 24h`() {
        val recentTimestamp = System.currentTimeMillis() - 3_600_000L
        val result = recentTimestamp.toFormattedDate()
        assertTrue("Expected 'Hoje' prefix but got: $result", result.startsWith("Hoje"))
    }

    @Test
    fun `toFormattedDate returns Ontem for timestamp between 24h and 48h ago`() {
        val yesterdayTimestamp = System.currentTimeMillis() - 26 * 3_600_000L
        val result = yesterdayTimestamp.toFormattedDate()
        assertTrue("Expected 'Ontem' prefix but got: $result", result.startsWith("Ontem"))
    }

    @Test
    fun `toFormattedDate returns uppercase date string for older timestamps`() {
        val oldTimestamp = System.currentTimeMillis() - 10L * 24 * 3_600_000L
        val result = oldTimestamp.toFormattedDate()
        assertFalse("Expected no 'Hoje' for old date", result.startsWith("Hoje"))
        assertFalse("Expected no 'Ontem' for old date", result.startsWith("Ontem"))
        assertEquals(result, result.uppercase())
    }

    @Test
    fun `toFormattedDate Hoje includes time`() {
        val recentTimestamp = System.currentTimeMillis() - 1_000L
        val result = recentTimestamp.toFormattedDate()
        assertTrue("Should contain colon for time: $result", result.contains(":"))
    }

    private fun assertFalse(message: String, condition: Boolean) {
        assertTrue(message, !condition)
    }
}
