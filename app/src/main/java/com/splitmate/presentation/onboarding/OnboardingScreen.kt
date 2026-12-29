package com.splitmate.presentation.onboarding

import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.splitmate.R
import com.splitmate.navigation.Screen
import com.splitmate.presentation.components.SplitMateButton
import com.splitmate.ui.theme.AppShape
import com.splitmate.ui.theme.BgBase
import com.splitmate.ui.theme.BgElevated
import com.splitmate.ui.theme.CardStroke
import com.splitmate.ui.theme.Primary
import com.splitmate.ui.theme.PrimaryGlow
import com.splitmate.ui.theme.Spacing
import com.splitmate.ui.theme.TextHigh
import com.splitmate.ui.theme.TextMedium
import com.splitmate.ui.theme.TextStyles

@Composable
fun OnboardingScreen(
    navController: NavController,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val errorText = stringResource(R.string.error_save_failed)

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                OnboardingContract.Effect.ShowSaveError ->
                    Toast.makeText(context, errorText, Toast.LENGTH_SHORT).show()
                OnboardingContract.Effect.NavigateToHome ->
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
            }
        }
    }

    OnboardingContent(state = state, onIntent = viewModel::onIntent)
}

@Composable
private fun OnboardingContent(
    state: OnboardingContract.State,
    onIntent: (OnboardingContract.Intent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BgBase)
            .imePadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(Spacing.huge * 6)
                .align(Alignment.TopCenter)
                .background(
                    Brush.verticalGradient(listOf(PrimaryGlow, Color.Transparent))
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Spacing.xxl + Spacing.xs, vertical = Spacing.huge),
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(Modifier.weight(.35f))

            Text(
                text  = stringResource(R.string.onboarding_title),
                style = TextStyles.headingLg,
                color = TextHigh
            )

            Spacer(Modifier.height(Spacing.sm + Spacing.xxs))

            Text(
                text  = stringResource(R.string.onboarding_subtitle),
                style = TextStyles.bodyMd,
                color = TextMedium
            )

            Spacer(Modifier.height(Spacing.xxxl))

            OutlinedTextField(
                value         = state.name,
                onValueChange = { onIntent(OnboardingContract.Intent.OnNameChanged(it)) },
                modifier      = Modifier.fillMaxWidth(),
                placeholder   = {
                    Text(stringResource(R.string.onboarding_name_placeholder), color = TextMedium)
                },
                leadingIcon   = {
                    Icon(
                        Icons.Rounded.Person,
                        contentDescription = null,
                        tint               = if (state.name.isNotBlank()) Primary else TextMedium
                    )
                },
                shape           = AppShape.input,
                singleLine      = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction      = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onIntent(OnboardingContract.Intent.OnConfirm) }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor      = Primary,
                    unfocusedBorderColor    = CardStroke,
                    focusedContainerColor   = BgElevated,
                    unfocusedContainerColor = BgElevated,
                    focusedTextColor        = TextHigh,
                    unfocusedTextColor      = TextHigh,
                    cursorColor             = Primary
                )
            )

            Spacer(Modifier.height(Spacing.xxl))

            SplitMateButton(
                text        = stringResource(R.string.onboarding_confirm),
                onClick     = { onIntent(OnboardingContract.Intent.OnConfirm) },
                leadingIcon = Icons.Rounded.Check,
                enabled     = state.isButtonEnabled,
                isLoading   = state.isLoading
            )

            Spacer(Modifier.weight(.65f))
        }
    }
}
