package com.example.loanvip.presentation.navigation

sealed class Screen(val route: String) {
    // Onboarding & Auth
    object Onboarding : Screen("onboarding")

    // Main App Tabs
    object DashBoard : Screen("dashboard")
    object Home : Screen("home")
    object Setting : Screen("setting")
}