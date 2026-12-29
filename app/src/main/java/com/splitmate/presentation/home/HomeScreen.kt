package com.splitmate.presentation.home

import com.splitmate.ui.theme.CardStroke
import com.splitmate.ui.theme.BgElevated
import com.splitmate.ui.theme.PrimaryLight
import com.splitmate.ui.theme.PrimaryStrong
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.border
import com.splitmate.presentation.components.ErrorMessage
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CropFree
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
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
import com.splitmate.presentation.util.toBRL
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.CardBg
import com.splitmate.ui.theme.ComponentSize
import com.splitmate.ui.theme.GradientHomeEnd
import com.splitmate.ui.theme.GradientHomeStart
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeContract.Effect.NavigateToScanner ->
                    navController.navigate(Screen.Scanner.route)
                HomeContract.Effect.NavigateToHistory ->
                    navController.navigate(Screen.History.route)
                HomeContract.Effect.NavigateToNotifications ->
                    navController.navigate(Screen.Notifications.route)
                is HomeContract.Effect.NavigateToDetail ->
                    navController.navigate(Screen.Detail.createRoute(effect.expenseId))
            }
        }
    }

    HomeContent(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun HomeContent(
    state:    HomeContract.State,
    onIntent: (HomeContract.Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .background(
                    Brush.verticalGradient(listOf(GradientHomeStart, GradientHomeEnd, BgBase))
                )
        )

        LazyColumn(
            modifier            = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding      = PaddingValues(horizontal = Spacing.xl, vertical = Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.xl - Spacing.xxs)
        ) {
            item { HeaderRow(state, onIntent) }
            item { SummaryCard(state) }
            item { RecentHeader(onIntent) }

            when {
                state.isLoading -> item {
                    Box(
                        Modifier.fillMaxWidth().height(140.dp),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator(color = Primary) }
                }
                state.hasError -> item { ErrorMessage(stringResource(R.string.error_load_failed)) }
                state.recentExpenses.isEmpty() -> item { EmptyExpenses() }
                else -> items(state.recentExpenses, key = { it.id }) { expense ->
                    ExpenseCard(
                        expense = expense,
                        onClick = { onIntent(HomeContract.Intent.OnExpenseClicked(expense.id)) }
                    )
                }
            }

            item { Spacer(Modifier.height(90.dp)) }
        }
        ScanButton(
            onIntent = onIntent,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = Spacing.xl, vertical = Spacing.lg)
        )
    }
}

@Composable
private fun HeaderRow(
    state:    HomeContract.State,
    onIntent: (HomeContract.Intent) -> Unit
) {
    val greetingRes = when (state.timeOfDay) {
        HomeContract.TimeOfDay.MORNING   -> R.string.greeting_morning
        HomeContract.TimeOfDay.AFTERNOON -> R.string.greeting_afternoon
        HomeContract.TimeOfDay.EVENING   -> R.string.greeting_evening
    }

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text          = stringResource(greetingRes),
                style         = TextStyles.overline,
                color         = Color.White.copy(.75f),
                letterSpacing = TextStyles.overline.letterSpacing
            )
            Spacer(Modifier.height(Spacing.sm - Spacing.xxs))
            Text(
                text  = stringResource(R.string.home_greeting_name, state.userName.ifBlank { stringResource(R.string.greeting_default) }),
                style = TextStyles.headingXl,
                color = Color.White
            )
        }

        Surface(
            onClick  = { onIntent(HomeContract.Intent.OnNotificationsClicked) },
            shape    = AppShape.circle,
            color    = Color.White.copy(.12f),
            modifier = Modifier.testTag("btn_notifications")
        ) {
            Box(
                modifier         = Modifier.size(ComponentSize.iconButtonSize + Spacing.sm),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Rounded.Notifications,
                    contentDescription = null,
                    tint               = Color.White,
                    modifier           = Modifier.size(IconSize.md + 1.dp)
                )
                if (state.unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-8).dp, y = 8.dp)
                            .size(ComponentSize.notifBadgeSize + Spacing.xs)
                            .background(Primary, AppShape.circle)
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(state: HomeContract.State) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.linearGradient(listOf(PrimaryStrong, GradientHomeStart, BgElevated)), AppShape.card)
            .border(1.dp, PrimaryLight.copy(alpha = .35f), AppShape.card)
            .padding(Spacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.home_total_label), style = TextStyles.overline, color = Color.White.copy(.85f))
        Spacer(Modifier.height(Spacing.md))
        if (state.isLoading) {
            CircularProgressIndicator(color = Color.White)
        } else {
            Text(
                text       = state.totalAmount.toBRL(),
                style      = TextStyles.amountLarge,
                fontWeight = FontWeight.Black,
                color      = Color.White
            )
            Spacer(Modifier.height(Spacing.lg))
            Text(
                text     = pluralStringResource(R.plurals.expense_count, state.expenseCount, state.expenseCount),
                style    = TextStyles.labelLg,
                color    = Color.White,
                modifier = Modifier
                    .background(Color.Black.copy(.25f), AppShape.circle)
                    .padding(horizontal = Spacing.lg, vertical = Spacing.sm)
            )
        }
    }
}

@Composable
private fun ScanButton(onIntent: (HomeContract.Intent) -> Unit, modifier: Modifier = Modifier) {
    ExtendedFloatingActionButton(
        onClick        = { onIntent(HomeContract.Intent.OnScannerClicked) },
        text           = { Text(stringResource(R.string.home_scan_button), fontWeight = FontWeight.Bold) },
        icon           = { Icon(Icons.Rounded.CropFree, null) },
        containerColor = Primary,
        contentColor   = BgBase,
        shape          = AppShape.circle,
        modifier       = modifier
            .fillMaxWidth()
            .testTag("btn_scan")
    )
}

@Composable
private fun RecentHeader(onIntent: (HomeContract.Intent) -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(stringResource(R.string.home_recent_header), style = TextStyles.headingSm, color = TextHigh)
        TextButton(onClick = { onIntent(HomeContract.Intent.OnHistoryClicked) }) {
            Text(stringResource(R.string.home_see_all), style = TextStyles.labelLg, color = Primary)
        }
    }
}

@Composable
private fun EmptyExpenses() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardBg, AppShape.card)
            .border(1.dp, CardStroke, AppShape.card)
            .padding(Spacing.xxxl),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.home_empty_emoji), style = TextStyles.amountLarge)
            Spacer(Modifier.height(Spacing.md))
            Text(
                text      = stringResource(R.string.home_empty_body),
                textAlign = TextAlign.Center,
                style     = TextStyles.bodyMd,
                color     = TextMedium
            )
        }
    }
}
