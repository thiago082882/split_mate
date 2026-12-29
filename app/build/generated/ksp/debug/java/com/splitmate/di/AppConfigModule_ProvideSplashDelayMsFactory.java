package com.splitmate.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AppConfigModule_ProvideSplashDelayMsFactory implements Factory<Long> {
  @Override
  public Long get() {
    return provideSplashDelayMs();
  }

  public static AppConfigModule_ProvideSplashDelayMsFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static long provideSplashDelayMs() {
    return AppConfigModule.INSTANCE.provideSplashDelayMs();
  }

  private static final class InstanceHolder {
    private static final AppConfigModule_ProvideSplashDelayMsFactory INSTANCE = new AppConfigModule_ProvideSplashDelayMsFactory();
  }
}
