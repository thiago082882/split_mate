package com.splitmate.presentation.util

import com.splitmate.domain.model.ExpenseCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ExpenseCategoryTextTest {

    @Test
    fun `fromLabel returns correct category for exact label`() {
        assertEquals(ExpenseCategory.FOOD,      ExpenseCategory.fromLabel("Comida"))
        assertEquals(ExpenseCategory.BAR,       ExpenseCategory.fromLabel("Bar"))
        assertEquals(ExpenseCategory.TRANSPORT, ExpenseCategory.fromLabel("Transporte"))
        assertEquals(ExpenseCategory.TRAVEL,    ExpenseCategory.fromLabel("Viagem"))
        assertEquals(ExpenseCategory.SHOPPING,  ExpenseCategory.fromLabel("Compras"))
        assertEquals(ExpenseCategory.HOME,      ExpenseCategory.fromLabel("Casa"))
        assertEquals(ExpenseCategory.HEALTH,    ExpenseCategory.fromLabel("Saúde"))
        assertEquals(ExpenseCategory.EDUCATION, ExpenseCategory.fromLabel("Educação"))
        assertEquals(ExpenseCategory.LEISURE,   ExpenseCategory.fromLabel("Lazer"))
        assertEquals(ExpenseCategory.GIFT,      ExpenseCategory.fromLabel("Presente"))
    }

    @Test
    fun `fromLabel is case insensitive`() {
        assertEquals(ExpenseCategory.FOOD, ExpenseCategory.fromLabel("COMIDA"))
        assertEquals(ExpenseCategory.FOOD, ExpenseCategory.fromLabel("comida"))
        assertEquals(ExpenseCategory.BAR,  ExpenseCategory.fromLabel("BAR"))
    }

    @Test
    fun `fromLabel returns null for unknown label`() {
        assertNull(ExpenseCategory.fromLabel("Desconhecido"))
        assertNull(ExpenseCategory.fromLabel(""))
        assertNull(ExpenseCategory.fromLabel("random"))
    }

    @Test
    fun `every entry has non-blank label and emoji`() {
        ExpenseCategory.entries.forEach { cat ->
            assertTrue("label should not be blank for $cat", cat.label.isNotBlank())
            assertTrue("emoji should not be blank for $cat", cat.emoji.isNotBlank())
        }
    }

    @Test
    fun `all entries are reachable via fromLabel`() {
        ExpenseCategory.entries.forEach { cat ->
            assertNotNull(
                "fromLabel should find ${cat.label}",
                ExpenseCategory.fromLabel(cat.label)
            )
        }
    }

    private fun assertTrue(message: String, condition: Boolean) {
        org.junit.Assert.assertTrue(message, condition)
    }
}
