package com.imzontik.domain.repositories

import com.imzontik.domain.models.Currency
import com.imzontik.domain.result.AppResult

interface CurrencyRepository {
    suspend fun getCurrencies(): AppResult<List<Currency>>
}