package com.imzontik.my_loans.states

sealed interface ExportState {
    data object Idle : ExportState
    data object Success : ExportState
    data object Error : ExportState
}