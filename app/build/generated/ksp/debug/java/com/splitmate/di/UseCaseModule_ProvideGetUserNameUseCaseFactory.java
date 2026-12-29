package com.splitmate.di;

import com.splitmate.application.usecase.GetUserNameUseCase;
import com.splitmate.domain.repository.UserRepository;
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
public final class UseCaseModule_ProvideGetUserNameUseCaseFactory implements Factory<GetUserNameUseCase> {
  private final Provider<UserRepository> repositoryProvider;

  public UseCaseModule_ProvideGetUserNameUseCaseFactory(
      Provider<UserRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetUserNameUseCase get() {
    return provideGetUserNameUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetUserNameUseCaseFactory create(
      Provider<UserRepository> repositoryProvider) {
    return new UseCaseModule_ProvideGetUserNameUseCaseFactory(repositoryProvider);
  }

  public static GetUserNameUseCase provideGetUserNameUseCase(UserRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetUserNameUseCase(repository));
  }
}
