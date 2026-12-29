package com.splitmate.di;

import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase;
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
public final class UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory implements Factory<MarkAllNotificationsReadUseCase> {
  private final Provider<NotificationRepository> repositoryProvider;

  public UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MarkAllNotificationsReadUseCase get() {
    return provideMarkAllNotificationsReadUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory create(
      Provider<NotificationRepository> repositoryProvider) {
    return new UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory(repositoryProvider);
  }

  public static MarkAllNotificationsReadUseCase provideMarkAllNotificationsReadUseCase(
      NotificationRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideMarkAllNotificationsReadUseCase(repository));
  }
}
