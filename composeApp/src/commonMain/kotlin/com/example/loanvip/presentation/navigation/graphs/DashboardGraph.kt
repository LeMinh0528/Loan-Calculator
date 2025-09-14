package com.example.loanvip.presentation.navigation.graphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.loanvip.presentation.navigation.Screen
import com.example.loanvip.presentation.ui.dashboard.add.AddNewLoanScreen
import com.example.loanvip.presentation.ui.dashboard.home.HomeScreen
import com.example.loanvip.presentation.ui.dashboard.setting.SettingScreen

fun NavGraphBuilder.mainGraph(navController: NavHostController) {
    composable(Screen.DashBoard.route) {
        AddNewLoanScreen(
            onBackClick = {
                navController.popBackStack()
            }
        )
    }
    composable(Screen.Home.route) { HomeScreen() }
    composable(Screen.Setting.route) { SettingScreen() }
}