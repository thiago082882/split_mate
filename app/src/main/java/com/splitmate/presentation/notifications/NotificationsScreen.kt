package com.splitmate.presentation.notifications

import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.splitmate.presentation.components.ErrorMessage
import com.splitmate.presentation.util.fromLabel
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.NotificationsNone
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.splitmate.domain.model.AppNotification
import com.splitmate.domain.model.ExpenseCategory
import com.splitmate.navigation.Screen
import com.splitmate.presentation.util.foreground
import com.splitmate.presentation.util.icon
import com.splitmate.presentation.util.toBRL
import com.splitmate.presentation.util.toFormattedDate
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.BgElevated
import com.splitmate.ui.theme.ComponentSize
import com.splitmate.ui.theme.Elevation
import com.splitmate.ui.theme.GradientNotifEnd
import com.splitmate.ui.theme.GradientNotifStart
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.StatusError
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextLow
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun NotificationsScreen(
    navController: NavController,
    viewModel: NotificationsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val errorText = stringResource(R.string.error_action_failed)

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                NotificationsContract.Effect.ShowActionError ->
                    Toast.makeText(context, errorText, Toast.LENGTH_SHORT).show()
                NotificationsContract.Effect.NavigateBack ->
                    navController.popBackStack()
                is NotificationsContract.Effect.NavigateToDetail ->
                    navController.navigate(Screen.Detail.createRoute(effect.expenseId))
            }
        }
    }

    NotificationsContent(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun NotificationsContent(
    state: NotificationsContract.State,
    onIntent: (NotificationsContract.Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Brush.verticalGradient(listOf(GradientNotifStart, GradientNotifEnd, BgBase))
                )
        )

        Column(
            Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            NotificationsTopBar(onIntent)

            when {
                state.isLoading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator(color = Primary) }

                state.hasError -> ErrorMessage(stringResource(R.string.error_load_failed))
                state.isEmpty -> EmptyState()

                else -> NotificationList(state.notifications, onIntent)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NotificationsTopBar(onIntent: (NotificationsContract.Intent) -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                stringResource(R.string.notifications_title),
                style      = TextStyles.headingMd,
                fontWeight = FontWeight.Bold,
                color      = TextHigh
            )
        },
        navigationIcon = {
            FilledIconButton(
                onClick = { onIntent(NotificationsContract.Intent.OnBack) },
                colors  = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Color.White.copy(.10f)
                )
            ) {
                Icon(Icons.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
            }
        },
        actions = {
            FilledIconButton(
                onClick = { onIntent(NotificationsContract.Intent.OnMarkAllRead) },
                colors  = IconButtonDefaults.filledIconButtonColors(
                    containerColor = Primary.copy(.15f)
                )
            ) {
                Icon(Icons.Rounded.DoneAll, null, tint = Primary)
            }
            Spacer(Modifier.width(Spacing.sm))
            FilledIconButton(
                onClick = { onIntent(NotificationsContract.Intent.OnClearAll) },
                colors  = IconButtonDefaults.filledIconButtonColors(
                    containerColor = StatusError.copy(.15f)
                )
            ) {
                Icon(Icons.Rounded.DeleteOutline, null, tint = StatusError)
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.Transparent
        )
    )
}

