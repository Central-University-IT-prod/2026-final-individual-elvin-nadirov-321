package com.imzontik.loans.form.states

data class ContactsState(
    val address: String = "",
    val email: String = "",
    val phone: String = "",
    val postalCode: String? = null
)
