package com.example.loanvip.presentation.navigation.graphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.loanvip.presentation.navigation.Screen
import com.example.loanvip.presentation.ui.authen.OnboardingScreen

fun NavGraphBuilder.authGraph(navController: NavHostController) {
    composable(Screen.Onboarding.route) {
        OnboardingScreen(onNavigateToDashboard = {
            navController.navigate(Screen.DashBoard.route)
        })
    }
//    composable(Screen.SignIn.route) { SignInScreen(navController) }
//    composable(Screen.SignUp.route) { SignUpScreen(navController) }
}
