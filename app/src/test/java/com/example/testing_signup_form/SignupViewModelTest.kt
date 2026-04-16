package com.example.testing_signup_form

import com.example.testing_signup_form.viewModels.SignupFormViewModel
import org.junit.Assert.assertTrue
import org.junit.Test

class SignupViewModelTest {

    @Test
    fun `cpr is valid when it contains dash`() {
        val viewModel = SignupFormViewModel()

        val result = viewModel.isValidCpr("120598-1234")

        assertTrue(result)
    }
}