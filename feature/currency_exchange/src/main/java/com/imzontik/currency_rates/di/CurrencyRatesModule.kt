package com.imzontik.currency_rates.di

import com.imzontik.currency_rates.CurrencyExchangeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val currencyExchangeModule = module {
    viewModelOf(::CurrencyExchangeViewModel)
}