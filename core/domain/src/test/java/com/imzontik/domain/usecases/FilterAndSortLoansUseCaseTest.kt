package com.imzontik.domain.usecases

import com.imzontik.domain.TestUtils.createLoan
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.usecases.loans.FilterAndSortLoansUseCase
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

class FilterAndSortLoansUseCaseTest {
    private lateinit var useCase: FilterAndSortLoansUseCase

    @Before
    fun setUp() {
        useCase = FilterAndSortLoansUseCase()
    }

    @Test
    fun `invoke returns all loans when selectedTypes empty`() {
        val loans = listOf(
            createLoan(LoanType.CREDIT),
            createLoan(LoanType.MORTGAGE)
        )

        val result = useCase(
            loans = loans,
            isNewestFirst = true,
            selectedTypes = emptySet()
        )

        assertEquals(loans, result)
    }

    @Test
    fun `invoke filters by selectedTypes`()  {
        val credit = createLoan(LoanType.CREDIT)
        val mortgage = createLoan(LoanType.MORTGAGE)
        val consumer = createLoan(LoanType.CONSUMER)
        val loans = listOf(credit, mortgage, consumer)

        val result = useCase(
            loans = loans,
            isNewestFirst = true,
            selectedTypes = setOf(LoanType.CREDIT, LoanType.MORTGAGE)
        )

        assertEquals(2, result.size)
        assertEquals(setOf(credit, mortgage), result.toSet())
    }

    @Test
    fun `invoke sorts newest first when isNewestFirst true`()  {
        val older = createLoan(
            loanType = LoanType.CREDIT,
            createdAt = LocalDate.of(2023, 1, 1)
        )

        val newer = createLoan(
            loanType = LoanType.MORTGAGE,
            createdAt = LocalDate.of(2024, 1, 1)
        )

        val loans = listOf(older, newer)

        val result = useCase(
            loans = loans,
            isNewestFirst = true,
            selectedTypes = emptySet()
        )

        assertEquals(listOf(newer, older), result)
    }

    @Test
    fun `invoke sorts oldest first when isNewestFirst false`() {
        val older = createLoan(
            loanType = LoanType.CREDIT,
            createdAt = LocalDate.of(2023, 1, 1)
        )

        val newer = createLoan(
            loanType = LoanType.MORTGAGE,
            createdAt = LocalDate.of(2024, 1, 1)
        )

        val loans = listOf(newer, older)

        val result = useCase(
            loans = loans,
            isNewestFirst = false,
            selectedTypes = emptySet()
        )

        assertEquals(listOf(older, newer), result)
    }
}
