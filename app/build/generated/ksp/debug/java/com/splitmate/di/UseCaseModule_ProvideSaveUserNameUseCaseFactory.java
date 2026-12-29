package com.splitmate.di;

import com.splitmate.application.usecase.SaveUserNameUseCase;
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
public final class UseCaseModule_ProvideSaveUserNameUseCaseFactory implements Factory<SaveUserNameUseCase> {
  private final Provider<UserRepository> repositoryProvider;

  public UseCaseModule_ProvideSaveUserNameUseCaseFactory(
      Provider<UserRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveUserNameUseCase get() {
    return provideSaveUserNameUseCase(repositoryProvider.get());
  }

  public static UseCaseModule_ProvideSaveUserNameUseCaseFactory create(
      Provider<UserRepository> repositoryProvider) {
    return new UseCaseModule_ProvideSaveUserNameUseCaseFactory(repositoryProvider);
  }

  public static SaveUserNameUseCase provideSaveUserNameUseCase(UserRepository repository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSaveUserNameUseCase(repository));
  }
}
