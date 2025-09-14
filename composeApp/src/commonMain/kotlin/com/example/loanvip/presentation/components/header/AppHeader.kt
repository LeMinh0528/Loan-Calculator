package com.example.loanvip.presentation.components.header

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.loanvip.presentation.theme.ColorsApp
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.ic_close
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AppHeader(
    title: String,
    onBackClick: () -> Unit,
) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp), // typical header height
            contentAlignment = Alignment.Center
        ) {
            // Title centered
            Text(
                text = title,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )

            // Close (X) button on the right
            IconButton(
                onClick = onBackClick,
                modifier = Modifier.align(Alignment.CenterEnd)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_close),
                    contentDescription = "Close"
                )
            }
        }

        // 👇 Line below header
        HorizontalDivider(
            Modifier.fillMaxWidth(),
            1.dp,
            ColorsApp.AccentColor
        )
    }
}

@Preview
@Composable
fun AppHeaderPreview() {
    AppHeader(title = "LoanVip", onBackClick = {})
}