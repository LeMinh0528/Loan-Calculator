package com.example.loanvip.presentation.navigation

sealed class Screen(val route: String) {
    // Onboarding & Auth
    object Onboarding : Screen("onboarding")
    object SignIn : Screen("sign_in")
    object SignUp : Screen("sign_up")

    // Main App Tabs
    object DashBoard : Screen("dashboard")
    object Home : Screen("home")
    object Profile : Screen("profile")
}