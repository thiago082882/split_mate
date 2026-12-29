package com.splitmate.presentation.detail

import com.splitmate.presentation.components.ErrorMessage
import android.widget.Toast
import com.splitmate.presentation.util.displayName
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.splitmate.R
import com.splitmate.domain.model.Expense
import com.splitmate.presentation.components.CategoryIconBadge
import com.splitmate.presentation.util.ShareHelper
import com.splitmate.presentation.util.toBRL
import com.splitmate.presentation.util.toFormattedDate
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.BgElevated
import com.splitmate.ui.theme.GradientDetailEnd
import com.splitmate.ui.theme.GradientDetailStart
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.StatusError
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun DetailScreen(
    navController: NavController,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val state   by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val errorText = stringResource(R.string.error_action_failed)

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                DetailContract.Effect.ShowActionError ->
                    Toast.makeText(context, errorText, Toast.LENGTH_SHORT).show()
                DetailContract.Effect.NavigateBack     -> navController.popBackStack()
                DetailContract.Effect.ExpenseDeleted   -> navController.popBackStack()
                is DetailContract.Effect.ShareExpense  ->
                    ShareHelper.shareExpense(context, effect.expense)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(340.dp)
                .background(
                    Brush.verticalGradient(listOf(GradientDetailStart, GradientDetailEnd, BgBase))
                )
        )

        if (state.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color    = Primary
            )
        } else {
            val expense = state.expense
            if (expense != null) {
                DetailContent(expense = expense, onIntent = viewModel::onIntent)
            } else {
                UnavailableExpense(
                    message = stringResource(
                        if (state.hasError) R.string.error_load_failed else R.string.detail_expense_deleted
                    ),
                    onBack = { viewModel.onIntent(DetailContract.Intent.OnBack) },
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
private fun UnavailableExpense(message: String, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        ErrorMessage(message)
        Button(onClick = onBack) {
            Text(stringResource(R.string.action_back))
        }
    }
}

@Composable
private fun DetailContent(
    expense: Expense,
    onIntent: (DetailContract.Intent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Spacing.xl + Spacing.xxs)
    ) {
        TopBar(onIntent = onIntent)

        Spacer(Modifier.height(Spacing.xxl + Spacing.xs))

        HeroExpenseCard(expense = expense)

        Spacer(Modifier.height(Spacing.lg + Spacing.xxs))

        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.md)) {
            MetricCard(
                modifier = Modifier.weight(1f),
                icon     = Icons.Rounded.Groups,
                label    = stringResource(R.string.detail_people_label),
                value    = "${expense.people}"
            )
            MetricCard(
                modifier = Modifier.weight(1f),
                icon     = Icons.Rounded.Percent,
                label    = stringResource(R.string.detail_tax_label),
                value    = "${expense.tax}%"
            )
            if (expense.discount > 0) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    icon     = Icons.Rounded.LocalOffer,
                    label    = stringResource(R.string.detail_discount_label),
                    value    = "${expense.discount}%"
                )
            }
        }

        Spacer(Modifier.height(Spacing.xxl))

        BreakdownCard(expense = expense)

        Spacer(Modifier.height(Spacing.xxxl))

        ShareButton(onClick = { onIntent(DetailContract.Intent.OnShare) })

        Spacer(Modifier.height(Spacing.xxxl))
    }
}

@Composable
private fun TopBar(onIntent: (DetailContract.Intent) -> Unit) {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilledIconButton(
            onClick = { onIntent(DetailContract.Intent.OnBack) },
            colors  = IconButtonDefaults.filledIconButtonColors(
                containerColor = Color.White.copy(.10f)
            )
        ) {
            Icon(Icons.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
        }

        Spacer(Modifier.weight(1f))

        Text(
            text       = stringResource(R.string.detail_screen_title),
            style      = TextStyles.headingMd,
            color      = TextHigh,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.weight(1f))

        FilledIconButton(
            onClick = { onIntent(DetailContract.Intent.OnDelete) },
            colors  = IconButtonDefaults.filledIconButtonColors(
                containerColor = StatusError.copy(.15f)
            )
        ) {
            Icon(
                Icons.Rounded.DeleteOutline,
                contentDescription = null,
                tint               = StatusError
            )
        }
    }
}

