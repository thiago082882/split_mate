package com.splitmate.data.preferences

import app.cash.turbine.test
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class UserRepositoryImplTest {

    // Mock the interface, not the concrete DataStore class —
    // avoids Android Context dependency in unit tests.
    private lateinit var dataStore: UserPreferences
    private lateinit var repository: UserRepositoryImpl

    @Before
    fun setUp() {
        dataStore  = mockk(relaxed = true)
        repository = UserRepositoryImpl(dataStore)
    }

    @Test
    fun `userName flow delegates to dataStore`() = runTest {
        every { dataStore.userName } returns flowOf("João")

        repository.userName.test {
            assertEquals("João", awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `userName emits empty string when dataStore has no name`() = runTest {
        // DataStore returns empty string when no name is stored (orEmpty() on null).
        every { dataStore.userName } returns flowOf("")

        repository.userName.test {
            assertEquals("", awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `saveUserName delegates to dataStore`() = runTest {
        repository.saveUserName("Maria")
        coVerify(exactly = 1) { dataStore.saveUserName("Maria") }
    }

    @Test
    fun `saveUserName delegates empty string to dataStore`() = runTest {
        repository.saveUserName("")
        coVerify(exactly = 1) { dataStore.saveUserName("") }
    }

    @Test
    fun `userName emits multiple values`() = runTest {
        every { dataStore.userName } returns flow {
            emit("Ana")
            emit("Paulo")
        }

        repository.userName.test {
            assertEquals("Ana",   awaitItem())
            assertEquals("Paulo", awaitItem())
            awaitComplete()
        }
    }
}
