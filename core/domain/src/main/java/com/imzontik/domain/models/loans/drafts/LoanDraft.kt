package com.imzontik.domain.models.loans.drafts

import com.imzontik.domain.models.enums.LoanType
import java.time.LocalDate

data class LoanDraft(
    val id: Long = 0,
    val type: LoanType,

    val firstName: String = "",
    val lastName: String = "",
    val middleName: String = "",
    val passportSeriesNumber: String = "",
    val passportIssuedBy: String = "",
    val passportIssuedDate: LocalDate? = null,
    val passportDeptCode: String = "",
    val inn: String = "",
    val snils: String = "",

    val address: String = "",
    val email: String = "",
    val phone: String = "",
    val postalCode: String? = null,

    val employerInn: String = "",
    val organization: String = "",
    val income: String = "",

    val mortgageDetails: MortgageDetailsDraft? = null,
    val autoDetails: AutoDetailsDraft? = null,
    val consumerDetails: ConsumerDetailsDraft? = null,
    val leasingDetails: LeasingDetailsDraft? = null,

    val createdAt: Long = System.currentTimeMillis()
)
