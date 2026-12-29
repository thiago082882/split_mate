package com.splitmate.presentation.scanner;

import com.splitmate.application.usecase.SaveSplitUseCase;
import com.splitmate.core.camera.ReceiptScanner;
import com.splitmate.core.notifications.NotificationHelper;
import com.splitmate.core.provider.StringProvider;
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
public final class ScannerViewModel_Factory implements Factory<ScannerViewModel> {
  private final Provider<SaveSplitUseCase> saveSplitProvider;

  private final Provider<NotificationHelper> notificationHelperProvider;

  private final Provider<StringProvider> stringsProvider;

  private final Provider<ReceiptScanner> receiptScannerProvider;

  public ScannerViewModel_Factory(Provider<SaveSplitUseCase> saveSplitProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<StringProvider> stringsProvider, Provider<ReceiptScanner> receiptScannerProvider) {
    this.saveSplitProvider = saveSplitProvider;
    this.notificationHelperProvider = notificationHelperProvider;
    this.stringsProvider = stringsProvider;
    this.receiptScannerProvider = receiptScannerProvider;
  }

  @Override
  public ScannerViewModel get() {
    return newInstance(saveSplitProvider.get(), notificationHelperProvider.get(), stringsProvider.get(), receiptScannerProvider.get());
  }

  public static ScannerViewModel_Factory create(Provider<SaveSplitUseCase> saveSplitProvider,
      Provider<NotificationHelper> notificationHelperProvider,
      Provider<StringProvider> stringsProvider, Provider<ReceiptScanner> receiptScannerProvider) {
    return new ScannerViewModel_Factory(saveSplitProvider, notificationHelperProvider, stringsProvider, receiptScannerProvider);
  }

  public static ScannerViewModel newInstance(SaveSplitUseCase saveSplit,
      NotificationHelper notificationHelper, StringProvider strings,
      ReceiptScanner receiptScanner) {
    return new ScannerViewModel(saveSplit, notificationHelper, strings, receiptScanner);
  }
}
