package com.splitmate.di;

import com.splitmate.application.usecase.GetNotificationsUseCase;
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
public final class UseCaseModule_ProvideGetNotificationsUseCaseFactory implements Factory<GetNotificationsUseCase> {
  private final Provider<NotificationRepository> repositoryProvider;

  public UseCaseModule_ProvideGetNotificationsUseCaseFactory(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetNotificationsUseCase get() {
    return provideGetNotificationsUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetNotificationsUseCaseFactory create(
      Provider<NotificationRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetNotificationsUseCaseFactory(repositoryProvider);
  }

  public static GetNotificationsUseCase provideGetNotificationsUseCase(
      NotificationRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetNotificationsUseCase(repository));
  }
}
