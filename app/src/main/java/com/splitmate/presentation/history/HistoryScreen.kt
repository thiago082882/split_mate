package com.splitmate.presentation.history

import com.splitmate.ui.theme.CardStroke
import androidx.compose.foundation.border
import com.splitmate.presentation.components.ErrorMessage
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.splitmate.R
import com.splitmate.navigation.Screen
import com.splitmate.presentation.components.ExpenseCard
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.CardBg
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.PrimaryGlow
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun HistoryScreen(
    navController: NavController,
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HistoryContract.Effect.NavigateBack        -> navController.popBackStack()
                is HistoryContract.Effect.NavigateToDetail ->
                    navController.navigate(Screen.Detail.createRoute(effect.id))
            }
        }
    }

    HistoryContent(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun HistoryContent(
    state:    HistoryContract.State,
    onIntent: (HistoryContract.Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Brush.verticalGradient(listOf(PrimaryGlow, Color.Transparent)))
        )

        LazyColumn(
            modifier            = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm + Spacing.xxs)
        ) {
            item {
                Spacer(Modifier.height(Spacing.md))
                HistoryTopBar(onIntent = onIntent)
                Spacer(Modifier.height(Spacing.lg))
            }

            when {
                state.isLoading -> item {
                    Box(
                        Modifier.fillMaxWidth().height(200.dp),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator(color = Primary) }
                }
                state.hasError -> item { ErrorMessage(stringResource(R.string.error_load_failed)) }
                state.expenses.isEmpty() -> item {
                    Box(
                        Modifier.fillMaxWidth().height(300.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(stringResource(R.string.history_empty_emoji), style = TextStyles.amountMedium)
                            Spacer(Modifier.height(Spacing.md))
                            Text(
                                text      = stringResource(R.string.history_empty_body),
                                style     = TextStyles.bodyMd,
                                color     = TextMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                else -> {
                    items(state.expenses, key = { it.id }) { expense ->
                        ExpenseCard(
                            expense = expense,
                            onClick = { onIntent(HistoryContract.Intent.OnExpenseClicked(expense.id)) }
                        )
                    }
                    item { Spacer(Modifier.height(Spacing.xxl)) }
                }
            }
        }
    }
}

@Composable
private fun HistoryTopBar(onIntent: (HistoryContract.Intent) -> Unit) {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier         = Modifier
                .size(40.dp)
                .clip(AppShape.circle)
                .background(CardBg)
                .border(1.dp, CardStroke, AppShape.circle)
        ) {
            IconButton(onClick = { onIntent(HistoryContract.Intent.OnBack) }) {
                Icon(
                    Icons.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint               = TextHigh,
                    modifier           = Modifier.size(IconSize.md)
                )
            }
        }

        Text(
            text       = stringResource(R.string.history_title),
            style      = TextStyles.headingMd,
            fontWeight = FontWeight.Bold,
            color      = TextHigh,
            modifier   = Modifier.padding(start = Spacing.lg)
        )
    }
}
