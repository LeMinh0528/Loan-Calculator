package com.example.loanvip.domain.handlers.loan

import com.example.loanvip.domain.enums.PaymentType
import com.example.loanvip.domain.modals.loan.LoanInput
import com.example.loanvip.domain.modals.loan.LoanResponse

class LoanCalculateHandler {
    fun calculateLoan(input: LoanInput): LoanResponse {
        return when (input.paymentType) {
            PaymentType.Annuity -> AnnuityLoanHandler.calculate(input)
            PaymentType.Differentiated -> DifferentiatedLoanHandler.calculate(input)
        }
    }
}