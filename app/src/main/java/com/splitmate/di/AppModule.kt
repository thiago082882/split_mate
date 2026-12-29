package com.splitmate.di

import com.splitmate.domain.repository.TransactionRunner
import com.splitmate.data.local.RoomTransactionRunner
import com.splitmate.data.local.MIGRATION_1_2
import android.content.Context
import androidx.room.Room
import com.splitmate.BuildConfig
import com.splitmate.core.camera.MlKitReceiptScanner
import com.splitmate.core.camera.ReceiptScanner
import com.splitmate.core.provider.AndroidStringProvider
import com.splitmate.core.provider.StringProvider
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.data.preferences.UserPreferences
import com.splitmate.data.preferences.UserPreferencesDataStore
import com.splitmate.data.preferences.UserRepositoryImpl
import com.splitmate.data.repository.ExpenseRepositoryImpl
import com.splitmate.data.repository.NotificationRepositoryImpl
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.UserRepository
import com.splitmate.presentation.splash.SplashDelayMs
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SplitMateDatabase =
        Room.databaseBuilder(
            context,
            SplitMateDatabase::class.java,
            SplitMateDatabase.DATABASE_NAME
        )
        .addMigrations(MIGRATION_1_2)
        .apply { if (BuildConfig.DEBUG) fallbackToDestructiveMigration() }
        .build()

    @Provides
    fun provideExpenseDao(db: SplitMateDatabase): ExpenseDao = db.expenseDao()

    @Provides
    fun provideNotificationDao(db: SplitMateDatabase): NotificationDao = db.notificationDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindExpenseRepository(impl: ExpenseRepositoryImpl): ExpenseRepository

    @Binds
    @Singleton
    abstract fun bindNotificationRepository(impl: NotificationRepositoryImpl): NotificationRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferences(impl: UserPreferencesDataStore): UserPreferences

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
}

@Module
@InstallIn(SingletonComponent::class)
object AppConfigModule {

    @Provides
    @SplashDelayMs
    fun provideSplashDelayMs(): Long = 1_800L
}

@Module
@InstallIn(SingletonComponent::class)
abstract class CameraModule {

    @Binds
    @Singleton
    abstract fun bindReceiptScanner(impl: MlKitReceiptScanner): ReceiptScanner
}

/** Adapters de Android. Separado dos repositórios para que os testes não o substituam junto. */
@Module
@InstallIn(SingletonComponent::class)
abstract class PlatformModule {

    @Binds
    @Singleton
    abstract fun bindStringProvider(impl: AndroidStringProvider): StringProvider
}

@Module
@InstallIn(SingletonComponent::class)
abstract class TransactionModule {

    @Binds
    abstract fun bindTransactionRunner(impl: RoomTransactionRunner): TransactionRunner
}
