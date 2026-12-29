package com.splitmate.presentation.scanner

import com.splitmate.domain.model.Money
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScannerContractStateTest {

    // ── adjustedTotal ──────────────────────────────────────────────────────────

    @Test
    fun `adjustedTotal returns zero when detectedValue is null`() {
        val state = ScannerContract.State(detectedValue = null)
        assertEquals(Money(0), state.adjustedTotal)
    }

    @Test
    fun `adjustedTotal with no tax no discount equals detectedValue`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), tax = 0, discount = 0)
        assertEquals(Money(10_000), state.adjustedTotal)
    }

    @Test
    fun `adjustedTotal with 10 percent tax`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), tax = 10, discount = 0)
        assertEquals(Money(11_000), state.adjustedTotal)
    }

    @Test
    fun `adjustedTotal with 20 percent discount`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), tax = 0, discount = 20)
        assertEquals(Money(8_000), state.adjustedTotal)
    }

    @Test
    fun `adjustedTotal applies tax then discount`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), tax = 10, discount = 10)
        assertEquals(Money(9_900), state.adjustedTotal)
    }

    @Test
    fun `adjustedTotal with 100 percent discount is zero`() {
        val state = ScannerContract.State(detectedValue = Money(20_000), tax = 0, discount = 100)
        assertEquals(Money(0), state.adjustedTotal)
    }

    // ── calculatedPerPerson ────────────────────────────────────────────────────

    @Test
    fun `calculatedPerPerson divides total evenly`() {
        val state = ScannerContract.State(detectedValue = Money(12_000), people = 3, tax = 0, discount = 0)
        assertEquals(Money(4_000), state.calculatedPerPerson)
    }

    @Test
    fun `calculatedPerPerson for single person equals adjustedTotal`() {
        val state = ScannerContract.State(detectedValue = Money(7_500), people = 1, tax = 0, discount = 0)
        assertEquals(Money(7_500), state.calculatedPerPerson)
    }

    @Test
    fun `calculatedPerPerson is zero when people is zero`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), people = 0)
        assertEquals(Money(0), state.calculatedPerPerson)
    }

    @Test
    fun `calculatedPerPerson is zero when no detectedValue`() {
        val state = ScannerContract.State(detectedValue = null, people = 4)
        assertEquals(Money(0), state.calculatedPerPerson)
    }

    @Test
    fun `calculatedPerPerson rounds the leftover cent up`() {
        val state = ScannerContract.State(detectedValue = Money(10_000), people = 3, tax = 0, discount = 0)
        assertEquals(Money(3_334), state.calculatedPerPerson)
    }

    // ── default values ─────────────────────────────────────────────────────────

    @Test
    fun `default state is scanning with sheet not visible`() {
        val state = ScannerContract.State()
        assertTrue(state.isScanning)
        assertFalse(state.isSheetVisible)
        assertFalse(state.isManualInputMode)
        assertFalse(state.isSaving)
        assertEquals(2, state.people)
        assertEquals(0, state.tax)
        assertEquals(0, state.discount)
    }
}
