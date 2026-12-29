package com.splitmate.presentation.notifications

import com.splitmate.util.TestFixtures
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NotificationsContractStateTest {

    @Test
    fun `isEmpty is true when not loading and notifications empty`() {
        val state = NotificationsContract.State(
            notifications = emptyList(),
            isLoading     = false
        )
        assertTrue(state.isEmpty)
    }

    @Test
    fun `isEmpty is false when still loading`() {
        val state = NotificationsContract.State(
            notifications = emptyList(),
            isLoading     = true
        )
        assertFalse(state.isEmpty)
    }

    @Test
    fun `isEmpty is false when notifications present`() {
        val state = NotificationsContract.State(
            notifications = listOf(TestFixtures.notification()),
            isLoading     = false
        )
        assertFalse(state.isEmpty)
    }

    @Test
    fun `isEmpty is false when loading with notifications`() {
        val state = NotificationsContract.State(
            notifications = listOf(TestFixtures.notification()),
            isLoading     = true
        )
        assertFalse(state.isEmpty)
    }
}
