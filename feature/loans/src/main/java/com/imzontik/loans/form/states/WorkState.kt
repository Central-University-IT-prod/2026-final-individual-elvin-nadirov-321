package com.imzontik.loans.form.states

data class WorkState(
    val organization: String = "",
    val employerInn: String = "",
    val income: MoneyInputState = MoneyInputState()
)
