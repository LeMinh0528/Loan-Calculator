package com.example.loanvip.presentation.theme

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AppScaffold(
//    showTopBar: Boolean = true,
//    showBottomBar: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.background, // 👈 new param
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = Modifier.padding(WindowInsets.safeDrawing.asPaddingValues()),
//        topBar = {
//            if (showTopBar) TopAppBar(title = { Text("Loan VIP") })
//        },
//        bottomBar = {
//            if (showBottomBar) BottomNav()
//        }
        containerColor = containerColor
    ) { innerPadding ->
        content(innerPadding)
    }
}