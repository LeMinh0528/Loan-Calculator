package com.example.loanvip.presentation.ui.dashboard.setting

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.loanvip.presentation.components.header.AppHeader
import com.example.loanvip.presentation.theme.AppScaffold
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.hello_loan_vip
import org.jetbrains.compose.resources.stringResource

@Composable
fun SettingScreen() {
    AppScaffold(containerColor = Color.White) {
        Column {
            AppHeader(title = stringResource(Res.string.hello_loan_vip), onBackClick = {
            })
        }
    }
}