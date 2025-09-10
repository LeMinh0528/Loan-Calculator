package com.example.loanvip.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.loanvip.presentation.navigation.graphs.authGraph
import com.example.loanvip.presentation.navigation.graphs.mainGraph

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screen.Onboarding.route
    ) {
        authGraph(navController)
        mainGraph(navController)
    }
}