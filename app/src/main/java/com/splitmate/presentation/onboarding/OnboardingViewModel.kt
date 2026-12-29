package com.splitmate.presentation.onboarding

import com.splitmate.presentation.util.launchSafely
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.SaveUserNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val saveUserName: SaveUserNameUseCase
) : ViewModel() {

    private val _state  = MutableStateFlow(OnboardingContract.State())
    val state: StateFlow<OnboardingContract.State> = _state.asStateFlow()

    private val _effect = Channel<OnboardingContract.Effect>(Channel.BUFFERED)
    val effect: Flow<OnboardingContract.Effect> = _effect.receiveAsFlow()

    fun onIntent(intent: OnboardingContract.Intent) {
        when (intent) {
            is OnboardingContract.Intent.OnNameChanged -> setState { copy(name = intent.name) }
            OnboardingContract.Intent.OnConfirm        -> confirm()
        }
    }

    private fun confirm() {
        val current = _state.value
        if (!current.isButtonEnabled || current.isLoading) return
        setState { copy(isLoading = true) }
        viewModelScope.launchSafely(
            onError = {
                setState { copy(isLoading = false) }
                _effect.send(OnboardingContract.Effect.ShowSaveError)
            }
        ) {
            saveUserName(current.name.trim())
            _effect.send(OnboardingContract.Effect.NavigateToHome)
        }
    }

    private fun setState(reduce: OnboardingContract.State.() -> OnboardingContract.State) =
        _state.update { it.reduce() }

    private fun setEffect(builder: () -> OnboardingContract.Effect) =
        viewModelScope.launch { _effect.send(builder()) }
}
