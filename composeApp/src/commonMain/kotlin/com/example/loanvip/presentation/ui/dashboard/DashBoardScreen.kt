package com.example.loanvip.presentation.ui.dashboard

import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.loanvip.presentation.components.header.AppHeader
import com.example.loanvip.presentation.components.input.InputFieldColorDefault
import com.example.loanvip.presentation.theme.AppScaffold
import com.example.loanvip.presentation.ui.authen.OnboardingScreen
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.hello_loan_vip
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DashBoardScreen() {
    var txt by remember { mutableStateOf("") }
    val interactionSource = remember { MutableInteractionSource() }
    // Pretend the field is focused
//    LaunchedEffect(Unit) {
//        interactionSource.emit(FocusInteraction.Focus())
//    }

    AppScaffold(containerColor = Color.White) {
        Column {
            AppHeader(title = stringResource(Res.string.hello_loan_vip), onBackClick = {})
            Text(text = stringResource(Res.string.hello_loan_vip))

            OutlinedTextField(
                value = txt,
                onValueChange = { txt = it },
                shape = RoundedCornerShape(16.dp), // 👈 Rounded corners
                placeholder = { Text("VND 0") },
                singleLine = true,
                colors = InputFieldColorDefault.colors,
                interactionSource = interactionSource
            )

        }
    }
}

@Preview()
@Composable
fun DashBoardScreenPreview() {
    DashBoardScreen()
}