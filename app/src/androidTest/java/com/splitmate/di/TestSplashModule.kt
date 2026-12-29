package com.splitmate.di

import com.splitmate.presentation.splash.SplashDelayMs
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

/**
 * In tests the splash delay is replaced with 0ms so waitForIdle() is
 * sufficient to advance past the splash screen without needing virtual-time tricks.
 */
@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces   = [AppConfigModule::class]
)
object TestSplashModule {

    @Provides
    @SplashDelayMs
    fun provideSplashDelayMs(): Long = 0L
}
