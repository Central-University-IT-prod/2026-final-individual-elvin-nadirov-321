package com.imzontik.currency_rates

import com.imzontik.domain.models.Currency
import com.imzontik.domain.models.enums.CurrencyType

sealed interface CurrencyExchangeScreenState {
    data object Loading : CurrencyExchangeScreenState

    data object Error : CurrencyExchangeScreenState

    data class Content(
        val currencies: List<Currency>,
        val value: String = "",
        val currencyType: CurrencyType = CurrencyType.RUB,
        val result: List<ConversionRow> = emptyList(),
        val isConverting: Boolean = false,
        val isRefreshing: Boolean = false
    ) : CurrencyExchangeScreenState
}