package com.splitmate.presentation.splash;

import com.splitmate.application.usecase.GetUserNameUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("com.splitmate.presentation.splash.SplashDelayMs")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class SplashViewModel_Factory implements Factory<SplashViewModel> {
  private final Provider<GetUserNameUseCase> getUserNameProvider;

  private final Provider<Long> delayMsProvider;

  public SplashViewModel_Factory(Provider<GetUserNameUseCase> getUserNameProvider,
      Provider<Long> delayMsProvider) {
    this.getUserNameProvider = getUserNameProvider;
    this.delayMsProvider = delayMsProvider;
  }

  @Override
  public SplashViewModel get() {
    return newInstance(getUserNameProvider.get(), delayMsProvider.get());
  }

  public static SplashViewModel_Factory create(Provider<GetUserNameUseCase> getUserNameProvider,
      Provider<Long> delayMsProvider) {
    return new SplashViewModel_Factory(getUserNameProvider, delayMsProvider);
  }

  public static SplashViewModel newInstance(GetUserNameUseCase getUserName, long delayMs) {
    return new SplashViewModel(getUserName, delayMs);
  }
}
