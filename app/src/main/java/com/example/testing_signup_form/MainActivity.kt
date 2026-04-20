package com.example.testing_signup_form

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testing_signup_form.components.SignupScreen
import com.example.testing_signup_form.components.SuccessScreen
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

