package com.imzontik.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("mortgage")
data class MortgageDetailsExportDto(
    val address: String,
    val desiredAmount: String,
    val term: String
)

@Serializable
@SerialName("consumer")
data class ConsumerDetailsExportDto(
    val desiredAmount: String,
    val term: String
)

@Serializable
@SerialName("auto")
data class AutoDetailsExportDto(
    val carBrand: String,
    val desiredAmount: String,
    val term: String
)

@Serializable
@SerialName("leasing")
data class LeasingDetailsExportDto(
    val objectType: String,
    val objectDescription: String,
    val cost: String,
    val advancePercent: String,
    val term: String
)

@Serializable
data class LoanExportDto(
    val id: String,
    val type: String,

    val firstName: String,
    val lastName: String,
    val middleName: String,

    val passportSeriesNumber: String,
    val passportIssuedBy: String,
    val passportIssuedDate: String,
    val passportDeptCode: String,

    val inn: String,
    val snils: String,

    val address: String,
    val email: String,
    val phone: String,
    val postalCode: String? = null,

    val employeerInn: String,
    val organization: String,
    val income: String,

    val autoDetails: AutoDetailsExportDto? = null,
    val consumerDetails: ConsumerDetailsExportDto? = null,
    val mortgageDetails: MortgageDetailsExportDto? = null,
    val leasingDetails: LeasingDetailsExportDto? = null
)
