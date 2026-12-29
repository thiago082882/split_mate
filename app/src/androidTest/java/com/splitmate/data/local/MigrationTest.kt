package com.splitmate.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MigrationTest {

    @get:Rule
    val helper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        SplitMateDatabase::class.java
    )

    @Test
    fun migrate1To2_convertsReaisToCents() {
        helper.createDatabase(DB, 1).use { db ->
            db.execSQL("INSERT INTO expenses VALUES (7, 'Jantar', 'FOOD', 100.0, 33.333333333333336, 3, 0, 0, 123)")
            db.execSQL("INSERT INTO notifications VALUES (9, 7, 't', 'b', 'Comida', 10.1, 99.99, 3, 1, 456)")
        }

        helper.runMigrationsAndValidate(DB, 2, true, MIGRATION_1_2).use { db ->
            db.query("SELECT id, totalAmountCents, perPersonAmountCents, timestamp FROM expenses").use {
                assertTrue(it.moveToFirst())
                assertEquals(listOf(7L, 10_000L, 3_333L, 123L), (0..3).map(it::getLong))
            }
            db.query("SELECT perPersonCents, totalAmountCents, isRead FROM notifications").use {
                assertTrue(it.moveToFirst())
                assertEquals(listOf(1_010L, 9_999L, 1L), (0..2).map(it::getLong))
            }
        }
    }

    private companion object {
        const val DB = "migration-test"
    }
}
