package com.example.loanvip.domain.modals.loan

import kotlinx.datetime.LocalDate

data class DifferentiatedLoanResponse(
    val firstMonthPayment: Double,
    override val totalPaid: Double,
    override val totalInterest: Double,
    override val endDate: LocalDate,
    override val monthlyPayments: List<MonthlyPayment>,
) : LoanResponse()