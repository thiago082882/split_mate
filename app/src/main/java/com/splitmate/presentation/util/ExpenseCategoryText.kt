package com.splitmate.presentation.util

import com.splitmate.domain.model.Expense
import com.splitmate.domain.model.ExpenseCategory

/** O `label` é persistido em `AppNotification.categoryLabel`: não altere sem migrar os dados. */
val ExpenseCategory.label: String
    get() = when (this) {
        ExpenseCategory.FOOD -> "Comida"
        ExpenseCategory.BAR -> "Bar"
        ExpenseCategory.TRANSPORT -> "Transporte"
        ExpenseCategory.TRAVEL -> "Viagem"
        ExpenseCategory.SHOPPING -> "Compras"
        ExpenseCategory.HOME -> "Casa"
        ExpenseCategory.HEALTH -> "Saúde"
        ExpenseCategory.EDUCATION -> "Educação"
        ExpenseCategory.LEISURE -> "Lazer"
        ExpenseCategory.GIFT -> "Presente"
    }

val ExpenseCategory.emoji: String
    get() = when (this) {
        ExpenseCategory.FOOD -> "🍔"
        ExpenseCategory.BAR -> "🍺"
        ExpenseCategory.TRANSPORT -> "🚗"
        ExpenseCategory.TRAVEL -> "✈️"
        ExpenseCategory.SHOPPING -> "🛍️"
        ExpenseCategory.HOME -> "🏠"
        ExpenseCategory.HEALTH -> "💊"
        ExpenseCategory.EDUCATION -> "📚"
        ExpenseCategory.LEISURE -> "⚡"
        ExpenseCategory.GIFT -> "🎁"
    }

fun ExpenseCategory.Companion.fromLabel(label: String): ExpenseCategory? =
    ExpenseCategory.entries.find { it.label.equals(label, ignoreCase = true) }

val Expense.displayName: String
    get() = name.ifBlank { category.label }
