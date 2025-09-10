package com.example.loanvip.domain.handlers.loan

import com.example.loanvip.domain.modals.loan.DifferentiatedLoanResponse
import com.example.loanvip.domain.modals.loan.LoanInput
import com.example.loanvip.domain.modals.loan.MonthlyPayment
import com.example.loanvip.utils.number.NumberUtils
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.plus

class DifferentiatedLoanHandler {
    companion object {
        fun calculate(input: LoanInput): DifferentiatedLoanResponse {
            // calculate total:
            val principal = input.principal
            val annualRate = input.interestRate
            val termInMonth = NumberUtils.getMonthlyTerm(input.term, input.termType)
            val totalInterest = calculateTotalInterest(principal, annualRate, termInMonth)
            val totalPaid = principal + totalInterest
            val endDate = input.inputDate.plus(DatePeriod(months = termInMonth))

            // calculate first month:
            val principalPerMonth = principal / termInMonth
            val firstMonthInterest = principal * annualRate / 12 / 100
            val firstMonthPayment = principalPerMonth + firstMonthInterest

            // calculate list of monthly payments:
            val monthlyPayments = calculateMonthlyPayments(input)

            // return response:
            return DifferentiatedLoanResponse(
                firstMonthPayment = firstMonthPayment,
                totalPaid = totalPaid,
                totalInterest = totalInterest,
                endDate = endDate,
                monthlyPayments = monthlyPayments,
            )
        }

        fun calculateMonthlyPayments(input: LoanInput): List<MonthlyPayment> {
            val list = arrayListOf<MonthlyPayment>()
            val termInMonth = NumberUtils.getMonthlyTerm(input.term, input.termType)
            val annualRate = input.interestRate / 12 / 100
            val monthlyPrincipal = input.principal / termInMonth
            var balance = input.principal
            for (i in 1..termInMonth) {
                val interest = balance * annualRate
                balance = balance - monthlyPrincipal
                if (balance < 0) balance = 0.0
                val monthlyPayment = MonthlyPayment(
                    paidDate = input.inputDate.plus(DatePeriod(months = i)),
                    principal = monthlyPrincipal,
                    interest = interest,
                    balance = balance,
                )

                list.add(monthlyPayment)
            }

            return list
        }

        /**
         * Calculate the total interest for a loan using the differentiated payment formula.
         *
         * Formula:
         *   Total Interest = r * (P / n) * (n * (n + 1) / 2)
         *
         * Where:
         *   - P = principal (total loan amount)
         *   - n = number of months (loan term)
         *   - r = monthly interest rate (annualRatePercent / 12 / 100)
         *
         * Explanation:
         *   - (P / n) is the fixed principal paid each month.
         *   - (n * (n + 1) / 2) is the sum of month indices (1 + 2 + ... + n).
         *   - Multiplying gives the weighted sum of principal portions.
         *   - Multiplying by r applies the monthly interest rate.
         */
        fun calculateTotalInterest(P: Double, annualRate: Double, months: Int): Double {
            // lãi suất theo tháng
            val r = annualRate / 12.0 / 100
            // công thức tổng lãi
            return r * (P / months) * (months * (months + 1) / 2.0)
        }
    }
}