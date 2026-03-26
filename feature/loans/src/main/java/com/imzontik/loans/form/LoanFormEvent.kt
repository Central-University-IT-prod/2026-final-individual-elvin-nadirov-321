package com.imzontik.loans.form

sealed interface LoanFormEvent {
    data object LoanSaved : LoanFormEvent
}