package com.splitmate.data.local.entity

import com.splitmate.domain.model.Money
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.splitmate.domain.model.Expense
import com.splitmate.domain.model.ExpenseCategory

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id:              Long   = 0L,
    val name:            String,
    val category:        String,  
    val totalAmountCents:     Long,
    val perPersonAmountCents: Long,
    val people:          Int,
    val discount:        Int,
    val tax:             Int,
    val timestamp:       Long = System.currentTimeMillis()
)

fun ExpenseEntity.toDomain() = Expense(
    id              = id,
    name            = name,
    category        = runCatching { ExpenseCategory.valueOf(category) }
                        .getOrDefault(ExpenseCategory.FOOD),
    totalAmount     = Money(totalAmountCents),
    perPersonAmount = Money(perPersonAmountCents),
    people          = people,
    discount        = discount,
    tax             = tax,
    timestamp       = timestamp
)

fun Expense.toEntity() = ExpenseEntity(
    id              = id,
    name            = name,
    category        = category.name,
    totalAmountCents     = totalAmount.cents,
    perPersonAmountCents = perPersonAmount.cents,
    people          = people,
    discount        = discount,
    tax             = tax,
    timestamp       = timestamp
)
