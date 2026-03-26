package com.imzontik.data

import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LoanDetailsEntity
import com.imzontik.data.local.entity.LoanEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.AutoDetails
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.loans.LeasingDetails
import com.imzontik.domain.models.loans.MortgageDetails
import java.time.LocalDate

// Сгенерировано с помощью AI
object TestUtils {
    fun createConsumerLoan(
        id: Long = 1L,
        income: Long = 1000,
        passportIssuedDate: LocalDate = LocalDate.of(2023, 1, 15),
        consumerDetails: ConsumerDetails? = null,
    ) = Loan(
        id = id,
        type = LoanType.CONSUMER,
        firstName = "John",
        lastName = "Doe",
        middleName = "Smith",
        passportSeriesNumber = "1234567890",
        passportIssuedBy = "OVD",
        passportIssuedDate = passportIssuedDate,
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
        mortgageDetails = null,
        autoDetails = null,
        createdAt = LocalDate.of(2023, 1, 1)
    )

    fun createMortgageLoan(id: Long = 1L) = Loan(
        id = id,
        type = LoanType.MORTGAGE,
        firstName = "John",
        lastName = "Doe",
        middleName = "Smith",
        passportSeriesNumber = "1234567890",
        passportIssuedBy = "OVD",
        passportIssuedDate = LocalDate.of(2023, 1, 15),
        passportDeptCode = "123456",
        inn = "123456789012",
        snils = "12345678901",
        address = "Moscow",
        email = "john@example.com",
        phone = "12345678901",
        postalCode = "123456",
        employeerInn = "1234567890",
        organization = "Org",
        income = 5000L,
        consumerDetails = null,
        mortgageDetails = MortgageDetails(
            address = "Moscow",
            desiredAmount = 200000L,
            term = 24
        ),
        autoDetails = null,
        createdAt = LocalDate.of(2023, 1, 1)
    )

    fun createAutoLoan(id: Long = 1L) = Loan(
        id = id,
        type = LoanType.AUTO,
        firstName = "John",
        lastName = "Doe",
        middleName = "Smith",
        passportSeriesNumber = "1234567890",
        passportIssuedBy = "OVD",
        passportIssuedDate = LocalDate.of(2023, 1, 15),
        passportDeptCode = "123456",
        inn = "123456789012",
        snils = "12345678901",
        address = "Moscow",
        email = "john@example.com",
        phone = "12345678901",
        postalCode = "123456",
        employeerInn = "1234567890",
        organization = "Org",
        income = 5000L,
        consumerDetails = null,
        mortgageDetails = null,
        autoDetails = AutoDetails(
            carBrand = "Toyota",
            desiredAmount = 150000L,
            term = 36
        ),
        createdAt = LocalDate.of(2023, 1, 1)
    )

    fun createLeasingLoan(id: Long = 1L) = Loan(
        id = id,
        type = LoanType.LEASING,
        firstName = "John",
        lastName = "Doe",
        middleName = "Smith",
        passportSeriesNumber = "1234567890",
        passportIssuedBy = "OVD",
        passportIssuedDate = LocalDate.of(2023, 1, 15),
        passportDeptCode = "123456",
        inn = "123456789012",
        snils = "12345678901",
        address = "Moscow",
        email = "john@example.com",
        phone = "12345678901",
        postalCode = "123456",
        employeerInn = "1234567890",
        organization = "Org",
        income = 5000L,
        consumerDetails = null,
        mortgageDetails = null,
        autoDetails = null,
        leasingDetails = LeasingDetails(
            objectType = LeasingObjectType.AUTO,
            objectDescription = "Toyota Camry",
            cost = 1000000L,
            advancePercent = 30,
            term = 36
        ),
        createdAt = LocalDate.of(2023, 1, 1)
    )

    fun createLoanEntity(
        type: LoanType,
        id: Long = 1L
    ) = LoanEntity(
        id = id,
        type = type.name,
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
        createdAt = LocalDate.of(2023, 1, 1)
    )

    fun createLoanDetailsEntity(
        type: LoanType,
        id: Long = 1L,
        consumer: ConsumerDetailsEntity? = null,
        mortgage: MortgageDetailsEntity? = null,
        auto: AutoDetailsEntity? = null,
        leasing: com.imzontik.data.local.entity.LeasingDetailsEntity? = null
    ) = LoanDetailsEntity(
        loan = createLoanEntity(type, id),
        mortgage = mortgage,
        auto = auto,
        consumer = consumer,
        leasing = leasing
    )
}
