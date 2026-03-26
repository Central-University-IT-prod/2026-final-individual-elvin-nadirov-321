package com.imzontik.domain.usecases

import com.imzontik.domain.TestUtils.createLoan
import com.imzontik.domain.models.enums.ApprovalProbability
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.usecases.loans.CalculateLoanApprovalProbabilityUseCase
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculateLoanApprovalProbabilityUseCaseTest {
    private lateinit var useCase: CalculateLoanApprovalProbabilityUseCase

    @Before
    fun setUp() {
        useCase = CalculateLoanApprovalProbabilityUseCase()
    }

    @Test
    fun `invoke returns NONE when income is zero`() {
        val loan = createLoan(
            loanType = LoanType.CONSUMER,
            income = 0,
            consumerDetails = ConsumerDetails(
                desiredAmount = 100000,
                term = 12
            )
        )

        val result = useCase(loan)

        assertEquals(ApprovalProbability.NONE, result)
    }

    @Test
    fun `invoke returns NONE when desiredAmount is zero`() {
        val loan = createLoan(LoanType.CONSUMER)

        val result = useCase(loan)

        assertEquals(ApprovalProbability.NONE, result)
    }

    @Test
    fun `invoke returns NONE when term is zero`() {
        val loan = createLoan(
            loanType = LoanType.CONSUMER,
            consumerDetails = ConsumerDetails(
                desiredAmount = 100000,
                term = 0
            )
        )

        val result = useCase(loan)

        assertEquals(ApprovalProbability.NONE, result)
    }

    @Test
    fun `invoke returns NONE when term is null`() {
        val loan = createLoan(LoanType.CONSUMER)

        val result = useCase(loan)

        assertEquals(ApprovalProbability.NONE, result)
    }

    @Test
    fun `invoke returns HIGH when percent less or equal 40`() {
        val loan = createLoan(
            loanType = LoanType.CONSUMER,
            income = 30000,
            consumerDetails = ConsumerDetails(
                desiredAmount = 120000,
                term = 12
            )
        )

        val result = useCase(loan)

        assertEquals(ApprovalProbability.HIGH, result)
    }

    @Test
    fun `invoke returns MEDIUM when percent between 40 and 50`() {
        val loan = createLoan(
            loanType = LoanType.CONSUMER,
            income = 24000,
            consumerDetails = ConsumerDetails(
                desiredAmount = 120000,
                term = 12
            )
        )

        val result = useCase(loan)

        assertEquals(ApprovalProbability.MEDIUM, result)
    }

    @Test
    fun `invoke returns LOW when percent greater or equal 50`() {
        val loan = createLoan(
            loanType = LoanType.CONSUMER,
            income = 20000,
            consumerDetails = ConsumerDetails(
                desiredAmount = 120000,
                term = 12
            )
        )

        val result = useCase(loan)

        assertEquals(ApprovalProbability.LOW, result)
    }
}
