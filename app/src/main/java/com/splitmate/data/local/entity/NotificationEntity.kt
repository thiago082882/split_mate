package com.splitmate.data.local.entity

import com.splitmate.domain.model.Money
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.splitmate.domain.model.AppNotification

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id:            Long    = 0L,
    val expenseId:     Long,
    val title:         String,
    val body:          String,
    val categoryLabel: String,
    val perPersonCents:     Long,
    val totalAmountCents:   Long,
    val people:        Int,
    val isRead:        Boolean = false,
    val timestamp:     Long    = System.currentTimeMillis()
)

fun NotificationEntity.toDomain() = AppNotification(
    id            = id,
    expenseId     = expenseId,
    title         = title,
    body          = body,
    categoryLabel = categoryLabel,
    perPerson     = Money(perPersonCents),
    totalAmount   = Money(totalAmountCents),
    people        = people,
    isRead        = isRead,
    timestamp     = timestamp
)

fun AppNotification.toEntity() = NotificationEntity(
    id            = id,
    expenseId     = expenseId,
    title         = title,
    body          = body,
    categoryLabel = categoryLabel,
    perPersonCents     = perPerson.cents,
    totalAmountCents   = totalAmount.cents,
    people        = people,
    isRead        = isRead,
    timestamp     = timestamp
)
