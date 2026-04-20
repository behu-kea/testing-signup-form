package com.example.testing_signup_form.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.testing_signup_form.viewModels.SignupFormViewModel


@Composable
fun SuccessScreen(
    navController: NavHostController,
    signupFormViewModel: SignupFormViewModel
) {
    val latestUser = signupFormViewModel.users.lastOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("successScreen"),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Signup successful",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (latestUser != null) {
            Text(
                text = "Welcome ${latestUser.name}",
                modifier = Modifier.testTag("welcomeText")
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Email: ${latestUser.email}")
            Text(text = "School: ${latestUser.school}")
            Text(text = "Education: ${latestUser.education}")
            Text(text = "CPR: ${latestUser.cprNumber}")
        } else {
            Text("No user found")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                navController.navigate("signup")
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("backButton")
        ) {
            Text("Back to signup")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                navController.navigate("success")
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("goAgainButton"),
            colors = ButtonDefaults.buttonColors()
        ) {
            Text("Go to success again")
        }
    }
}