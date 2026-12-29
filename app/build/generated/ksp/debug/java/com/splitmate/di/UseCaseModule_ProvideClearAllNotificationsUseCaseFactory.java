package com.splitmate.di;

import com.splitmate.application.usecase.ClearAllNotificationsUseCase;
import com.splitmate.domain.repository.NotificationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class UseCaseModule_ProvideClearAllNotificationsUseCaseFactory implements Factory<ClearAllNotificationsUseCase> {
  private final Provider<NotificationRepository> repositoryProvider;

  public UseCaseModule_ProvideClearAllNotificationsUseCaseFactory(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ClearAllNotificationsUseCase get() {
    return provideClearAllNotificationsUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideClearAllNotificationsUseCaseFactory create(
      Provider<NotificationRepository> repositoryProvider) {
    return new UseCaseModule_ProvideClearAllNotificationsUseCaseFactory(repositoryProvider);
  }

  public static ClearAllNotificationsUseCase provideClearAllNotificationsUseCase(
      NotificationRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideClearAllNotificationsUseCase(repository));
  }
}
