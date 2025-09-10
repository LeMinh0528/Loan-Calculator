package com.example.loanvip.domain.modals.loan

import com.example.loanvip.domain.enums.PaymentType
import com.example.loanvip.domain.enums.TermType
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

data class LoanInput(
    val principal: Double,

    /**
     * Yearly interest rate
     */
    val interestRate: Double,
    val term: Int,
    val termType: TermType,
    val paymentType: PaymentType,
    val inputDate: LocalDate,
)