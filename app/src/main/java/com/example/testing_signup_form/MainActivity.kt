package com.example.testing_signup_form

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testing_signup_form.viewModels.SignupFormViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    val signupFormViewModel = viewModel<SignupFormViewModel>();
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "signup"
    ) {
        composable("signup") {
            SignupScreen(
                navController = navController,
                signupFormViewModel = signupFormViewModel
            )
        }

        composable("success") {
            SuccessScreen(
                navController = navController,
                signupFormViewModel = signupFormViewModel
            )
        }
    }
}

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