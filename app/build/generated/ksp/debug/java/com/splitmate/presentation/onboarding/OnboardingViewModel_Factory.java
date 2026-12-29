package com.splitmate.presentation.onboarding;

import com.splitmate.application.usecase.SaveUserNameUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<SaveUserNameUseCase> saveUserNameProvider;

  public OnboardingViewModel_Factory(Provider<SaveUserNameUseCase> saveUserNameProvider) {
    this.saveUserNameProvider = saveUserNameProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(saveUserNameProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<SaveUserNameUseCase> saveUserNameProvider) {
    return new OnboardingViewModel_Factory(saveUserNameProvider);
  }

  public static OnboardingViewModel newInstance(SaveUserNameUseCase saveUserName) {
    return new OnboardingViewModel(saveUserName);
  }
}
