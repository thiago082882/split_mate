package com.splitmate.domain.model

data class Expense(
    val id:              Long            = 0L,
    val name:            String,
    val category:        ExpenseCategory,
    val totalAmount:     Money,
    val perPersonAmount: Money,
    val people:          Int,
    val discount:        Int,     
    val tax:             Int,     
    val timestamp:       Long = System.currentTimeMillis()
)
