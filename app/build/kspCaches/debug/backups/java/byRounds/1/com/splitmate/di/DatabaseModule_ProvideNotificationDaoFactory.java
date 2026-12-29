package com.splitmate.di;

import com.splitmate.data.local.SplitMateDatabase;
import com.splitmate.data.local.dao.NotificationDao;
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
public final class DatabaseModule_ProvideNotificationDaoFactory implements Factory<NotificationDao> {
  private final Provider<SplitMateDatabase> dbProvider;

  public DatabaseModule_ProvideNotificationDaoFactory(Provider<SplitMateDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public NotificationDao get() {
    return provideNotificationDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideNotificationDaoFactory create(
      Provider<SplitMateDatabase> dbProvider) {
    return new DatabaseModule_ProvideNotificationDaoFactory(dbProvider);
  }

  public static NotificationDao provideNotificationDao(SplitMateDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideNotificationDao(db));
  }
}
