package com.splitmate.core.camera;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class MlKitReceiptScanner_Factory implements Factory<MlKitReceiptScanner> {
  @Override
  public MlKitReceiptScanner get() {
    return newInstance();
  }

  public static MlKitReceiptScanner_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MlKitReceiptScanner newInstance() {
    return new MlKitReceiptScanner();
  }

  private static final class InstanceHolder {
    private static final MlKitReceiptScanner_Factory INSTANCE = new MlKitReceiptScanner_Factory();
  }
}
