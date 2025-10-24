package com.example.gamerapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.gamerapp.ui.screens.*

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object ForgotPassword : Screen("forgot_password")
    object OTPValidation : Screen("otp/{code}") {
        fun createRoute(code: String) = "otp/$code"
    }
    object ResetPassword : Screen("reset_password")
    object Home : Screen("home")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) { SplashScreen(navController) }
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.SignUp.route) { SignUpScreen(navController) }
        composable(Screen.ForgotPassword.route) { ForgotPasswordScreen(navController) }
        composable(
            route = Screen.OTPValidation.route,
            arguments = listOf(navArgument("code") {
                type = NavType.StringType
                defaultValue = "1234"
            })
        ) { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: "1234"
            OTPValidationScreen(navController, code)
        }
        composable(Screen.ResetPassword.route) { ResetPasswordScreen(navController) }
        composable(Screen.Home.route) { HomeScreen(navController) }
    }
}