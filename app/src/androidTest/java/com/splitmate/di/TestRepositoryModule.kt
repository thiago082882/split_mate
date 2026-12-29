package com.splitmate.di

import com.splitmate.data.local.dao.ExpenseDao
import com.splitmate.data.local.dao.NotificationDao
import com.splitmate.data.repository.ExpenseRepositoryImpl
import com.splitmate.data.repository.NotificationRepositoryImpl
import com.splitmate.domain.repository.ExpenseRepository
import com.splitmate.domain.repository.NotificationRepository
import com.splitmate.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Fake UserRepository used by UI tests. Supports setting the name
 * before each test so navigation starts from the correct screen.
 */
@Singleton
class FakeUserRepository @Inject constructor() : UserRepository {

    // SharedFlow with replay=1 but NO initial value.
    // SplashViewModel calls `.first()` which suspends until setName() is called,
    // so the Activity never navigates away from Splash before @Before runs.
    private val _name = MutableSharedFlow<String>(replay = 1, extraBufferCapacity = 1)

    override val userName: Flow<String> = _name

    override suspend fun saveUserName(name: String) {
        _name.emit(name)
    }

    fun setName(name: String) {
        _name.tryEmit(name)
    }
}

/**
 * Replaces the production RepositoryModule with test versions.
 *
 * - UserRepository → FakeUserRepository (in-memory, controllable via setName)
 * - ExpenseRepository / NotificationRepository → real Room-backed implementations
 *   using the in-memory database provided by TestDatabaseModule. This means UI
 *   tests that insert records via the injected repository will be visible to the
 *   ViewModels under test, just like in production.
 */
@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces   = [RepositoryModule::class]
)
object TestRepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(): UserRepository = FakeUserRepository()

    @Provides
    @Singleton
    fun provideExpenseRepository(dao: ExpenseDao): ExpenseRepository =
        ExpenseRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideNotificationRepository(dao: NotificationDao): NotificationRepository =
        NotificationRepositoryImpl(dao)
}
