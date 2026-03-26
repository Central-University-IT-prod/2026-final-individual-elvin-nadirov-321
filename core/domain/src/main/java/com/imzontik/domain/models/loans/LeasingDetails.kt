package com.imzontik.domain.models.loans

import com.imzontik.domain.models.enums.LeasingObjectType

data class LeasingDetails(
    val objectType: LeasingObjectType,
    val objectDescription: String,
    val cost: Long,
    val advancePercent: Int,
    val term: Int
)
