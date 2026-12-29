package com.splitmate.util

import com.splitmate.domain.model.Money
import com.splitmate.presentation.util.label
import com.splitmate.data.local.entity.ExpenseEntity
import com.splitmate.data.local.entity.NotificationEntity
import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.model.Expense
import com.splitmate.domain.model.ExpenseCategory

object AndroidTestFixtures {

    fun expense(
        id: Long = 0L,
        name: String = "Jantar",
        category: ExpenseCategory = ExpenseCategory.FOOD,
        totalAmount: Money = Money(10_000),
        perPersonAmount: Money = Money(5_000),
        people: Int = 2,
        discount: Int = 0,
        tax: Int = 0,
        timestamp: Long = System.currentTimeMillis()
    ) = Expense(
        id              = id,
        name            = name,
        category        = category,
        totalAmount     = totalAmount,
        perPersonAmount = perPersonAmount,
        people          = people,
        discount        = discount,
        tax             = tax,
        timestamp       = timestamp
    )

    fun expenseEntity(
        id: Long = 0L,
        name: String = "Jantar",
        category: String = ExpenseCategory.FOOD.name,
        totalAmountCents: Long = 10_000L,
        perPersonAmountCents: Long = 5_000L,
        people: Int = 2,
        discount: Int = 0,
        tax: Int = 0,
        timestamp: Long = System.currentTimeMillis()
    ) = ExpenseEntity(
        id              = id,
        name            = name,
        category        = category,
        totalAmountCents     = totalAmountCents,
        perPersonAmountCents = perPersonAmountCents,
        people          = people,
        discount        = discount,
        tax             = tax,
        timestamp       = timestamp
    )

    fun notification(
        id: Long = 0L,
        expenseId: Long = 1L,
        categoryLabel: String = ExpenseCategory.FOOD.label,
        perPerson: Money = Money(5_000),
        totalAmount: Money = Money(10_000),
        people: Int = 2,
        isRead: Boolean = false,
        timestamp: Long = System.currentTimeMillis()
    ) = AppNotification(
        id            = id,
        expenseId     = expenseId,
        title         = "🍔 Comida dividido!",
        body          = "Sua parte: R\$ 50,00",
        categoryLabel = categoryLabel,
        perPerson     = perPerson,
        totalAmount   = totalAmount,
        people        = people,
        isRead        = isRead,
        timestamp     = timestamp
    )

    fun notificationEntity(
        id: Long = 0L,
        expenseId: Long = 1L,
        categoryLabel: String = ExpenseCategory.FOOD.label,
        perPersonCents: Long = 5_000L,
        totalAmountCents: Long = 10_000L,
        people: Int = 2,
        isRead: Boolean = false,
        timestamp: Long = System.currentTimeMillis()
    ) = NotificationEntity(
        id            = id,
        expenseId     = expenseId,
        title         = "🍔 Comida dividido!",
        body          = "Sua parte: R\$ 50,00",
        categoryLabel = categoryLabel,
        perPersonCents     = perPersonCents,
        totalAmountCents   = totalAmountCents,
        people        = people,
        isRead        = isRead,
        timestamp     = timestamp
    )
}
