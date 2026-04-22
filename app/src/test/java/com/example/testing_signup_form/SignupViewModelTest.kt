package com.example.testing_signup_form

import com.example.testing_signup_form.viewModels.SignupFormViewModel
import junit.framework.TestCase.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SignupViewModelTest {

    @Test
    fun `cpr is valid when it contains dash`() {
        val viewModel = SignupFormViewModel()

        assertEquals(true, viewModel.isValidCpr("120598-1234"));
        assertEquals(false, viewModel.isValidCpr("1205981234"));
    }
}