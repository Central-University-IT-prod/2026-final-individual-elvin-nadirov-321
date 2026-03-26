package com.imzontik.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("mortgage")
data class MortgageDetailsImportDto(
    val address: String?,
    val desiredAmount: String?,
    val term: String?
)

@Serializable
@SerialName("consumer")
data class ConsumerDetailsImportDto(
    val desiredAmount: String?,
    val term: String?
)

@Serializable
@SerialName("auto")
data class AutoDetailsImportDto(
    val carBrand: String?,
    val desiredAmount: String?,
    val term: String?
)

@Serializable
@SerialName("leasing")
data class LeasingDetailsImportDto(
    val objectType: String?,
    val objectDescription: String?,
    val cost: String?,
    val advancePercent: String?,
    val term: String?
)

@Serializable
data class LoanImportDto(
    val id: String?,
    val type: String?,

    val firstName: String?,
    val lastName: String?,
    val middleName: String?,

    val passportSeriesNumber: String?,
    val passportIssuedBy: String?,
    val passportIssuedDate: String?,
    val passportDeptCode: String?,

    val inn: String?,
    val snils: String?,

    val address: String?,
    val email: String?,
    val phone: String?,
    val postalCode: String? = null,

    val employeerInn: String?,
    val organization: String?,
    val income: String?,

    val autoDetails: AutoDetailsImportDto? = null,
    val consumerDetails: ConsumerDetailsImportDto? = null,
    val mortgageDetails: MortgageDetailsImportDto? = null,
    val leasingDetails: LeasingDetailsImportDto? = null
)
