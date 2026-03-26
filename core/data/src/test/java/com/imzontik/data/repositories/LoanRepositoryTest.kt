package com.imzontik.data.repositories

import com.imzontik.data.TestUtils.createAutoLoan
import com.imzontik.data.TestUtils.createConsumerLoan
import com.imzontik.data.TestUtils.createLoanDetailsEntity
import com.imzontik.data.TestUtils.createMortgageLoan
import com.imzontik.data.local.dao.LoanDao
import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LoanDetailsEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

/**
 По поводу Warningов. Они абсолютно нормальные, так как просят
 вызвать терминальные операторы, но в нашем случае, мы проверяем, что
 этот метод просто вызван

 Эти предупреждения ни на что не влияют и ничего не сломают в будущем.
 Просто просьба вызвать терминальный оператор и все
 **/
class LoanRepositoryTest {
    private lateinit var dao: LoanDao
    private lateinit var repository: LoanRepositoryImpl

    @Before
    fun setUp() {
        dao = mockk<LoanDao>()

        coEvery {
            dao.deleteMortgageDetails(any())
        } returns Unit

        coEvery {
            dao.deleteConsumerDetails(any())
        } returns Unit

        coEvery {
            dao.deleteAutoDetails(any())
        } returns Unit

        coEvery {
            dao.deleteLeasingDetails(any())
        } returns Unit

        repository = LoanRepositoryImpl(dao)
    }

    @Test
    fun `getLoans returns empty list when dao returns empty`() = runBlocking {
        val response = flowOf(emptyList<LoanDetailsEntity>())

        every {
            dao.getLoans()
        } returns response

        val result = repository.getLoans()
        assertEquals(emptyList<Loan>(), result)

        verify(exactly = 1) {
            dao.getLoans()
        }
    }

    @Test
    fun `getLoans returns mapped loans from dao`() = runBlocking {
        val loanDetails = createLoanDetailsEntity(
            type = LoanType.CONSUMER,
            consumer = ConsumerDetailsEntity(
                loanId = 1L,
                desiredAmount = 100000L,
                term = 12
            )
        )

        val response = flowOf(listOf(loanDetails))

        every {
            dao.getLoans()
        } returns response

        val result = repository.getLoans()

        assertEquals(1, result.size)
        assertEquals(LoanType.CONSUMER, result[0].type)
        assertEquals(100000L, result[0].consumerDetails?.desiredAmount)
        assertEquals(12, result[0].consumerDetails?.term)

        verify(exactly = 1) {
            dao.getLoans()
        }
    }

    @Test
    fun `getLoans uses cache on second call`() = runBlocking {
        val loanDetails = createLoanDetailsEntity(
            type = LoanType.CONSUMER,
            consumer = ConsumerDetailsEntity(
                loanId = 1L,
                desiredAmount = 50000L,
                term = 6
            )
        )

        val response = flowOf(listOf(loanDetails))

        every {
            dao.getLoans()
        } returns response

        repository.getLoans()
        repository.getLoans()

        verify(exactly = 1) {
            dao.getLoans()
        }
    }

    @Test
    fun `getLoans maps different loan types correctly`() = runBlocking {
        val consumerDetails = createLoanDetailsEntity(
            type = LoanType.CONSUMER,
            id = 1L,
            consumer = ConsumerDetailsEntity(loanId = 1L, desiredAmount = 100000L, term = 12)
        )

        val mortgageDetails = createLoanDetailsEntity(
            type = LoanType.MORTGAGE,
            id = 2L,
            mortgage = MortgageDetailsEntity(
                loanId = 2L,
                address = "Moscow",
                desiredAmount = 200000L,
                term = 24
            )
        )

        val autoDetails = createLoanDetailsEntity(
            type = LoanType.AUTO,
            id = 3L,
            auto = AutoDetailsEntity(
                loanId = 3L,
                carBrand = "Toyota",
                desiredAmount = 150000L,
                term = 36
            )
        )

        val response = flowOf(listOf(consumerDetails, mortgageDetails, autoDetails))

        every {
            dao.getLoans()
        } returns response

        val result = repository.getLoans()

        assertEquals(3, result.size)
        assertEquals(LoanType.CONSUMER, result[0].type)
        assertEquals(100000L, result[0].consumerDetails?.desiredAmount)
        assertEquals(LoanType.MORTGAGE, result[1].type)
        assertEquals("Moscow", result[1].mortgageDetails?.address)
        assertEquals(LoanType.AUTO, result[2].type)
        assertEquals("Toyota", result[2].autoDetails?.carBrand)

        verify(exactly = 1) {
            dao.getLoans()
        }
    }

