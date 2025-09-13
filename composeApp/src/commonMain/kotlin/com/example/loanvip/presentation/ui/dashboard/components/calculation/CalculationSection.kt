package com.example.loanvip.presentation.ui.dashboard.components.calculation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.loanvip.domain.modals.loan.MonthlyPayment
import com.example.loanvip.presentation.theme.Colors
import com.example.loanvip.presentation.theme.PaddingApp
import com.example.loanvip.presentation.theme.RadiusSize
import com.example.loanvip.presentation.theme.SizeApp
import kotlinx.datetime.LocalDate
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.calculation
import loanvip.composeapp.generated.resources.ic_close
import loanvip.composeapp.generated.resources.ic_info
import loanvip.composeapp.generated.resources.loan_term
import loanvip.composeapp.generated.resources.monthly_payment
import loanvip.composeapp.generated.resources.payment_schedule
import loanvip.composeapp.generated.resources.total_interest
import loanvip.composeapp.generated.resources.total_paid
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CalculationSection(monthlyPayment: MonthlyPayment) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .background(
                shape = RoundedCornerShape(RadiusSize.r12),
                color = Colors.White
            )
            .border(
                width = SizeApp.s1,
                color = Colors.Blue200,
                shape = RoundedCornerShape(RadiusSize.r12)
            )
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(PaddingApp.p16)
        ) {
            Text(stringResource(Res.string.calculation))
            Spacer(modifier = Modifier.height(PaddingApp.p8))
            CalculationItem(
                title = Res.string.monthly_payment,
                value = "d 83.999.999"
            )
            Spacer(modifier = Modifier.height(PaddingApp.p8))
            CalculationItem(
                title = Res.string.total_paid,
                value = "d 83.999.999"
            )
            Spacer(modifier = Modifier.height(PaddingApp.p8))
            CalculationItem(
                title = Res.string.total_interest,
                value = "d 83.999.999"
            )
            Spacer(modifier = Modifier.height(PaddingApp.p8))
            CalculationItem(
                title = Res.string.loan_term,
                value = "d 83.999.999"
            )
            Spacer(modifier = Modifier.height(PaddingApp.p8))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        // open payment schedule screen
                    },
            ) {
                Icon(
                    painter = painterResource(Res.drawable.ic_info),
                    contentDescription = "Close",
                    tint = Colors.Blue
                )
                Spacer(modifier = Modifier.width(PaddingApp.p8))
                Text(stringResource(Res.string.payment_schedule), color = Colors.Blue)
            }

        }
    }
}

@Preview
@Composable
fun CalculationSectionPreview() {
    CalculationSection(
        monthlyPayment = MonthlyPayment(
            LocalDate(2023, 12, 12),
            2000000.0, 3.0, 40000000.0
        )
    )
}