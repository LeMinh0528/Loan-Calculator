import com.example.loanvip.domain.enums.PaymentType
import com.example.loanvip.domain.enums.TermType
import com.example.loanvip.domain.handlers.loan.LoanCalculateHandler
import com.example.loanvip.domain.modals.loan.LoanInput
import kotlinx.datetime.LocalDate
import kotlin.test.Test

class LoanCalculateTest {
    @Test
    fun testCalculateLoan_Annuity() {
        // Mock LoanInput for Annuity payment type
        val input = LoanInput(
            principal = 20000000.0,
            interestRate = 5.0,
            term = 12,
            termType = TermType.Month,
            paymentType = PaymentType.Annuity,
            inputDate = LocalDate.parse("2023-01-01")
        )

        // Create an instance of LoanCalculateHandler
        val handler = LoanCalculateHandler()

        // Call the calculateLoan function
        val actualResponse = handler.calculateLoan(input)
        // Print the results for manual inspection
        println("--- Annuity Loan Calculation Result ---")
        println("Input: $input")
        println("Calculated Response: $actualResponse")
        // You can also print individual fields if your LoanResponse data class has a nice toString()
        // or if you want to be more specific:
         println("Total Paid: ${actualResponse.totalPaid}")
         println("Total interest: ${actualResponse.totalInterest}")
         println("End date: ${actualResponse.endDate}")
        println("--------------------------------------")
    }


    @Test
    fun testCalculateLoan_Differentiated() {
        // Mock LoanInput for Annuity payment type
        val input = LoanInput(
            principal = 20000000.0,
            interestRate = 5.0,
            term = 12,
            termType = TermType.Month,
            paymentType = PaymentType.Differentiated,
            inputDate = LocalDate.parse("2023-01-01")
        )

        // Create an instance of LoanCalculateHandler
        val handler = LoanCalculateHandler()

        // Call the calculateLoan function
        val actualResponse = handler.calculateLoan(input)
        // Print the results for manual inspection
        println("--- Annuity Loan Calculation Result ---")
        println("Input: $input")
        println("Calculated Response: $actualResponse")
        // You can also print individual fields if your LoanResponse data class has a nice toString()
        // or if you want to be more specific:
        println("Total Paid: ${actualResponse.totalPaid}")
        println("Total interest: ${actualResponse.totalInterest}")
        println("End date: ${actualResponse.endDate}")
        println("--------------------------------------")
    }
}