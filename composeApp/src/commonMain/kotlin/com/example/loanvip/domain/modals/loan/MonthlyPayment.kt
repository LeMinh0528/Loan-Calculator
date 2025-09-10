package com.example.loanvip.domain.modals.loan

import kotlinx.datetime.LocalDate

data class MonthlyPayment(
    val paidDate: LocalDate,
    val principal: Double,
    val interest: Double,
    val balance: Double,
)