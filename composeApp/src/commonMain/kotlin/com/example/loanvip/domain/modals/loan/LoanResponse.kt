package com.example.loanvip.domain.modals.loan

import kotlinx.datetime.LocalDate

sealed class LoanResponse {
    abstract val totalPaid: Double
    abstract val totalInterest: Double
    abstract val endDate: LocalDate
    abstract val monthlyPayments: List<MonthlyPayment>
}
