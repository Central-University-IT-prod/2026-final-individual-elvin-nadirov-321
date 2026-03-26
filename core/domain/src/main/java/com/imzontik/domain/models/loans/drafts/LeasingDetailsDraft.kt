package com.imzontik.domain.models.loans.drafts

data class LeasingDetailsDraft(
    val objectType: String,
    val objectDescription: String,
    val cost: String,
    val advancePercent: String,
    val term: String
)
