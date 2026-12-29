package com.splitmate.di;

import com.splitmate.application.usecase.GetUnreadCountUseCase;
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
public final class UseCaseModule_ProvideGetUnreadCountUseCaseFactory implements Factory<GetUnreadCountUseCase> {
  private final Provider<NotificationRepository> repositoryProvider;

  public UseCaseModule_ProvideGetUnreadCountUseCaseFactory(
      Provider<NotificationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetUnreadCountUseCase get() {
    return provideGetUnreadCountUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetUnreadCountUseCaseFactory create(
      Provider<NotificationRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetUnreadCountUseCaseFactory(repositoryProvider);
  }

  public static GetUnreadCountUseCase provideGetUnreadCountUseCase(
      NotificationRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetUnreadCountUseCase(repository));
  }
}
