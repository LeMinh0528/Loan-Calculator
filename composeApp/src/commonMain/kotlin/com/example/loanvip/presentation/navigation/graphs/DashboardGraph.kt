package com.example.loanvip.presentation.navigation.graphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.loanvip.presentation.navigation.Screen
import com.example.loanvip.presentation.ui.dashboard.DashBoardScreen

fun NavGraphBuilder.mainGraph(navController: NavHostController) {
    composable(Screen.DashBoard.route) { DashBoardScreen(
        onBackClick = {
            navController.popBackStack()
        }
    ) }
//    composable(Screen.Home.route) { HomeScreen(navController) }
//    composable(Screen.Profile.route) { ProfileScreen(navController) }
}