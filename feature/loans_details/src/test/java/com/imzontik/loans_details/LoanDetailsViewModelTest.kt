package com.imzontik.loans_details

import com.imzontik.analytics.api.Analytics
import com.imzontik.domain.models.enums.ApprovalProbability
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.usecases.loans.CalculateLoanApprovalProbabilityUseCase
import com.imzontik.domain.usecases.loans.GetLoansByTypeUseCase
import app.cash.turbine.test
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class LoanDetailsViewModelTest {
    private val testDispatcher = StandardTestDispatcher()

    private lateinit var analytics: Analytics
    private lateinit var getLoansByTypeUseCase: GetLoansByTypeUseCase
    private lateinit var calculateLoanApprovalProbabilityUseCase: CalculateLoanApprovalProbabilityUseCase
    private lateinit var viewModel: LoanDetailsViewModel

    private val defaultLoan = TestUtils.createLoan(id = 1L)

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        analytics = mockk(relaxUnitFun = true)
        getLoansByTypeUseCase = mockk<GetLoansByTypeUseCase>()
        calculateLoanApprovalProbabilityUseCase = mockk<CalculateLoanApprovalProbabilityUseCase>()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `state emits Loading then Content with loan and probability`() = runTest(testDispatcher) {
        val sameLoans = listOf(TestUtils.createLoan(id = 2L))

        coEvery {
            getLoansByTypeUseCase(defaultLoan.type)
        } returns sameLoans

        every {
            calculateLoanApprovalProbabilityUseCase(defaultLoan)
        } returns ApprovalProbability.HIGH

        viewModel = createViewModel()

        viewModel.state.test {
            assertEquals(LoanDetailsScreenState.Loading, awaitItem())
            advanceUntilIdle()

            val content = awaitItem()

            assertTrue(content is LoanDetailsScreenState.Content)
            assertEquals(defaultLoan, (content as LoanDetailsScreenState.Content).loan)
            assertEquals(ApprovalProbability.HIGH, content.probability)

            cancel()
        }
    }

    @Test
    fun `state excludes current loan from sameLoans`() = runTest(testDispatcher) {
        val otherLoan = TestUtils.createLoan(id = 2L)
        val allSameTypeLoans = listOf(defaultLoan, otherLoan)

        coEvery {
            getLoansByTypeUseCase(defaultLoan.type)
        } returns allSameTypeLoans

        every {
            calculateLoanApprovalProbabilityUseCase(defaultLoan)
        } returns ApprovalProbability.MEDIUM

        viewModel = createViewModel()

        viewModel.state.test {
            assertEquals(LoanDetailsScreenState.Loading, awaitItem())
            advanceUntilIdle()

            val content = awaitItem() as LoanDetailsScreenState.Content

            assertEquals(1, content.sameLoans.size)
            assertEquals(otherLoan, content.sameLoans[0])
            cancel()
        }
    }

    @Test
    fun `state contains all sameTypeLoans when loan not in list`() = runTest(testDispatcher) {
        val sameTypeLoans = listOf(
            TestUtils.createLoan(id = 2L),
            TestUtils.createLoan(id = 3L)
        )

        coEvery {
            getLoansByTypeUseCase(defaultLoan.type)
        } returns sameTypeLoans

        every {
            calculateLoanApprovalProbabilityUseCase(defaultLoan)
        } returns ApprovalProbability.LOW

        viewModel = createViewModel()

        viewModel.state.test {
            assertEquals(LoanDetailsScreenState.Loading, awaitItem())
            advanceUntilIdle()

            val content = awaitItem() as LoanDetailsScreenState.Content

            assertEquals(2, content.sameLoans.size)
            assertEquals(sameTypeLoans, content.sameLoans)
            cancel()
        }
    }

    @Test
    fun `state uses probability from calculateLoanApprovalProbabilityUseCase`() = runTest(testDispatcher) {
        coEvery {
            getLoansByTypeUseCase(defaultLoan.type)
        } returns emptyList()

        every {
            calculateLoanApprovalProbabilityUseCase(defaultLoan)
        } returns ApprovalProbability.NONE

        viewModel = createViewModel()

        viewModel.state.test {
            assertEquals(LoanDetailsScreenState.Loading, awaitItem())
            advanceUntilIdle()

            val content = awaitItem() as LoanDetailsScreenState.Content

            assertEquals(ApprovalProbability.NONE, content.probability)
            cancel()
        }
    }

    @Test
    fun `state uses empty sameLoans when no loans of same type`() = runTest(testDispatcher) {
        coEvery {
            getLoansByTypeUseCase(defaultLoan.type)
        } returns emptyList()

        every {
            calculateLoanApprovalProbabilityUseCase(defaultLoan)
        } returns ApprovalProbability.HIGH

        viewModel = createViewModel()

        viewModel.state.test {
            assertEquals(LoanDetailsScreenState.Loading, awaitItem())
            advanceUntilIdle()

            val content = awaitItem() as LoanDetailsScreenState.Content

            assertTrue(content.sameLoans.isEmpty())
            cancel()
        }
    }

    private fun createViewModel(loan: Loan = defaultLoan) = LoanDetailsViewModel(
        analytics = analytics,
        getLoansByTypeUseCase = getLoansByTypeUseCase,
        calculateLoanApprovalProbabilityUseCase = calculateLoanApprovalProbabilityUseCase,
        loan = loan
    )
}
