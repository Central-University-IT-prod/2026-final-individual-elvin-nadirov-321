package com.imzontik.domain.models

import com.imzontik.domain.models.enums.CurrencyType

data class Currency(
    val type: CurrencyType,
    val value: Double
)