package com.example.loanvip.presentation.ui.dashboard.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.example.loanvip.domain.enums.PaymentType
import com.example.loanvip.domain.modals.loan.MonthlyPayment
import com.example.loanvip.presentation.components.button.ButtonWithIconApp
import com.example.loanvip.presentation.components.header.AppHeader
import com.example.loanvip.presentation.components.input.InputApp
import com.example.loanvip.presentation.components.input.InputHeaderType
import com.example.loanvip.presentation.theme.AppScaffold
import com.example.loanvip.presentation.theme.ColorsApp
import com.example.loanvip.presentation.theme.FontSize
import com.example.loanvip.presentation.theme.MarginApp
import com.example.loanvip.presentation.theme.PaddingApp
import com.example.loanvip.presentation.ui.dashboard.add.components.AdvanceSettingSection
import com.example.loanvip.presentation.ui.dashboard.add.components.calculation.CalculationSection
import kotlinx.datetime.LocalDate
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.hello_loan_vip
import loanvip.composeapp.generated.resources.ic_check
import loanvip.composeapp.generated.resources.interest_rate
import loanvip.composeapp.generated.resources.loan_term_years
import loanvip.composeapp.generated.resources.principal_amount
import loanvip.composeapp.generated.resources.save
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AddNewLoanScreen(onBackClick: () -> Unit = {}) {
    var principalAmount by remember { mutableStateOf("") }
    var loanTerm by remember { mutableStateOf("") }
    var interestRate by remember { mutableStateOf("") }
    var paymentType by remember { mutableStateOf(PaymentType.Annuity) }
    var monthlyPayment = MonthlyPayment(
        LocalDate(2023, 12, 12),
        2000000.0, 3.0, 40000000.0
    )

    AppScaffold(containerColor = Color.White) {
        Column {
            AppHeader(title = stringResource(Res.string.hello_loan_vip), onBackClick = {
                onBackClick()
            })
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(PaddingApp.p12)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(modifier = Modifier.height(PaddingApp.p8))
                    InputApp(
                        modifier = Modifier.fillMaxWidth(),
                        headerTitle = Res.string.principal_amount,
                        headerType = InputHeaderType.SELECT,
                        onExpandClick = {
                            println("onExpandClick")
                        },
                        value = principalAmount,
                        onValueChange = { principalAmount = it },
                        placeholder = "VND 0",
                        textStyle = TextStyle(fontSize = FontSize.f16)
                    )
                    Spacer(modifier = Modifier.height(PaddingApp.p16))
                    AdvanceSettingSection(paymentType)
                    Spacer(modifier = Modifier.height(PaddingApp.p16))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(PaddingApp.p8)
                    ) {
                        InputApp(
                            headerTitle = Res.string.loan_term_years,
                            headerType = InputHeaderType.SELECT,
                            onExpandClick = {
                                println("onExpandClick")
                            },
                            value = loanTerm,
                            onValueChange = { loanTerm = it },
                            placeholder = "0 years",
                            textStyle = TextStyle(fontSize = FontSize.f16),
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        InputApp(
                            headerTitle = Res.string.interest_rate,
                            headerType = InputHeaderType.TITLE,
                            value = interestRate,
                            onValueChange = { interestRate = it },
                            placeholder = "0 %",
                            textStyle = TextStyle(fontSize = FontSize.f16),
                            modifier = Modifier.weight(1f, fill = false)
                        )
                    }
                    Spacer(modifier = Modifier.height(MarginApp.m16))
                    CalculationSection(monthlyPayment)
                    Spacer(modifier = Modifier.height(MarginApp.m16))
                }
                ButtonWithIconApp(
                    title = Res.string.save,
                    icon = Res.drawable.ic_check,
                    onClick = {
                        println("onClick")
                    },
                    backgroundColor = ColorsApp.AccentColor,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview()
@Composable
fun AddNewLoanScreenPreview() {
    AddNewLoanScreen()
}