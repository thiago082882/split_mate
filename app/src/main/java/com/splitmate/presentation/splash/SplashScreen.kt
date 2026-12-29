package com.splitmate.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CropFree
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.splitmate.R
import com.splitmate.navigation.Screen
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.IconSize
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                SplashContract.Effect.NavigateToOnboarding ->
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                SplashContract.Effect.NavigateToHome ->
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
            }
        }
    }

    SplashContent()
}

@Composable
private fun SplashContent() {
    val scale = remember { Animatable(0.6f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        scale.animateTo(1f, animationSpec = tween(600))
        alpha.animateTo(1f, animationSpec = tween(400))
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(96.dp)
                    .clip(AppShape.icon)
                    .background(Primary)
            ) {
                Icon(
                    imageVector        = Icons.Rounded.CropFree,
                    contentDescription = stringResource(R.string.cd_scanner),
                    tint               = Color.White,
                    modifier           = Modifier.size(IconSize.xxl)
                )
            }

            Spacer(Modifier.height(Spacing.xxl))

            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = TextHigh, fontWeight = FontWeight.Bold)) {
                        append(stringResource(R.string.app_name))
                    }
                    withStyle(SpanStyle(color = Primary, fontWeight = FontWeight.Bold)) {
                        append(stringResource(R.string.splash_dot_accent))
                    }
                },
                style = TextStyles.headingLg
            )

            Spacer(Modifier.height(Spacing.sm))

            Text(
                text      = stringResource(R.string.splash_tagline),
                style     = TextStyles.bodyMd,
                color     = TextMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}