@Composable
private fun NotificationList(
    notifications: List<AppNotification>,
    onIntent: (NotificationsContract.Intent) -> Unit
) {
    LazyColumn(
        modifier        = Modifier.fillMaxSize(),
        contentPadding  = PaddingValues(horizontal = Spacing.xl, vertical = Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        item {
            Text(
                stringResource(R.string.notifications_section_today),
                style      = TextStyles.labelMd,
                fontWeight = FontWeight.SemiBold,
                color      = TextMedium,
                modifier   = Modifier.testTag("section_today")
            )
        }
        items(notifications, key = { it.id }) { notification ->
            NotificationCard(notification, onIntent)
        }
        item { Spacer(Modifier.height(60.dp)) }
    }
}

@Composable
private fun NotificationCard(
    notification: AppNotification,
    onIntent: (NotificationsContract.Intent) -> Unit
) {
    val accent = ExpenseCategory.fromLabel(notification.categoryLabel)?.foreground ?: Primary

    Card(
        onClick = {
            onIntent(
                NotificationsContract.Intent.OnNotificationClicked(
                    notification.id,
                    notification.expenseId
                )
            )
        },
        shape     = AppShape.card,
        colors    = CardDefaults.cardColors(containerColor = BgElevated),
        elevation = CardDefaults.cardElevation(defaultElevation = Elevation.card),
        modifier  = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(Spacing.xl)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier         = Modifier
                        .size(52.dp)
                        .clip(AppShape.circle)
                        .background(accent.copy(.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    val icon = ExpenseCategory.fromLabel(notification.categoryLabel)?.icon
                        ?: Icons.Rounded.NotificationsNone
                    Icon(icon, null, tint = accent, modifier = Modifier.size(IconSize.md))
                }

                Spacer(Modifier.width(Spacing.md))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            notification.categoryLabel,
                            style      = TextStyles.labelLg,
                            fontWeight = FontWeight.Bold,
                            color      = TextHigh
                        )
                        if (!notification.isRead) {
                            Spacer(Modifier.width(Spacing.sm))
                            Box(
                                Modifier
                                    .size(ComponentSize.notifBadgeSize)
                                    .background(StatusError, AppShape.circle)
                            )
                        }
                    }
                    Spacer(Modifier.height(Spacing.xxs + Spacing.xs))
                    Text(
                        stringResource(R.string.notifications_you_owe, notification.perPerson.toBRL()),
                        style = TextStyles.bodySm,
                        color = TextMedium
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    IconButton(
                        onClick = {
                            onIntent(
                                NotificationsContract.Intent.OnDeleteNotification(notification.id)
                            )
                        }
                    ) {
                        Icon(
                            Icons.Rounded.Close,
                            null,
                            tint     = TextLow,
                            modifier = Modifier.size(IconSize.sm)
                        )
                    }
                    Text(
                        notification.totalAmount.toBRL(),
                        style      = TextStyles.labelLg,
                        fontWeight = FontWeight.Bold,
                        color      = accent
                    )
                }
            }

            Spacer(Modifier.height(Spacing.lg))
            HorizontalDivider(color = Color.White.copy(.06f))
            Spacer(Modifier.height(Spacing.md))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(
                    modifier          = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Rounded.Schedule,
                        null,
                        tint     = TextLow,
                        modifier = Modifier.size(IconSize.xs)
                    )
                    Spacer(Modifier.width(Spacing.sm - Spacing.xxs))
                    Text(
                        notification.timestamp.toFormattedDate(),
                        style = TextStyles.bodySm,
                        color = TextLow
                    )
                }

                Surface(
                    onClick = {
                        onIntent(NotificationsContract.Intent.OnPayClicked(notification.expenseId))
                    },
                    shape = AppShape.circle,
                    color = Primary.copy(.15f)
                ) {
                    Row(
                        Modifier.padding(horizontal = Spacing.md, vertical = Spacing.sm),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.Bolt,
                            null,
                            tint     = Primary,
                            modifier = Modifier.size(IconSize.xs)
                        )
                        Spacer(Modifier.width(Spacing.sm - Spacing.xxs))
                        Text(
                            stringResource(R.string.notifications_pay),
                            style      = TextStyles.labelMd,
                            fontWeight = FontWeight.Bold,
                            color      = Primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier         = Modifier
                    .size(100.dp)
                    .background(Primary.copy(.08f), AppShape.circle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Rounded.NotificationsNone,
                    null,
                    modifier = Modifier.size(54.dp),
                    tint     = Primary
                )
            }
            Spacer(Modifier.height(Spacing.xl))
            Text(
                stringResource(R.string.notifications_empty_title),
                style      = TextStyles.headingMd,
                fontWeight = FontWeight.Bold,
                color      = TextHigh
            )
            Spacer(Modifier.height(Spacing.sm + Spacing.xxs))
            Text(
                stringResource(R.string.notifications_empty_subtitle),
                style     = TextStyles.bodyMd,
                color     = TextMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}
