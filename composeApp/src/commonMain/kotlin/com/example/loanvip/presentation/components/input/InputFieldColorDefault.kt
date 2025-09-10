package com.example.loanvip.presentation.components.input

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import com.example.loanvip.presentation.theme.Colors

object InputFieldColorDefault {
    val colors: TextFieldColors
        @Composable get() = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Colors.Blue200, // Blue border when focused
            unfocusedBorderColor = Colors.Grey, // When unfocused
            cursorColor = Colors.Blue, // Cursor color
            focusedLabelColor = Colors.Blue, // Label color when focused
            focusedContainerColor = Colors.PrimaryVariantColor, // Light blue background when focused
            unfocusedContainerColor =  Colors.Grey, // Light gray background when unfocused
        )
}