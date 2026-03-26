package com.imzontik.data.mappers

import com.imzontik.data.dto.AutoDetailsExportDto
import java.time.format.DateTimeFormatter
import com.imzontik.data.dto.ConsumerDetailsExportDto
import com.imzontik.data.dto.LoanExportDto
import com.imzontik.data.dto.LeasingDetailsExportDto
import com.imzontik.data.dto.MortgageDetailsExportDto
import com.imzontik.domain.models.loans.AutoDetails
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.LeasingDetails
import com.imzontik.domain.models.loans.MortgageDetails

private val DefaultDateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

fun ConsumerDetails.toExportDto() = ConsumerDetailsExportDto(
    desiredAmount = desiredAmount.toString(),
    term = term.toString()
)

fun AutoDetails.toExportDto() = AutoDetailsExportDto(
    carBrand = carBrand,
    desiredAmount = desiredAmount.toString(),
    term = term.toString()
)

fun MortgageDetails.toExportDto() = MortgageDetailsExportDto(
    address = address,
    desiredAmount = desiredAmount.toString(),
    term = term.toString()
)

fun LeasingDetails.toExportDto() = LeasingDetailsExportDto(
    objectType = objectType.name,
    objectDescription = objectDescription,
    cost = cost.toString(),
    advancePercent = advancePercent.toString(),
    term = term.toString()
)

fun Loan.toExportDto() = LoanExportDto(
    id = id.toString(),
    type = type.name,
    firstName = firstName,
    lastName = lastName,
    middleName = middleName,
    passportSeriesNumber = passportSeriesNumber,
    passportIssuedBy = passportIssuedBy,
    passportIssuedDate = passportIssuedDate.format(DefaultDateFormatter),
    passportDeptCode = passportDeptCode,
    inn = inn,
    snils = snils,
    address = address,
    email = email,
    phone = phone,
    postalCode = postalCode,
    employeerInn = employeerInn,
    organization = organization,
    income = income.toString(),
    autoDetails = autoDetails?.toExportDto(),
    consumerDetails = consumerDetails?.toExportDto(),
    mortgageDetails = mortgageDetails?.toExportDto(),
    leasingDetails = leasingDetails?.toExportDto()
)