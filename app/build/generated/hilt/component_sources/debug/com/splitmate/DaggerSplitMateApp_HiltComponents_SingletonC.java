package com.splitmate;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.splitmate.application.usecase.ClearAllNotificationsUseCase;
import com.splitmate.application.usecase.DeleteExpenseUseCase;
import com.splitmate.application.usecase.DeleteNotificationUseCase;
import com.splitmate.application.usecase.GetExpenseByIdUseCase;
import com.splitmate.application.usecase.GetExpensesUseCase;
import com.splitmate.application.usecase.GetNotificationsUseCase;
import com.splitmate.application.usecase.GetTotalAmountUseCase;
import com.splitmate.application.usecase.GetUnreadCountUseCase;
import com.splitmate.application.usecase.GetUserNameUseCase;
import com.splitmate.application.usecase.MarkAllNotificationsReadUseCase;
import com.splitmate.application.usecase.MarkNotificationReadUseCase;
import com.splitmate.application.usecase.SaveSplitUseCase;
import com.splitmate.application.usecase.SaveUserNameUseCase;
import com.splitmate.core.camera.MlKitReceiptScanner;
import com.splitmate.core.camera.ReceiptScanner;
import com.splitmate.core.notifications.NotificationHelper;
import com.splitmate.core.provider.AndroidStringProvider;
import com.splitmate.data.local.RoomTransactionRunner;
import com.splitmate.data.local.SplitMateDatabase;
import com.splitmate.data.local.dao.ExpenseDao;
import com.splitmate.data.local.dao.NotificationDao;
import com.splitmate.data.preferences.UserPreferencesDataStore;
import com.splitmate.data.preferences.UserRepositoryImpl;
import com.splitmate.data.repository.ExpenseRepositoryImpl;
import com.splitmate.data.repository.NotificationRepositoryImpl;
import com.splitmate.di.AppConfigModule;
import com.splitmate.di.DatabaseModule_ProvideDatabaseFactory;
import com.splitmate.di.DatabaseModule_ProvideExpenseDaoFactory;
import com.splitmate.di.DatabaseModule_ProvideNotificationDaoFactory;
import com.splitmate.di.UseCaseModule_ProvideClearAllNotificationsUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideDeleteExpenseUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideDeleteNotificationUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetExpenseByIdUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetExpensesUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetNotificationsUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetTotalAmountUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetUnreadCountUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideGetUserNameUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideMarkNotificationReadUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideSaveSplitUseCaseFactory;
import com.splitmate.di.UseCaseModule_ProvideSaveUserNameUseCaseFactory;
import com.splitmate.presentation.detail.DetailViewModel;
import com.splitmate.presentation.detail.DetailViewModel_HiltModules;
import com.splitmate.presentation.history.HistoryViewModel;
import com.splitmate.presentation.history.HistoryViewModel_HiltModules;
import com.splitmate.presentation.home.HomeViewModel;
import com.splitmate.presentation.home.HomeViewModel_HiltModules;
import com.splitmate.presentation.notifications.NotificationsViewModel;
import com.splitmate.presentation.notifications.NotificationsViewModel_HiltModules;
import com.splitmate.presentation.onboarding.OnboardingViewModel;
import com.splitmate.presentation.onboarding.OnboardingViewModel_HiltModules;
import com.splitmate.presentation.scanner.ScannerViewModel;
import com.splitmate.presentation.scanner.ScannerViewModel_HiltModules;
import com.splitmate.presentation.splash.SplashViewModel;
import com.splitmate.presentation.splash.SplashViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerSplitMateApp_HiltComponents_SingletonC {
  private DaggerSplitMateApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public SplitMateApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SplitMateApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SplitMateApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SplitMateApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SplitMateApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SplitMateApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SplitMateApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SplitMateApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public SplitMateApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SplitMateApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends SplitMateApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends SplitMateApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends SplitMateApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(7).put(LazyClassKeyProvider.com_splitmate_presentation_detail_DetailViewModel, DetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_history_HistoryViewModel, HistoryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_notifications_NotificationsViewModel, NotificationsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_scanner_ScannerViewModel, ScannerViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_splitmate_presentation_splash_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_splitmate_presentation_detail_DetailViewModel = "com.splitmate.presentation.detail.DetailViewModel";

      static String com_splitmate_presentation_onboarding_OnboardingViewModel = "com.splitmate.presentation.onboarding.OnboardingViewModel";

      static String com_splitmate_presentation_notifications_NotificationsViewModel = "com.splitmate.presentation.notifications.NotificationsViewModel";

      static String com_splitmate_presentation_splash_SplashViewModel = "com.splitmate.presentation.splash.SplashViewModel";

      static String com_splitmate_presentation_scanner_ScannerViewModel = "com.splitmate.presentation.scanner.ScannerViewModel";

      static String com_splitmate_presentation_history_HistoryViewModel = "com.splitmate.presentation.history.HistoryViewModel";

      static String com_splitmate_presentation_home_HomeViewModel = "com.splitmate.presentation.home.HomeViewModel";

      @KeepFieldType
      DetailViewModel com_splitmate_presentation_detail_DetailViewModel2;

      @KeepFieldType
      OnboardingViewModel com_splitmate_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      NotificationsViewModel com_splitmate_presentation_notifications_NotificationsViewModel2;

      @KeepFieldType
      SplashViewModel com_splitmate_presentation_splash_SplashViewModel2;

      @KeepFieldType
      ScannerViewModel com_splitmate_presentation_scanner_ScannerViewModel2;

      @KeepFieldType
      HistoryViewModel com_splitmate_presentation_history_HistoryViewModel2;

      @KeepFieldType
      HomeViewModel com_splitmate_presentation_home_HomeViewModel2;
    }
  }

  private static final class ViewModelCImpl extends SplitMateApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<DetailViewModel> detailViewModelProvider;

    private Provider<HistoryViewModel> historyViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<NotificationsViewModel> notificationsViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<ScannerViewModel> scannerViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.detailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.historyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.notificationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.scannerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(7).put(LazyClassKeyProvider.com_splitmate_presentation_detail_DetailViewModel, ((Provider) detailViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_history_HistoryViewModel, ((Provider) historyViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_notifications_NotificationsViewModel, ((Provider) notificationsViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_scanner_ScannerViewModel, ((Provider) scannerViewModelProvider)).put(LazyClassKeyProvider.com_splitmate_presentation_splash_SplashViewModel, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_splitmate_presentation_onboarding_OnboardingViewModel = "com.splitmate.presentation.onboarding.OnboardingViewModel";

      static String com_splitmate_presentation_scanner_ScannerViewModel = "com.splitmate.presentation.scanner.ScannerViewModel";

      static String com_splitmate_presentation_detail_DetailViewModel = "com.splitmate.presentation.detail.DetailViewModel";

      static String com_splitmate_presentation_history_HistoryViewModel = "com.splitmate.presentation.history.HistoryViewModel";

      static String com_splitmate_presentation_home_HomeViewModel = "com.splitmate.presentation.home.HomeViewModel";

      static String com_splitmate_presentation_notifications_NotificationsViewModel = "com.splitmate.presentation.notifications.NotificationsViewModel";

      static String com_splitmate_presentation_splash_SplashViewModel = "com.splitmate.presentation.splash.SplashViewModel";

      @KeepFieldType
      OnboardingViewModel com_splitmate_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      ScannerViewModel com_splitmate_presentation_scanner_ScannerViewModel2;

      @KeepFieldType
      DetailViewModel com_splitmate_presentation_detail_DetailViewModel2;

      @KeepFieldType
      HistoryViewModel com_splitmate_presentation_history_HistoryViewModel2;

      @KeepFieldType
      HomeViewModel com_splitmate_presentation_home_HomeViewModel2;

      @KeepFieldType
      NotificationsViewModel com_splitmate_presentation_notifications_NotificationsViewModel2;

      @KeepFieldType
      SplashViewModel com_splitmate_presentation_splash_SplashViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.splitmate.presentation.detail.DetailViewModel 
          return (T) new DetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.getExpenseByIdUseCase(), singletonCImpl.deleteExpenseUseCase());

          case 1: // com.splitmate.presentation.history.HistoryViewModel 
          return (T) new HistoryViewModel(singletonCImpl.getExpensesUseCase());

          case 2: // com.splitmate.presentation.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.getExpensesUseCase(), singletonCImpl.getTotalAmountUseCase(), singletonCImpl.getUserNameUseCase(), singletonCImpl.getUnreadCountUseCase());

          case 3: // com.splitmate.presentation.notifications.NotificationsViewModel 
          return (T) new NotificationsViewModel(singletonCImpl.getNotificationsUseCase(), singletonCImpl.markNotificationReadUseCase(), singletonCImpl.markAllNotificationsReadUseCase(), singletonCImpl.deleteNotificationUseCase(), singletonCImpl.clearAllNotificationsUseCase());

          case 4: // com.splitmate.presentation.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.saveUserNameUseCase());

          case 5: // com.splitmate.presentation.scanner.ScannerViewModel 
          return (T) new ScannerViewModel(singletonCImpl.saveSplitUseCase(), singletonCImpl.notificationHelperProvider.get(), singletonCImpl.androidStringProvider.get(), singletonCImpl.bindReceiptScannerProvider.get());

          case 6: // com.splitmate.presentation.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.getUserNameUseCase(), AppConfigModule.INSTANCE.provideSplashDelayMs());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SplitMateApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends SplitMateApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends SplitMateApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<NotificationHelper> notificationHelperProvider;

    private Provider<SplitMateDatabase> provideDatabaseProvider;

    private Provider<ExpenseRepositoryImpl> expenseRepositoryImplProvider;

    private Provider<UserPreferencesDataStore> userPreferencesDataStoreProvider;

    private Provider<UserRepositoryImpl> userRepositoryImplProvider;

    private Provider<NotificationRepositoryImpl> notificationRepositoryImplProvider;

    private Provider<AndroidStringProvider> androidStringProvider;

    private Provider<MlKitReceiptScanner> mlKitReceiptScannerProvider;

    private Provider<ReceiptScanner> bindReceiptScannerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private ExpenseDao expenseDao() {
      return DatabaseModule_ProvideExpenseDaoFactory.provideExpenseDao(provideDatabaseProvider.get());
    }

    private GetExpenseByIdUseCase getExpenseByIdUseCase() {
      return UseCaseModule_ProvideGetExpenseByIdUseCaseFactory.provideGetExpenseByIdUseCase(expenseRepositoryImplProvider.get());
    }

    private DeleteExpenseUseCase deleteExpenseUseCase() {
      return UseCaseModule_ProvideDeleteExpenseUseCaseFactory.provideDeleteExpenseUseCase(expenseRepositoryImplProvider.get());
    }

    private GetExpensesUseCase getExpensesUseCase() {
      return UseCaseModule_ProvideGetExpensesUseCaseFactory.provideGetExpensesUseCase(expenseRepositoryImplProvider.get());
    }

    private GetTotalAmountUseCase getTotalAmountUseCase() {
      return UseCaseModule_ProvideGetTotalAmountUseCaseFactory.provideGetTotalAmountUseCase(expenseRepositoryImplProvider.get());
    }

    private GetUserNameUseCase getUserNameUseCase() {
      return UseCaseModule_ProvideGetUserNameUseCaseFactory.provideGetUserNameUseCase(userRepositoryImplProvider.get());
    }

    private NotificationDao notificationDao() {
      return DatabaseModule_ProvideNotificationDaoFactory.provideNotificationDao(provideDatabaseProvider.get());
    }

    private GetUnreadCountUseCase getUnreadCountUseCase() {
      return UseCaseModule_ProvideGetUnreadCountUseCaseFactory.provideGetUnreadCountUseCase(notificationRepositoryImplProvider.get());
    }

    private GetNotificationsUseCase getNotificationsUseCase() {
      return UseCaseModule_ProvideGetNotificationsUseCaseFactory.provideGetNotificationsUseCase(notificationRepositoryImplProvider.get());
    }

    private MarkNotificationReadUseCase markNotificationReadUseCase() {
      return UseCaseModule_ProvideMarkNotificationReadUseCaseFactory.provideMarkNotificationReadUseCase(notificationRepositoryImplProvider.get());
    }

    private MarkAllNotificationsReadUseCase markAllNotificationsReadUseCase() {
      return UseCaseModule_ProvideMarkAllNotificationsReadUseCaseFactory.provideMarkAllNotificationsReadUseCase(notificationRepositoryImplProvider.get());
    }

    private DeleteNotificationUseCase deleteNotificationUseCase() {
      return UseCaseModule_ProvideDeleteNotificationUseCaseFactory.provideDeleteNotificationUseCase(notificationRepositoryImplProvider.get());
    }

    private ClearAllNotificationsUseCase clearAllNotificationsUseCase() {
      return UseCaseModule_ProvideClearAllNotificationsUseCaseFactory.provideClearAllNotificationsUseCase(notificationRepositoryImplProvider.get());
    }

    private SaveUserNameUseCase saveUserNameUseCase() {
      return UseCaseModule_ProvideSaveUserNameUseCaseFactory.provideSaveUserNameUseCase(userRepositoryImplProvider.get());
    }

    private RoomTransactionRunner roomTransactionRunner() {
      return new RoomTransactionRunner(provideDatabaseProvider.get());
    }

    private SaveSplitUseCase saveSplitUseCase() {
      return UseCaseModule_ProvideSaveSplitUseCaseFactory.provideSaveSplitUseCase(expenseRepositoryImplProvider.get(), notificationRepositoryImplProvider.get(), roomTransactionRunner());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.notificationHelperProvider = DoubleCheck.provider(new SwitchingProvider<NotificationHelper>(singletonCImpl, 0));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<SplitMateDatabase>(singletonCImpl, 2));
      this.expenseRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ExpenseRepositoryImpl>(singletonCImpl, 1));
      this.userPreferencesDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<UserPreferencesDataStore>(singletonCImpl, 4));
      this.userRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<UserRepositoryImpl>(singletonCImpl, 3));
      this.notificationRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepositoryImpl>(singletonCImpl, 5));
      this.androidStringProvider = DoubleCheck.provider(new SwitchingProvider<AndroidStringProvider>(singletonCImpl, 6));
      this.mlKitReceiptScannerProvider = new SwitchingProvider<>(singletonCImpl, 7);
      this.bindReceiptScannerProvider = DoubleCheck.provider((Provider) mlKitReceiptScannerProvider);
    }

    @Override
    public void injectSplitMateApp(SplitMateApp splitMateApp) {
      injectSplitMateApp2(splitMateApp);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private SplitMateApp injectSplitMateApp2(SplitMateApp instance) {
      SplitMateApp_MembersInjector.injectNotificationHelper(instance, notificationHelperProvider.get());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.splitmate.core.notifications.NotificationHelper 
          return (T) new NotificationHelper(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.splitmate.data.repository.ExpenseRepositoryImpl 
          return (T) new ExpenseRepositoryImpl(singletonCImpl.expenseDao());

          case 2: // com.splitmate.data.local.SplitMateDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.splitmate.data.preferences.UserRepositoryImpl 
          return (T) new UserRepositoryImpl(singletonCImpl.userPreferencesDataStoreProvider.get());

          case 4: // com.splitmate.data.preferences.UserPreferencesDataStore 
          return (T) new UserPreferencesDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.splitmate.data.repository.NotificationRepositoryImpl 
          return (T) new NotificationRepositoryImpl(singletonCImpl.notificationDao());

          case 6: // com.splitmate.core.provider.AndroidStringProvider 
          return (T) new AndroidStringProvider(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // com.splitmate.core.camera.MlKitReceiptScanner 
          return (T) new MlKitReceiptScanner();

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
