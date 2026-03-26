package com.imzontik.loans_details

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import java.time.LocalDate

// Сгенерировано с помощью AI
object TestUtils {
    fun createLoan(
        id: Long = 1L,
        type: LoanType = LoanType.CONSUMER,
        consumerDetails: ConsumerDetails? = ConsumerDetails(desiredAmount = 100000L, term = 12),
    ): Loan = Loan(
        id = id,
        type = type,
        firstName = "John",
        lastName = "Doe",
        middleName = "Smith",
        passportSeriesNumber = "1234567890",
        passportIssuedBy = "OVD",
        passportIssuedDate = LocalDate.of(2023, 1, 1),
        passportDeptCode = "123456",
        inn = "123456789012",
        snils = "12345678901",
        address = "Moscow",
        email = "john@example.com",
        phone = "12345678901",
        postalCode = "123456",
        employeerInn = "1234567890",
        organization = "Org",
        income = 1000L,
        consumerDetails = consumerDetails,
        mortgageDetails = null,
        autoDetails = null,
        createdAt = LocalDate.of(2025, 1, 1)
    )
}
