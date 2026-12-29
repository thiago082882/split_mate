package com.splitmate.data.local

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.splitmate.util.AndroidTestFixtures
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomTransactionRunnerTest {

    private val database = Room.inMemoryDatabaseBuilder(
        InstrumentationRegistry.getInstrumentation().targetContext,
        SplitMateDatabase::class.java
    ).build()

    @After
    fun tearDown() = database.close()

    @Test
    fun failureRollsBackEveryWrite() = runBlocking {
        val result = runCatching {
            RoomTransactionRunner(database).run {
                database.expenseDao().insertExpense(AndroidTestFixtures.expenseEntity())
                error("forced failure")
            }
        }

        assertTrue(result.isFailure)
        assertEquals(0, database.expenseDao().getAllExpenses().first().size)
    }
}
