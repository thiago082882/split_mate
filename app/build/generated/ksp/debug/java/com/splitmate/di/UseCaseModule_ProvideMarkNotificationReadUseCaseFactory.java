package com.splitmate.di;

import com.splitmate.application.usecase.MarkNotificationReadUseCase;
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
public final class UseCaseModule_ProvideMarkNotificationReadUseCaseFactory implements Factory<MarkNotificationReadUseCase> {
  private final Provider<NotificationRepository> repositoryProvider;

  public UseCaseModule_ProvideMarkNotificationReadUseCaseFactory(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MarkNotificationReadUseCase get() {
    return provideMarkNotificationReadUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideMarkNotificationReadUseCaseFactory create(
      Provider<NotificationRepository> repositoryProvider) {
    return new UseCaseModule_ProvideMarkNotificationReadUseCaseFactory(repositoryProvider);
  }

  public static MarkNotificationReadUseCase provideMarkNotificationReadUseCase(
      NotificationRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideMarkNotificationReadUseCase(repository));
  }
}
