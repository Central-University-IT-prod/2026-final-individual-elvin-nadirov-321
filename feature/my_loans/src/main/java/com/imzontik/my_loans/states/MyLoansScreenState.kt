package com.imzontik.my_loans.states

import com.imzontik.domain.models.loans.Loan
import com.imzontik.my_loans.MyLoansQuery

sealed interface MyLoansScreenState {
    data object Loading : MyLoansScreenState

    data class Content(
        val allLoans: List<Loan>,
        val loans: List<Loan>,
        val query: MyLoansQuery,
        val exportState: ExportState = ExportState.Idle,
        val importState: ImportState = ImportState.Idle,
        val pendingDeleteLoanForUndo: Loan? = null,
        val isLoading: Boolean = false
    ) : MyLoansScreenState
}