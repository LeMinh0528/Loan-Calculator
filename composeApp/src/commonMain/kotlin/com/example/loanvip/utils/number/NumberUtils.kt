package com.example.loanvip.utils.number

import com.example.loanvip.domain.enums.TermType

object NumberUtils {
    fun getMonthlyTerm(term: Int, termType: TermType): Int {
        return when (termType) {
            TermType.Month -> term
            TermType.Year -> term * 12
        }
    }
}