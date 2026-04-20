package com.example.testing_signup_form.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.testing_signup_form.viewModels.SignupFormViewModel


@Composable
fun SignupScreen(
    navController: NavHostController,
    signupFormViewModel: SignupFormViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("signupScreen"),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Sign up",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = signupFormViewModel.name,
            onValueChange = signupFormViewModel::onNameChange,
            label = { Text("Name") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("nameField")
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = signupFormViewModel.email,
            onValueChange = signupFormViewModel::onEmailChange,
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("emailField")
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = signupFormViewModel.school,
            onValueChange = signupFormViewModel::onSchoolChange,
            label = { Text("School") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("schoolField")
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = signupFormViewModel.education,
            onValueChange = signupFormViewModel::onEducationChange,
            label = { Text("Education") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("educationField")
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = signupFormViewModel.cprNumber,
            onValueChange = signupFormViewModel::onCprChange,
            label = { Text("CPR number") },
            placeholder = { Text("DDMMYY-1234") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("cprField")
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (signupFormViewModel.errorMessage.isNotEmpty()) {
            Text(
                text = signupFormViewModel.errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.testTag("errorMessage")
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Button(
            onClick = {
                val success = signupFormViewModel.signup()
                if (success) {
                    navController.navigate("success")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("signupButton")
        ) {
            Text("Create account")
        }

        Spacer(modifier = Modifier.height(24.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Registered users",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("usersList")
        ) {
            items(signupFormViewModel.users) { user ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = user.name,
                            modifier = Modifier.testTag("userName")
                        )
                        Text(text = user.email)
                        Text(text = user.school)
                        Text(text = user.education)
                        Text(text = user.cprNumber)
                    }
                }
            }
        }
    }
}