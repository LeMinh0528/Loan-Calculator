package com.example.loanvip.presentation.components.input

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.loanvip.presentation.theme.SizeApp
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.ic_arrow_down
import loanvip.composeapp.generated.resources.interest_rate
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun InputHeader(
    type: InputHeaderType,
    title: StringResource,
    onExpandClick: (() -> Unit)? = null,
) {
    when (type) {
        InputHeaderType.TITLE -> InputHeaderTitle(title)
        InputHeaderType.SELECT -> InputHeaderSelect(title, onExpandClick)
    }
}

@Composable
private fun InputHeaderTitle(title: StringResource) {
    Row {
        Text(
            text = stringResource(title).uppercase(),
            style = MaterialTheme.typography.titleSmall
        )
    }
}

@Composable
private fun InputHeaderSelect(title: StringResource, onExpandClick: (() -> Unit)?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onExpandClick?.invoke() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(title).uppercase(),
            style = MaterialTheme.typography.titleSmall
        )
        Spacer(modifier = Modifier.width(SizeApp.s4))
        Icon(
            painter = painterResource(Res.drawable.ic_arrow_down),
            modifier = Modifier.size(SizeApp.s16),
            contentDescription = "Expanded"
        )
    }
}

@Preview
@Composable
fun InputHeaderPreview() {
    InputHeader(
        type = InputHeaderType.SELECT,
        title = Res.string.interest_rate
    )
}