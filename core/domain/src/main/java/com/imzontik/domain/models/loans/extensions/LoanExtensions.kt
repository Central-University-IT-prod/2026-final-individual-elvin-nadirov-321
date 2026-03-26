package com.imzontik.domain.models.loans.extensions

import com.imzontik.domain.models.loans.Loan

fun Loan.desiredAmount(): Long {
    mortgageDetails?.desiredAmount?.let {
        return it
    }

    consumerDetails?.desiredAmount?.let {
        return it
    }

    autoDetails?.desiredAmount?.let {
        return it
    }

    leasingDetails?.let { details ->
        val p = details.advancePercent.coerceIn(0, 100)
        return (details.cost * (100 - p) + 99) / 100
    }

    return 0L
}

fun Loan.term(): Int? {
    return mortgageDetails?.term
        ?: consumerDetails?.term
        ?: autoDetails?.term
        ?: leasingDetails?.term
}

fun Loan.fullName(): String {
    return listOf(
        lastName,
        firstName,
        middleName
    ).joinToString(" ")
}
