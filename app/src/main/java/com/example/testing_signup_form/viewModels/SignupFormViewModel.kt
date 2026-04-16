package com.example.testing_signup_form.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.testing_signup_form.models.User


class SignupFormViewModel : ViewModel() {
    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var school by mutableStateOf("")
    var education by mutableStateOf("")
    var cprNumber by mutableStateOf("")
    var errorMessage by mutableStateOf("")

    val users: MutableList<User> = mutableStateListOf()

    fun onNameChange(value: String) {
        name = value
    }

    fun onEmailChange(value: String) {
        email = value
    }

    fun onSchoolChange(value: String) {
        school = value
    }

    fun onEducationChange(value: String) {
        education = value
    }

    fun onCprChange(value: String) {
        cprNumber = value
    }

    fun signup(): Boolean {
        if (name.isBlank() || email.isBlank() || cprNumber.isBlank()) {
            errorMessage = "Name, email and CPR number are required"
            return false
        }

        if (isEmailValid(email)) {
            errorMessage = "Email is invalid"
            return false
        }

        if (!isValidCpr(cprNumber)) {
            errorMessage = "CPR number is invalid"
            return false
        }

        users.add(
            User(
                name = name,
                email = email,
                school = school,
                education = education,
                cprNumber = cprNumber
            )
        )

        // Intentional weakness: does not clear old fields after signup
        // Intentional weakness: does not prevent duplicate emails
        errorMessage = ""
        return true
    }

    fun isValidCpr(cpr: String): Boolean {
        return cpr.contains("-")
    }

    fun isEmailValid(email:String): Boolean {
        return !email.contains("@")
    }
}