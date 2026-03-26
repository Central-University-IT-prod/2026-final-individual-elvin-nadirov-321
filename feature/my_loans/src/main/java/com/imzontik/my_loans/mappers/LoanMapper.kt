package com.imzontik.my_loans.mappers

import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.AutoDetailsDraft
import com.imzontik.domain.models.loans.drafts.ConsumerDetailsDraft
import com.imzontik.domain.models.loans.drafts.LeasingDetailsDraft
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.models.loans.drafts.MortgageDetailsDraft

fun Loan.toDraft() = LoanDraft(
    id = id,
    type = type,
    firstName = firstName,
    lastName = lastName,
    middleName = middleName,
    passportSeriesNumber = passportSeriesNumber,
    passportIssuedBy = passportIssuedBy,
    passportIssuedDate = passportIssuedDate,
    passportDeptCode = passportDeptCode,
    inn = inn,
    snils = snils,
    address = address,
    email = email,
    phone = phone,
    postalCode = postalCode,
    employerInn = employeerInn,
    organization = organization,
    income = income.toString(),
    mortgageDetails = mortgageDetails?.let {
        MortgageDetailsDraft(
            address = it.address,
            desiredAmount = it.desiredAmount.toString(),
            term = it.term.toString()
        )
    },
    autoDetails = autoDetails?.let {
        AutoDetailsDraft(
            carBrand = it.carBrand,
            desiredAmount = it.desiredAmount.toString(),
            term = it.term.toString()
        )
    },
    consumerDetails = consumerDetails?.let {
        ConsumerDetailsDraft(
            desiredAmount = it.desiredAmount.toString(),
            term = it.term.toString()
        )
    },
    leasingDetails = leasingDetails?.let {
        LeasingDetailsDraft(
            objectType = it.objectType.name,
            objectDescription = it.objectDescription,
            cost = it.cost.toString(),
            advancePercent = it.advancePercent.toString(),
            term = it.term.toString()
        )
    }
)
