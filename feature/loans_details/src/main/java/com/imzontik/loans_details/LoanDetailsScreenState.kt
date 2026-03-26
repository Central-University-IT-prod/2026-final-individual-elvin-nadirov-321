package com.imzontik.loans_details

import com.imzontik.domain.models.loans.Loan

typealias ConfirmationProbability = com.imzontik.domain.models.enums.ApprovalProbability

sealed interface LoanDetailsScreenState {
    data object Loading : LoanDetailsScreenState

    data class Content(
        val loan: Loan,
        val probability: ConfirmationProbability,
        val sameLoans: List<Loan> = emptyList()
    ) : LoanDetailsScreenState
}