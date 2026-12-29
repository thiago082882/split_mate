package com.splitmate.di

import android.content.Context
import androidx.room.Room
import com.splitmate.data.local.SplitMateDatabase
import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.dao.NotificationDao
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces   = [DatabaseModule::class]
)
object TestDatabaseModule {

    @Provides
    @Singleton
    fun provideInMemoryDatabase(@ApplicationContext context: Context): SplitMateDatabase =
        Room.inMemoryDatabaseBuilder(context, SplitMateDatabase::class.java)
            .allowMainThreadQueries()
            .build()

    @Provides
    fun provideExpenseDao(db: SplitMateDatabase): ExpenseDao = db.expenseDao()

    @Provides
    fun provideNotificationDao(db: SplitMateDatabase): NotificationDao = db.notificationDao()
}
