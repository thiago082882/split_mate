package com.splitmate.core.provider

import android.content.Context
import com.splitmate.R
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AndroidStringProvider @Inject constructor(
    @param:ApplicationContext private val context: Context
) : StringProvider {

    override fun notifActionLabel(): String =
        context.getString(R.string.notif_action_pay)

    override fun expandedMessage(
        total:     String,
        people:    Int,
        tax:       Int,
        discount:  Int,
        perPerson: String
    ): String = buildString {
        appendLine(context.getString(R.string.expanded_total, total))
        appendLine(context.resources.getQuantityString(R.plurals.expanded_divided_by, people, people))
        if (tax > 0) appendLine(context.getString(R.string.expanded_tax, tax))
        if (discount > 0) appendLine(context.getString(R.string.expanded_discount, discount))
        append(context.getString(R.string.expanded_your_part, perPerson))
    }

    override fun notifTitle(emoji: String, label: String): String =
        context.getString(R.string.notif_title_format, emoji, label)
}
