package com.imzontik.loans.loans

import com.imzontik.ui.loans.LoanItemUi

sealed interface LoansScreenState {
    data object Loading : LoansScreenState
    data class Content(val loans: List<LoanItemUi>) : LoansScreenState
}