package com.example.loanvip.presentation.components.input

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import com.example.loanvip.presentation.theme.ColorsApp

object InputFieldColorDefault {
    val colors: TextFieldColors
        @Composable get() = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ColorsApp.Blue200, // Blue border when focused
            unfocusedBorderColor = ColorsApp.Grey, // When unfocused
            cursorColor = ColorsApp.Blue, // Cursor color
            focusedLabelColor = ColorsApp.Blue, // Label color when focused
            focusedContainerColor = ColorsApp.PrimaryVariantColor, // Light blue background when focused
            unfocusedContainerColor =  ColorsApp.Grey, // Light gray background when unfocused
        )
}