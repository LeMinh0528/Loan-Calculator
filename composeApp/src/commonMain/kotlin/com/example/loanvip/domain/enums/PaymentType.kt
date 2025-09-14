package com.example.loanvip.domain.enums

import loanvip.composeapp.generated.resources.Res
import loanvip.composeapp.generated.resources.annuity
import loanvip.composeapp.generated.resources.differentiated
import org.jetbrains.compose.resources.StringResource

enum class PaymentType {
    Annuity,
    Differentiated;

    fun getStringResource() : StringResource {
        return when (this) {
            Annuity -> Res.string.annuity
            Differentiated -> Res.string.differentiated
        }
    }
}