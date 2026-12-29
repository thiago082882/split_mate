package com.splitmate.presentation.onboarding

object OnboardingContract {

    data class State(
        val name:      String  = "",
        val isLoading: Boolean = false
    ) {
        val isButtonEnabled: Boolean get() = name.trim().isNotEmpty()
    }

    sealed class Intent {
        data class  OnNameChanged(val name: String) : Intent()
        data object OnConfirm                       : Intent()
    }

    sealed class Effect {
        data object NavigateToHome : Effect()
        data object ShowSaveError  : Effect()
    }
}
