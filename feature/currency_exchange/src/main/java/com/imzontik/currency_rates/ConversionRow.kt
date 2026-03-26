package com.imzontik.currency_rates

import com.imzontik.domain.models.enums.CurrencyType

data class ConversionRow(
    val value: String,
    val currencyType: CurrencyType
)