    @Test
    fun `createLoan inserts consumer loan with details`() = runBlocking {
        val loan = createConsumerLoan(
            id = 0L,
            consumerDetails = ConsumerDetails(
                desiredAmount = 50000L,
                term = 12
            )
        )
        coEvery {
            dao.insertLoan(any())
        } returns 1L

        coEvery {
            dao.insertConsumerDetails(any())
        } returns Unit

        repository.createLoan(loan)

        coVerify(exactly = 1) {
            dao.insertLoan(any())

            dao.insertConsumerDetails(
                match {
                    it.loanId == 1L && it.desiredAmount == 50000L && it.term == 12
                }
            )
        }
    }

    @Test
    fun `createLoan inserts mortgage loan with details`() = runBlocking {
        val loan = createMortgageLoan(id = 0L)

        coEvery {
            dao.insertLoan(any())
        } returns 2L

        coEvery {
            dao.insertMortgageDetails(any())
        } returns Unit

        repository.createLoan(loan)

        coVerify(exactly = 1) {
            dao.insertLoan(any())

            dao.insertMortgageDetails(
                match {
                    it.loanId == 2L && it.address == "Moscow" && it.desiredAmount == 200000L
                }
            )
        }
    }

    @Test
    fun `createLoan inserts auto loan with details`() = runBlocking {
        val loan = createAutoLoan(id = 0L)

        coEvery {
            dao.insertLoan(any())
        } returns 3L

        coEvery {
            dao.insertAutoDetails(any())
        } returns Unit

        repository.createLoan(loan)

        coVerify(exactly = 1) {
            dao.insertLoan(any())
        }

        coVerify(exactly = 1) {
            dao.insertAutoDetails(
                match {
                    it.loanId == 3L && it.carBrand == "Toyota" && it.desiredAmount == 150000L
                }
            )
        }
    }

    @Test
    fun `createLoan inserts loan without optional details`() = runBlocking {
        val loan = createConsumerLoan(
            id = 0L,
            consumerDetails = null
        )

        coEvery {
            dao.insertLoan(any())
        } returns 1L

        repository.createLoan(loan)

        coVerify(exactly = 1) {
            dao.insertLoan(any())
        }

        coVerify(exactly = 0) {
            dao.insertConsumerDetails(any())
            dao.insertMortgageDetails(any())
            dao.insertAutoDetails(any())
        }
    }

    @Test
    fun `createLoan adds loan with correct id to cache`() = runBlocking {
        val loan = createConsumerLoan(
            id = 0L,
            consumerDetails = null
        )

        coEvery {
            dao.insertLoan(any())
        } returns 5L

        repository.createLoan(loan)
        val result = repository.getLoans()

        assertEquals(1, result.size)
        assertEquals(5L, result[0].id)

        coVerify(exactly = 1) {
            dao.insertLoan(any())
        }
    }

    @Test
    fun `createLoan uses returned id for consumer details`() = runBlocking {
        val id = 6L
        val loan = createConsumerLoan(
            id = 0L,
            consumerDetails = ConsumerDetails(
                desiredAmount = 50000L,
                term = 12
            )
        )

        coEvery {
            dao.insertLoan(any())
        } returns id

        coEvery {
            dao.insertConsumerDetails(any())
        } returns Unit

        repository.createLoan(loan)

        coVerify {
            dao.insertConsumerDetails(
                match {
                    it.loanId == id
                }
            )
        }
    }

    @Test
    fun `deleteLoanById removes from dao and cache`() = runBlocking {
        val response = flowOf(emptyList<LoanDetailsEntity>())

        every {
            dao.getLoans()
        } returns response

        coEvery {
            dao.insertLoan(any())
        } returns 1L

        coEvery {
            dao.insertConsumerDetails(any())
        } returns Unit

        coEvery {
            dao.deleteLoan(any())
        } returns Unit

        val loan = createConsumerLoan(
            id = 0L,
            consumerDetails = ConsumerDetails(
                desiredAmount = 100000L,
                term = 12
            )
        )

        repository.createLoan(loan)
        val beforeDelete = repository.getLoans()

        repository.deleteLoanById(1L)
        val afterDelete = repository.getLoans()

        assertEquals(1, beforeDelete.size)
        assertEquals(0, afterDelete.size)

        coVerify(exactly = 1) {
            dao.deleteLoan(1L)
        }
    }

    @Test
    fun `deleteLoanById does nothing when id not in cache`() = runBlocking {
        coEvery {
            dao.deleteLoan(any())
        } returns Unit

        repository.deleteLoanById(1L)

        coVerify(exactly = 1) {
            dao.deleteLoan(1L)
        }
    }
}
