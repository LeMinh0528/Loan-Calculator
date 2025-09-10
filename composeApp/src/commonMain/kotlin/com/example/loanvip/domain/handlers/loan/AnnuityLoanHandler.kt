package com.example.loanvip.domain.handlers.loan

import com.example.loanvip.domain.modals.loan.AnnuityLoanResponse
import com.example.loanvip.domain.modals.loan.LoanInput
import com.example.loanvip.domain.modals.loan.MonthlyPayment
import com.example.loanvip.utils.number.NumberUtils
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.plus
import kotlin.math.pow

class AnnuityLoanHandler {
    companion object {
        fun calculate(input: LoanInput): AnnuityLoanResponse {
            // calculate EMI:
            val principal = input.principal
            val annualRate = input.interestRate
            val termInMonth = NumberUtils.getMonthlyTerm(input.term, input.termType)
            val emi = calculateEMI(principal, annualRate, termInMonth)

            // calculate total:
            val totalPaid = emi * termInMonth
            val totalInterest = totalPaid - principal
            val endDate = input.inputDate.plus(DatePeriod(months = termInMonth))

            // calculate list of monthly payments:
            val monthlyPayments = calculateMonthlyPayments(emi, input)

            // return response:
            return AnnuityLoanResponse(
                emi = emi,
                totalPaid = totalPaid,
                totalInterest = totalInterest,
                endDate = endDate,
                monthlyPayments = monthlyPayments,
            )
        }

        /**
         * Calculate the Equated Monthly Installment (EMI) for a loan.
         *
         * Formula:
         *   EMI = [ P * r * (1 + r)^n ] / [ (1 + r)^n - 1 ]
         *
         * Where:
         *   - P = principal (total loan amount)
         *   - n = number of months (loan term)
         *   - r = monthly interest rate (annualRatePercent / 12 / 100)
         *
         * Explanation:
         *   - (1 + r)^n represents compound growth over n months.
         *   - Numerator: P * r * (1 + r)^n → applies interest to principal.
         *   - Denominator: (1 + r)^n - 1 → adjusts for total repayment periods.
         *   - Together, this ensures equal monthly payments covering both principal and interest.
         *
         * Special case:
         *   - If r = 0 (no interest), EMI = P / n.
         */
        fun calculateEMI(principal: Double, annualRate: Double, months: Int): Double {
            val r = annualRate / 12 / 100
            return if (r == 0.0) {
                principal / months
            } else {
                val factor = (1 + r).pow(months.toDouble())
                principal * r * factor / (factor - 1)
            }
        }

        fun calculateMonthlyPayments(
            emi: Double,
            input: LoanInput
        ): List<MonthlyPayment> {
            val result = arrayListOf<MonthlyPayment>()
            val termInMonth = NumberUtils.getMonthlyTerm(input.term, input.termType)
            val annualRate = input.interestRate / 12 / 100
            var balance = input.principal
            for(i in 1..termInMonth) {
                val interest = balance * annualRate
                val principal = emi - interest
                balance = balance - principal
                if (balance < 0) balance = 0.0
                val monthlyPayment = MonthlyPayment(
                    paidDate = input.inputDate.plus(DatePeriod(months = i)),
                    principal = principal,
                    interest = interest,
                    balance = balance,
                )
                result.add(monthlyPayment)
            }
            return result
        }
    }
}