package com.imzontik.data.mappers

import com.imzontik.data.TestUtils.createAutoLoan
import com.imzontik.data.TestUtils.createLeasingLoan
import com.imzontik.data.TestUtils.createConsumerLoan
import com.imzontik.data.TestUtils.createMortgageLoan
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.ConsumerDetails
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class LoanExportMapperTest {
    @Test
    fun `toExportDto maps Loan to LoanExportDto correctly`() {
        val loan = createConsumerLoan(
            income = 5000L,
            passportIssuedDate = LocalDate.of(2023, 1, 15)
        )

        val result = loan.toExportDto()

        assertEquals("1", result.id)
        assertEquals(LoanType.CONSUMER.name, result.type)
        assertEquals("John", result.firstName)
        assertEquals("Doe", result.lastName)
        assertEquals("5000", result.income)
        assertEquals("15.01.2023", result.passportIssuedDate)
    }

    @Test
    fun `toExportDto maps Loan with consumerDetails correctly`() {
        val loan = createConsumerLoan(
            income = 5000L,
            consumerDetails = ConsumerDetails(
                desiredAmount = 100000L,
                term = 12
            )
        )

        val result = loan.toExportDto()

        assertEquals(LoanType.CONSUMER.name, result.type)
        assertEquals("100000", result.consumerDetails?.desiredAmount)
        assertEquals("12", result.consumerDetails?.term)
    }

    @Test
    fun `toExportDto maps Loan with mortgageDetails correctly`() {
        val loan = createMortgageLoan()

        val result = loan.toExportDto()

        assertEquals(LoanType.MORTGAGE.name, result.type)
        assertEquals("Moscow", result.mortgageDetails?.address)
        assertEquals("200000", result.mortgageDetails?.desiredAmount)
        assertEquals("24", result.mortgageDetails?.term)
    }

    @Test
    fun `toExportDto maps Loan with autoDetails correctly`() {
        val loan = createAutoLoan()

        val result = loan.toExportDto()

        assertEquals(LoanType.AUTO.name, result.type)
        assertEquals("Toyota", result.autoDetails?.carBrand)
        assertEquals("150000", result.autoDetails?.desiredAmount)
        assertEquals("36", result.autoDetails?.term)
    }

    @Test
    fun `toExportDto maps Loan with leasingDetails correctly`() {
        val loan = createLeasingLoan()

        val result = loan.toExportDto()

        assertEquals(LoanType.LEASING.name, result.type)
        assertEquals("AUTO", result.leasingDetails?.objectType)
        assertEquals("Toyota Camry", result.leasingDetails?.objectDescription)
        assertEquals("1000000", result.leasingDetails?.cost)
        assertEquals("30", result.leasingDetails?.advancePercent)
        assertEquals("36", result.leasingDetails?.term)
    }
}
