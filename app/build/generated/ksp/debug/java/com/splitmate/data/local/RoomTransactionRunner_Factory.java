package com.splitmate.data.local;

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
public final class RoomTransactionRunner_Factory implements Factory<RoomTransactionRunner> {
  private final Provider<SplitMateDatabase> databaseProvider;

  public RoomTransactionRunner_Factory(Provider<SplitMateDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public RoomTransactionRunner get() {
    return newInstance(databaseProvider.get());
  }

  public static RoomTransactionRunner_Factory create(Provider<SplitMateDatabase> databaseProvider) {
    return new RoomTransactionRunner_Factory(databaseProvider);
  }

  public static RoomTransactionRunner newInstance(SplitMateDatabase database) {
    return new RoomTransactionRunner(database);
  }
}
