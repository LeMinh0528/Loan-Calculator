package com.example.loanvip.presentation.ui.dashboard.components.calculation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.example.loanvip.presentation.theme.PaddingApp
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.calculation
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CalculationItem(
    title: StringResource,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = stringResource(title))

        // Dotted line between label and value
        Spacer(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = PaddingApp.p8)
                .drawBehind {
                    val strokeWidth = 2f
                    val dashWidth = 6f
                    val dashGap = 6f
                    val y = size.height / 2

                    var x = 0f
                    while (x < size.width) {
                        drawLine(
                            color = Color.LightGray,
                            start = Offset(x, y),
                            end = Offset(x + dashWidth, y),
                            strokeWidth = strokeWidth
                        )
                        x += dashWidth + dashGap
                    }
                }
        )
        Text(value)
    }
}

@Preview
@Composable
fun CalculationItemPreview() {
    CalculationItem(
        title = Res.string.calculation,
        value = "value"
    )

}