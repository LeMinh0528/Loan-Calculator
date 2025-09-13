package com.example.loanvip.presentation.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import com.example.loanvip.presentation.theme.FontSize
import com.example.loanvip.presentation.theme.PaddingApp
import com.example.loanvip.presentation.theme.RadiusSize
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.interest_rate
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun InputApp(
    value: String,
    onValueChange: (String) -> Unit,
    onExpandClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    headerTitle: StringResource,
    headerType: InputHeaderType = InputHeaderType.TITLE,
    placeholder: String = "",
    singleLine: Boolean = true,
    textStyle: TextStyle = TextStyle.Default,
    shape: Shape = RoundedCornerShape(RadiusSize.r12),
    backgroundColor: Color = Color(0xFFF5F5F5),
    borderColor: Color = Color.Gray,
) {
    Column(modifier = modifier) {
        InputHeader(
            type = headerType,
            title = headerTitle,
            onExpandClick = onExpandClick
        )
        Spacer(modifier = Modifier.height(PaddingApp.p4))
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = singleLine,
            textStyle = textStyle.copy(color = Color.Black),
            modifier = Modifier
                .fillMaxWidth()
                .background(backgroundColor, shape)
                .border(RadiusSize.r1, borderColor, shape)
                .padding(horizontal = PaddingApp.p16, vertical = PaddingApp.p12),
            decorationBox = { innerTextField ->
                Box(contentAlignment = Alignment.CenterStart) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = textStyle.copy(color = Color.Gray)
                        )
                    }
                    innerTextField()
                }
            }
        )
    }
}

@Preview
@Composable
fun InputAppTitlePreview() {
    InputApp(
        headerTitle = Res.string.interest_rate,
        headerType = InputHeaderType.TITLE,
        value = "",
        onValueChange = {},
        placeholder = "0 %",
        textStyle = TextStyle(fontSize = FontSize.f16),
    )
}
@Preview
@Composable
fun InputAppSelectPreview() {
    InputApp(
        headerTitle = Res.string.interest_rate,
        headerType = InputHeaderType.SELECT,
        value = "",
        onValueChange = {},
        placeholder = "0 %",
        textStyle = TextStyle(fontSize = FontSize.f16),
    )
}