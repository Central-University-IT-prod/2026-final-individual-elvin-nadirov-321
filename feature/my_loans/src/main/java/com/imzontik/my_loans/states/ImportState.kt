package com.imzontik.my_loans.states

import com.imzontik.domain.models.loans.drafts.LoanDraft

sealed interface ImportState {
    data object Idle : ImportState
    data class Success(val draft: LoanDraft) : ImportState
    data object Error : ImportState
}
