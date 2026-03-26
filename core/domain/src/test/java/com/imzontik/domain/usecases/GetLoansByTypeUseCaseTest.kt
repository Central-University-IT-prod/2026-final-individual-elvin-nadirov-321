package com.imzontik.domain.usecases

import com.imzontik.domain.TestUtils.createLoan
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.repositories.LoanRepository
import com.imzontik.domain.usecases.loans.GetLoansByTypeUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetLoansByTypeUseCaseTest {
    private lateinit var repository: LoanRepository
    private lateinit var useCase: GetLoansByTypeUseCase

    @Before
    fun setUp() {
        repository = mockk<LoanRepository>()
        useCase = GetLoansByTypeUseCase(repository)
    }

    @Test
    fun `invoke returns empty`() = runBlocking {
        val loans = listOf(
            createLoan(LoanType.CREDIT),
            createLoan(LoanType.MORTGAGE)
        )

        coEvery {
            repository.getLoans()
        } returns loans

        val result = useCase(LoanType.CONSUMER)
        assertEquals(emptyList<Loan>(), result)

        coVerify(exactly = 1) {
            repository.getLoans()
        }
    }

    @Test
    fun `invoke returns values`() = runBlocking {
        val loans = listOf(
            createLoan(LoanType.CREDIT),
            createLoan(LoanType.MORTGAGE)
        )

        val expectedResult = listOf(loans[0])

        coEvery {
            repository.getLoans()
        } returns loans

        val result = useCase(LoanType.CREDIT)
        assertEquals(expectedResult, result)

        coVerify(exactly = 1) {
            repository.getLoans()
        }
    }
}