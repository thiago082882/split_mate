package com.splitmate.data.preferences

import com.splitmate.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val dataStore: UserPreferences
) : UserRepository {
   
    override val userName: Flow<String>
        get() = dataStore.userName

    override suspend fun saveUserName(name: String) = dataStore.saveUserName(name)
}
