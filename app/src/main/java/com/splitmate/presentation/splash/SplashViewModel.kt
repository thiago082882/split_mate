package com.splitmate.presentation.splash

import kotlinx.coroutines.flow.catch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splitmate.application.usecase.GetUserNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class SplashDelayMs

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getUserName: GetUserNameUseCase,
    @SplashDelayMs private val delayMs: Long = 1_800L
) : ViewModel() {

    private val _effect = Channel<SplashContract.Effect>(Channel.BUFFERED)
    val effect: Flow<SplashContract.Effect> = _effect.receiveAsFlow()

    init {
        viewModelScope.launch {
            val name = getUserName().catch { emit("") }.first()
            delay(delayMs)
            _effect.send(
                if (name.isBlank()) SplashContract.Effect.NavigateToOnboarding
                else SplashContract.Effect.NavigateToHome
            )
        }
    }
}
