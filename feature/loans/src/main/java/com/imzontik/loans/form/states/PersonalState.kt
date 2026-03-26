package com.imzontik.loans.form.states

import java.time.LocalDate

data class PersonalState(
    val firstName: String = "",
    val lastName: String = "",
    val middleName: String = "",
    val passportSeriesNumber: String = "",
    val passportIssuedBy: String = "",
    val passportIssuedDate: LocalDate? = null,
    val passportDeptCode: String = "",
    val inn: String = "",
    val snils: String = ""
)
