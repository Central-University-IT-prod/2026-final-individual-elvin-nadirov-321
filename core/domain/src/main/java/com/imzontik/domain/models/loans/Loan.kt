package com.imzontik.domain.models.loans

import com.imzontik.domain.models.enums.LoanType
import java.time.LocalDate

data class Loan(
    val id: Long = 0,
    val type: LoanType,

    val firstName: String,
    val lastName: String,
    val middleName: String,
    val passportSeriesNumber: String,
    val passportIssuedBy: String,
    val passportIssuedDate: LocalDate,
    val passportDeptCode: String,
    val inn: String,
    val snils: String,

    val address: String,
    val email: String,
    val phone: String,
    val postalCode: String? = null,

    val employeerInn: String,
    val organization: String,
    val income: Long,

    val mortgageDetails: MortgageDetails? = null,
    val consumerDetails: ConsumerDetails? = null,
    val autoDetails: AutoDetails? = null,
    val leasingDetails: LeasingDetails? = null,

    val createdAt: LocalDate = LocalDate.now()
)
