package com.example.loanvip

import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.example.loanvip.presentation.navigation.AppNavHost
import com.example.loanvip.presentation.theme.AppTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    AppTheme {
        val navigator = rememberNavController()
        AppNavHost(navigator)
    }
}