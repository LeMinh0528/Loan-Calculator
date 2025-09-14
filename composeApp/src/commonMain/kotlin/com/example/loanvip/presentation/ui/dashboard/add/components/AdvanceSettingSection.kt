package com.example.loanvip.presentation.ui.dashboard.add.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.loanvip.domain.enums.PaymentType
import com.example.loanvip.presentation.theme.ColorsApp
import com.example.loanvip.presentation.theme.MarginApp
import com.example.loanvip.presentation.theme.PaddingApp
import com.example.loanvip.presentation.theme.RadiusSize
import com.example.loanvip.presentation.theme.SizeApp
import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.advanced_settings
import loanvip.composeapp.generated.resources.ic_arrow_down
import loanvip.composeapp.generated.resources.ic_arrow_dropdown
import loanvip.composeapp.generated.resources.ic_info
import loanvip.composeapp.generated.resources.ic_info_2
import loanvip.composeapp.generated.resources.payment_schedule
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun AdvanceSettingSection(
    paymentType: PaymentType,
    onPaymentTypeUpdate: (PaymentType) -> Unit = {}
) {
    val expanded = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                stringResource(Res.string.advanced_settings),
                style = MaterialTheme.typography.titleLarge
            )
            Icon(
                painter = painterResource(Res.drawable.ic_arrow_dropdown),
                contentDescription = null,
                tint = ColorsApp.Grey,
                modifier = Modifier.size(SizeApp.s24)
            )
        }
        Spacer(modifier = Modifier.height(height = MarginApp.m8))
        Box(
            modifier = Modifier.background(ColorsApp.PagerDotColor)
                .fillMaxWidth()
                .border(
                    shape = RoundedCornerShape(RadiusSize.r8),
                    width = SizeApp.s1,
                    color = ColorsApp.AccentColor
                )
                .padding(PaddingApp.p12),
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(Res.string.payment_schedule))
                        Spacer(modifier = Modifier.width(MarginApp.m4))
                        Icon(
                            painter = painterResource(Res.drawable.ic_info_2),
                            contentDescription = null,
                            tint = ColorsApp.Grey,
                            modifier = Modifier.size(SizeApp.s16)
                        )
                    }
                    Text(stringResource(paymentType.getStringResource()))

                }
            }
        }
    }
}

@Preview
@Composable
fun AdvanceSettingSectionView() {
    AdvanceSettingSection(paymentType = PaymentType.Annuity)
}