@Composable
private fun HeroExpenseCard(expense: Expense) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(listOf(GradientDetailStart, GradientDetailEnd)),
                AppShape.cardLarge
            )
            .padding(Spacing.xxl + Spacing.xs)
    ) {
        Column(
            modifier            = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CategoryIconBadge(category = expense.category, sizeDp = 78)

            Spacer(Modifier.height(Spacing.lg + Spacing.xxs))

            Text(
                expense.displayName,
                style      = TextStyles.headingMd,
                fontWeight = FontWeight.ExtraBold,
                color      = Color.White
            )

            Text(
                expense.timestamp.toFormattedDate(),
                style = TextStyles.bodyMd,
                color = Color.White.copy(.75f)
            )

            Spacer(Modifier.height(Spacing.xxl))

            Text(
                text  = stringResource(R.string.detail_your_share_label),
                style = TextStyles.overline,
                color = Color.White.copy(.72f)
            )

            Text(
                text       = expense.perPersonAmount.toBRL(),
                style      = TextStyles.amountLarge,
                fontWeight = FontWeight.ExtraBold,
                color      = Color.White
            )
        }
    }
}

@Composable
private fun MetricCard(
    modifier: Modifier,
    icon: ImageVector,
    label: String,
    value: String
) {
    Box(
        modifier = modifier
            .background(BgElevated, AppShape.card)
            .padding(Spacing.lg)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier         = Modifier
                    .size(42.dp)
                    .background(Primary.copy(.15f), AppShape.cardLarge),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Primary)
            }
            Spacer(Modifier.height(Spacing.sm + Spacing.xxs))
            Text(value, style = TextStyles.labelLg, fontWeight = FontWeight.Bold, color = TextHigh)
            Text(label, style = TextStyles.bodySm, color = TextMedium)
        }
    }
}

@Composable
private fun BreakdownCard(expense: Expense) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BgElevated, AppShape.cardLarge)
            .padding(Spacing.xl + Spacing.xxs)
    ) {
        Text(
            stringResource(R.string.detail_breakdown_title),
            style      = TextStyles.headingSm,
            fontWeight = FontWeight.Bold,
            color      = TextHigh
        )

        Spacer(Modifier.height(Spacing.lg + Spacing.xxs))

        DetailRow(stringResource(R.string.detail_total_paid), expense.totalAmount.toBRL())
        DetailRow(stringResource(R.string.detail_your_share), expense.perPersonAmount.toBRL(), highlight = true)
        if (expense.discount > 0) {
            DetailRow(stringResource(R.string.detail_discount), "${expense.discount}%")
        }
        DetailRow(stringResource(R.string.detail_tax_label), "${expense.tax}%")
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String,
    highlight: Boolean = false
) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = TextStyles.bodyMd, color = TextMedium)
        Text(
            value,
            style      = TextStyles.labelLg,
            color      = if (highlight) Primary else TextHigh,
            fontWeight = if (highlight) FontWeight.Bold else FontWeight.Medium
        )
    }
    Spacer(Modifier.height(Spacing.md))
    HorizontalDivider(color = Color.White.copy(.05f))
    Spacer(Modifier.height(Spacing.md))
}

@Composable
private fun ShareButton(onClick: () -> Unit) {
    Button(
        onClick  = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp),
        shape  = AppShape.card,
        colors = ButtonDefaults.buttonColors(containerColor = Primary)
    ) {
        Icon(Icons.Rounded.Share, contentDescription = null)
        Spacer(Modifier.width(Spacing.sm + Spacing.xxs))
        Text(stringResource(R.string.detail_share_button), style = TextStyles.labelLg, fontWeight = FontWeight.Bold)
    }
}
