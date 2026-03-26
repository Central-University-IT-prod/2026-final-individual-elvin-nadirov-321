package com.imzontik.domain

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.AutoDetails
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.MortgageDetails
import java.time.LocalDate

// Сгенерировано с помощью AI
object TestUtils {
    fun createLoan(
        loanType: LoanType,
        id: Long = 0,
        createdAt: LocalDate = LocalDate.of(2025, 1, 1),
        income: Long = 1000,
        consumerDetails: ConsumerDetails? = null,
        mortgageDetails: MortgageDetails? = null,
        autoDetails: AutoDetails? = null,
    ): Loan = Loan(
        id = id,
        type = loanType,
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
        income = income,
        consumerDetails = consumerDetails,
        mortgageDetails = mortgageDetails,
        autoDetails = autoDetails,
        createdAt = createdAt
    )
}
