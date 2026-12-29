package com.splitmate.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MoneyTest {

    @Test
    fun `parse keeps exact cents`() {
        assertEquals(Money(1), Money.parse("0.01"))
        assertEquals(Money(1_010), Money.parse("10.10"))
        assertEquals(Money(9_999), Money.parse("99.99"))
        assertEquals(Money(101), Money.parse("1.005"))
    }

    @Test
    fun `parse rejects what is not a plain decimal`() {
        listOf("", ".", "abc", "-1", "1e999999999", "1.234.56").forEach { assertNull(it, Money.parse(it)) }
    }

    @Test
    fun `split gives leftover cents to the first shares`() {
        assertEquals(listOf(Money(3_334), Money(3_333), Money(3_333)), Money(10_000).split(3))
        assertEquals(listOf(Money(1), Money.ZERO), Money(1).split(2))
    }

    @Test
    fun `split never loses a cent`() {
        for (cents in 0L..500L) for (people in 1..12) {
            assertEquals(cents, Money(cents).split(people).sumOf { it.cents })
        }
    }

    @Test(expected = IllegalArgumentException::class)
    fun `split rejects zero people`() {
        Money(100).split(0)
    }

    @Test
    fun `tax and discount round once at the end`() {
        assertEquals(Money(9_900), Money(10_000).adjustedBy(taxPercent = 10, discountPercent = 10))
        assertEquals(Money(1), Money(1).adjustedBy(taxPercent = 10, discountPercent = 0))
        assertEquals(Money(5), Money(5).adjustedBy(taxPercent = 10, discountPercent = 10))
        assertEquals(Money.ZERO, Money(20_000).adjustedBy(taxPercent = 10, discountPercent = 100))
    }
}
