package com.splitmate.data.local.entity

import com.splitmate.domain.model.Money
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.util.TestFixtures
import org.junit.Assert.assertEquals
import org.junit.Test

class ExpenseEntityMapperTest {

    @Test
    fun `toDomain maps all fields correctly`() {
        val entity = TestFixtures.expenseEntity(
            id              = 42L,
            name            = "Almoço",
            category        = ExpenseCategory.FOOD.name,
            totalAmountCents     = 8_000L,
            perPersonAmountCents = 4_000L,
            people          = 2,
            discount        = 5,
            tax             = 10,
            timestamp       = 999L
        )

        val domain = entity.toDomain()

        assertEquals(42L, domain.id)
        assertEquals("Almoço", domain.name)
        assertEquals(ExpenseCategory.FOOD, domain.category)
        assertEquals(Money(8_000), domain.totalAmount)
        assertEquals(Money(4_000), domain.perPersonAmount)
        assertEquals(2, domain.people)
        assertEquals(5, domain.discount)
        assertEquals(10, domain.tax)
        assertEquals(999L, domain.timestamp)
    }

    @Test
    fun `toDomain uses FOOD as default for unknown category string`() {
        val entity = TestFixtures.expenseEntity(category = "CATEGORIA_INEXISTENTE")
        assertEquals(ExpenseCategory.FOOD, entity.toDomain().category)
    }

    @Test
    fun `toEntity maps all fields correctly`() {
        val domain = TestFixtures.expense(
            id              = 7L,
            name            = "Pizza",
            category        = ExpenseCategory.BAR,
            totalAmount     = Money(12_000),
            perPersonAmount = Money(3_000),
            people          = 4,
            discount        = 10,
            tax             = 5,
            timestamp       = 123456L
        )

        val entity = domain.toEntity()

        assertEquals(7L, entity.id)
        assertEquals("Pizza", entity.name)
        assertEquals(ExpenseCategory.BAR.name, entity.category)
        assertEquals(12_000L, entity.totalAmountCents)
        assertEquals(3_000L, entity.perPersonAmountCents)
        assertEquals(4, entity.people)
        assertEquals(10, entity.discount)
        assertEquals(5, entity.tax)
        assertEquals(123456L, entity.timestamp)
    }

    @Test
    fun `roundtrip domain toEntity toDomain preserves data`() {
        val original = TestFixtures.expense(
            id              = 3L,
            category        = ExpenseCategory.TRAVEL,
            totalAmount     = Money(99_999),
            perPersonAmount = Money(33_333)
        )
        val roundtrip = original.toEntity().toDomain()

        assertEquals(original.id, roundtrip.id)
        assertEquals(original.category, roundtrip.category)
        assertEquals(original.totalAmount, roundtrip.totalAmount)
        assertEquals(original.perPersonAmount, roundtrip.perPersonAmount)
    }

    @Test
    fun `toDomain maps every ExpenseCategory correctly`() {
        ExpenseCategory.entries.forEach { cat ->
            val entity = TestFixtures.expenseEntity(category = cat.name)
            assertEquals(cat, entity.toDomain().category)
        }
    }
}
