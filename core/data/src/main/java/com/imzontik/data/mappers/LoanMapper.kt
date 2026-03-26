package com.imzontik.data.mappers

import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LoanDetailsEntity
import com.imzontik.data.local.entity.LeasingDetailsEntity
import com.imzontik.data.local.entity.LoanEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity
import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.AutoDetails
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.LeasingDetails
import com.imzontik.domain.models.loans.MortgageDetails

fun MortgageDetailsEntity.toDomain() = MortgageDetails(
    address = address,
    desiredAmount = desiredAmount,
    term = term
)

fun ConsumerDetailsEntity.toDomain() = ConsumerDetails(
    desiredAmount = desiredAmount,
    term = term
)

fun AutoDetailsEntity.toDomain() = AutoDetails(
    carBrand = carBrand,
    desiredAmount = desiredAmount,
    term = term
)

fun LeasingDetailsEntity.toDomain() = LeasingDetails(
    objectType = LeasingObjectType.valueOf(objectType),
    objectDescription = objectDescription,
    cost = cost,
    advancePercent = advancePercent,
    term = term
)

fun MortgageDetails.toEntity(id: Long) = MortgageDetailsEntity(
    loanId = id,
    address = address,
    desiredAmount = desiredAmount,
    term = term
)

fun ConsumerDetails.toEntity(id: Long) = ConsumerDetailsEntity(
    loanId = id,
    desiredAmount = desiredAmount,
    term = term
)

fun AutoDetails.toEntity(id: Long) = AutoDetailsEntity(
    loanId = id,
    carBrand = carBrand,
    desiredAmount = desiredAmount,
    term = term
)

fun LeasingDetails.toEntity(id: Long) = LeasingDetailsEntity(
    loanId = id,
    objectType = objectType.name,
    objectDescription = objectDescription,
    cost = cost,
    advancePercent = advancePercent,
    term = term
)

fun Loan.toEntity() = LoanEntity(
    id = id,
    type = type.name,
    firstName = firstName,
    lastName = lastName,
    middleName = middleName,
    passportSeriesNumber = passportSeriesNumber,
    passportIssuedBy = passportIssuedBy,
    passportIssuedDate = passportIssuedDate,
    passportDeptCode = passportDeptCode,
    inn = inn,
    employeerInn = employeerInn,
    snils = snils,
    address = address,
    email = email,
    phone = phone,
    postalCode = postalCode,
    organization = organization,
    income = income,
    createdAt = createdAt
)

fun LoanDetailsEntity.toDomain() = Loan(
    id = loan.id,
    type = LoanType.valueOf(loan.type),
    firstName = loan.firstName,
    lastName = loan.lastName,
    middleName =loan. middleName,
    passportSeriesNumber = loan.passportSeriesNumber,
    passportIssuedBy = loan.passportIssuedBy,
    passportIssuedDate = loan.passportIssuedDate,
    passportDeptCode = loan.passportDeptCode,
    inn = loan.inn,
    snils = loan.snils,
    employeerInn = loan.employeerInn,
    address = loan.address,
    email = loan.email,
    phone = loan.phone,
    postalCode = loan.postalCode,
    organization = loan.organization,
    income = loan.income,
    createdAt = loan.createdAt,
    mortgageDetails = mortgage?.toDomain(),
    consumerDetails = consumer?.toDomain(),
    autoDetails = auto?.toDomain(),
    leasingDetails = leasing?.toDomain()
)