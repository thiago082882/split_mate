package com.splitmate.presentation.util

import android.content.Context
import android.content.Intent
import com.splitmate.R
import com.splitmate.domain.model.Expense
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val DAY_MS = 86_400_000L

fun Long.toFormattedDate(): String {
    val diff    = System.currentTimeMillis() - this
    val timeSdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    val dateSdf = SimpleDateFormat("dd MMM", Locale("pt", "BR"))
    return when {
        diff < DAY_MS     -> "Hoje, ${timeSdf.format(Date(this))}"
        diff < DAY_MS * 2 -> "Ontem, ${timeSdf.format(Date(this))}"
        else              -> dateSdf.format(Date(this)).uppercase()
    }
}

object ShareHelper {
    fun shareExpense(context: Context, expense: Expense) {
        val text = buildString {
            appendLine(context.getString(R.string.share_header))
            appendLine()
            appendLine("📌 ${expense.displayName}")
            appendLine(context.getString(R.string.share_total, expense.totalAmount.toBRL()))
            appendLine(context.getString(R.string.share_people, expense.people))
            if (expense.tax > 0)      appendLine(context.getString(R.string.share_tax, expense.tax))
            if (expense.discount > 0) appendLine(context.getString(R.string.share_discount, expense.discount))
            appendLine()
            appendLine(context.getString(R.string.share_your_part, expense.perPersonAmount.toBRL()))
            appendLine()
            appendLine(context.getString(R.string.share_footer))
        }
        context.startActivity(
            Intent.createChooser(
                Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, text)
                },
                context.getString(R.string.share_chooser_title)
            )
        )
    }
}
