package com.splitmate.presentation.splash

object SplashContract {

    sealed class Effect {
        data object NavigateToOnboarding : Effect()
        data object NavigateToHome       : Effect()
    }
}
