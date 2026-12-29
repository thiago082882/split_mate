package com.splitmate.presentation.onboarding

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OnboardingContractStateTest {

    @Test
    fun `isButtonEnabled is false for blank name`() {
        assertFalse(OnboardingContract.State(name = "").isButtonEnabled)
    }

    @Test
    fun `isButtonEnabled is false for whitespace only name`() {
        assertFalse(OnboardingContract.State(name = "   ").isButtonEnabled)
    }

    @Test
    fun `isButtonEnabled is true for non-blank name`() {
        assertTrue(OnboardingContract.State(name = "João").isButtonEnabled)
    }

    @Test
    fun `isButtonEnabled is true for single character name`() {
        assertTrue(OnboardingContract.State(name = "A").isButtonEnabled)
    }

    @Test
    fun `isButtonEnabled is true for name with surrounding spaces`() {
        assertTrue(OnboardingContract.State(name = "  X  ").isButtonEnabled)
    }
}
