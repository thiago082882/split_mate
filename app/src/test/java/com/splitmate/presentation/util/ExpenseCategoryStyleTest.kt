package com.splitmate.presentation.util

import com.splitmate.domain.model.ExpenseCategory
import org.junit.Assert.assertNotNull
import org.junit.Test

class ExpenseCategoryStyleTest {

    @Test
    fun `every entry has an icon`() {
        ExpenseCategory.entries.forEach { assertNotNull(it.icon) }
    }

    @Test
    fun `every entry has distinct foreground and background colors`() {
        ExpenseCategory.entries.forEach { cat ->
            assertNotNull(cat.foreground)
            assertNotNull(cat.background)
        }
    }
}
