package com.splitmate.presentation.components

import com.splitmate.ui.theme.CardStroke
import androidx.compose.foundation.border
import com.splitmate.ui.theme.PrimaryLight
import com.splitmate.presentation.util.displayName
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.splitmate.R
import com.splitmate.domain.model.Expense
import com.splitmate.presentation.util.toBRL
import com.splitmate.presentation.util.toFormattedDate
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.CardBg
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun ExpenseCard(
    expense:  Expense,
    onClick:  () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(AppShape.card)
            .background(CardBg)
            .border(1.dp, CardStroke, AppShape.card)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.lg, vertical = Spacing.md),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        CategoryIconBadge(category = expense.category)

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text     = expense.displayName,
                style    = TextStyles.labelLg,
                color    = TextHigh,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text  = stringResource(
                    R.string.expense_card_subtitle,
                    expense.timestamp.toFormattedDate(),
                    pluralStringResource(R.plurals.people_count, expense.people, expense.people)
                ),
                style = TextStyles.bodySm,
                color = TextMedium
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text       = expense.perPersonAmount.toBRL(),
                style      = TextStyles.headingSm,
                color      = PrimaryLight,
                fontWeight = FontWeight.Bold
            )
            Text(stringResource(R.string.expense_card_per_person), style = TextStyles.bodySm, color = TextMedium)
            Text(
                text  = stringResource(R.string.expense_card_total, expense.totalAmount.toBRL()),
                style = TextStyles.bodySm,
                color = TextMedium
            )
        }
    }
}
