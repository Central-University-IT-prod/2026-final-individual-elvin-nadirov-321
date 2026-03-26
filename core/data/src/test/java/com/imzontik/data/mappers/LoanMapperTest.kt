package com.imzontik.data.mappers

import com.imzontik.data.TestUtils.createConsumerLoan
import com.imzontik.data.TestUtils.createLoanEntity
import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LoanDetailsEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity
import com.imzontik.domain.models.enums.LoanType
import org.junit.Assert.assertEquals
import org.junit.Test

class LoanMapperTest {
    @Test
    fun `toEntity maps Loan to LoanEntity correctly`() {
        val loan = createConsumerLoan()

        val result = loan.toEntity()
        assertEquals(LoanType.CONSUMER.name, result.type)
        assertEquals("John", result.firstName)
        assertEquals("Doe", result.lastName)
        assertEquals(1000L, result.income)
    }

    @Test
    fun `toDomain maps LoanDetailsEntity with consumer to Loan correctly`() {
        val loanEntity = createLoanEntity(LoanType.CONSUMER)

        val consumerEntity = ConsumerDetailsEntity(
            loanId = 1L,
            desiredAmount = 100000L,
            term = 12
        )

        val loanDetails = LoanDetailsEntity(
            loan = loanEntity,
            mortgage = null,
            auto = null,
            consumer = consumerEntity,
            leasing = null
        )

        val result = loanDetails.toDomain()
        assertEquals(LoanType.CONSUMER, result.type)
        assertEquals(100000L, result.consumerDetails?.desiredAmount)
        assertEquals(12, result.consumerDetails?.term)
    }

    @Test
    fun `toDomain maps LoanDetailsEntity with mortgage to Loan correctly`() {
        val loanEntity = createLoanEntity(LoanType.MORTGAGE)

        val mortgageEntity = MortgageDetailsEntity(
            loanId = 1L,
            address = "Moscow",
            desiredAmount = 200000L,
            term = 24
        )

        val loanDetails = LoanDetailsEntity(
            loan = loanEntity,
            mortgage = mortgageEntity,
            auto = null,
            consumer = null,
            leasing = null
        )

        val result = loanDetails.toDomain()
        assertEquals(LoanType.MORTGAGE, result.type)
        assertEquals("Moscow", result.mortgageDetails?.address)
        assertEquals(200000L, result.mortgageDetails?.desiredAmount)
        assertEquals(24, result.mortgageDetails?.term)
    }

    @Test
    fun `toDomain maps LoanDetailsEntity with auto to Loan correctly`() {
        val loanEntity = createLoanEntity(LoanType.AUTO)

        val autoEntity = AutoDetailsEntity(
            loanId = 1L,
            carBrand = "Toyota",
            desiredAmount = 150000L,
            term = 36
        )

        val loanDetails = LoanDetailsEntity(
            loan = loanEntity,
            mortgage = null,
            auto = autoEntity,
            consumer = null,
            leasing = null
        )

        val result = loanDetails.toDomain()
        assertEquals(LoanType.AUTO, result.type)
        assertEquals("Toyota", result.autoDetails?.carBrand)
        assertEquals(150000L, result.autoDetails?.desiredAmount)
        assertEquals(36, result.autoDetails?.term)
    }
}
