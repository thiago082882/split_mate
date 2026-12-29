package com.splitmate.domain.model
data class AppNotification(
    val id:             Long,
    val expenseId:      Long,
    val title:          String,
    val body:           String,
    val categoryLabel:  String,
    val perPerson:      Money,
    val totalAmount:    Money,
    val people:         Int,
    val isRead:         Boolean = false,
    val timestamp:      Long    = System.currentTimeMillis()
)
