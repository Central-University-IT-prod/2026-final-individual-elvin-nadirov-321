package com.imzontik.data.mappers

import com.imzontik.data.dto.AutoDetailsImportDto
import com.imzontik.data.dto.ConsumerDetailsImportDto
import com.imzontik.data.dto.LoanImportDto
import com.imzontik.data.dto.LeasingDetailsImportDto
import com.imzontik.data.dto.MortgageDetailsImportDto
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.drafts.AutoDetailsDraft
import com.imzontik.domain.models.loans.drafts.ConsumerDetailsDraft
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.models.loans.drafts.LeasingDetailsDraft
import com.imzontik.domain.models.loans.drafts.MortgageDetailsDraft
import com.imzontik.domain.result.AppResult
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val DefaultDateFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd.MM.yyyy")

fun ConsumerDetailsImportDto.toDraft() = ConsumerDetailsDraft(
    desiredAmount = desiredAmount?.trim().orEmpty(),
    term = term?.trim().orEmpty()
)

fun MortgageDetailsImportDto.toDraft() = MortgageDetailsDraft(
    address = address?.trim().orEmpty(),
    desiredAmount = desiredAmount?.trim().orEmpty(),
    term = term?.trim().orEmpty()
)

fun AutoDetailsImportDto.toDraft() = AutoDetailsDraft(
    carBrand = carBrand?.trim().orEmpty(),
    desiredAmount = desiredAmount?.trim().orEmpty(),
    term = term?.trim().orEmpty()
)

fun LeasingDetailsImportDto.toDraft() = LeasingDetailsDraft(
    objectType = objectType?.trim().orEmpty(),
    objectDescription = objectDescription?.trim().orEmpty(),
    cost = cost?.trim().orEmpty(),
    advancePercent = advancePercent?.trim().orEmpty(),
    term = term?.trim().orEmpty()
)

fun LoanImportDto.toDraft(): AppResult<LoanDraft> {
    val loanType = parseLoanType(type) ?: return AppResult.Failure
    val passportIssuedDate = parseDate(passportIssuedDate)

    val mortgageDraft = if (loanType == LoanType.MORTGAGE) {
        mortgageDetails?.toDraft()
    } else {
        null
    }

    val autoDraft = if (loanType == LoanType.AUTO) {
        autoDetails?.toDraft()
    } else {
        null
    }

    val consumerDraft = if (loanType == LoanType.CONSUMER) {
        consumerDetails?.toDraft()
    } else {
        null
    }

    val leasingDraft = if (loanType == LoanType.LEASING) {
        leasingDetails?.toDraft()
    } else {
        null
    }

    return AppResult.Success(
        LoanDraft(
            type = loanType,
            firstName = firstName?.trim().orEmpty(),
            lastName = lastName?.trim().orEmpty(),
            middleName = middleName?.trim().orEmpty(),
            passportSeriesNumber = passportSeriesNumber?.trim().orEmpty(),
            passportIssuedBy = passportIssuedBy?.trim().orEmpty(),
            passportIssuedDate = passportIssuedDate,
            passportDeptCode = passportDeptCode?.trim().orEmpty(),
            inn = inn?.trim().orEmpty(),
            snils = snils?.trim().orEmpty(),
            address = address?.trim().orEmpty(),
            email = email?.trim().orEmpty(),
            phone = phone?.trim().orEmpty(),
            postalCode = postalCode?.trim(),
            employerInn = employeerInn?.trim().orEmpty(),
            organization = organization?.trim().orEmpty(),
            income = income?.trim().orEmpty(),
            mortgageDetails = mortgageDraft,
            autoDetails = autoDraft,
            consumerDetails = consumerDraft,
            leasingDetails = leasingDraft
        )
    )
}

private fun parseDate(value: String?): LocalDate? {
    val result = value?.trim().orEmpty()
    if (result.isEmpty())
        return null

    return try {
        LocalDate.parse(result, DefaultDateFormatter)
    } catch (_: Exception) {
        null
    }
}

private fun parseLoanType(value: String?): LoanType? {
    val result = value?.trim().orEmpty()
    if (result.isEmpty())
        return null

    return try {
        LoanType.valueOf(result.uppercase())
    } catch (_: IllegalArgumentException) {
        null
    }
}