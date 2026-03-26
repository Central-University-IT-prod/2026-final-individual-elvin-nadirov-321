package com.imzontik.domain.models.loans

data class MortgageDetails(
    val address: String,
    val desiredAmount: Long,
    val term: Int
)