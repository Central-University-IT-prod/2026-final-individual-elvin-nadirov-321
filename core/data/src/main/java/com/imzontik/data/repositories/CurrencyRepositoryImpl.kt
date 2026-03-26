package com.imzontik.data.repositories

import com.imzontik.data.remote.api.services.CurrencyApiService
import com.imzontik.data.remote.apiCall
import com.imzontik.domain.models.Currency
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.repositories.CurrencyRepository
import com.imzontik.domain.result.AppResult

class CurrencyRepositoryImpl(
    private val service: CurrencyApiService
) : CurrencyRepository {
    private var cache: List<Currency> = listOf()
    private var cacheValidUntil: Long = 0

    override suspend fun getCurrencies(): AppResult<List<Currency>> = apiCall {
        if (cacheValidUntil >= System.currentTimeMillis()) {
            cache
        } else {
            val response = service.getRates()

            val data = response.rates
                .filter { (key, _) ->
                    CurrencyType.entries.find {
                        it.name == key
                    } != null
                }
                .map { (key, value) ->
                    Currency(
                        type = CurrencyType.valueOf(key),
                        value = value
                    )
                }

            cache = data
            cacheValidUntil = System.currentTimeMillis() + CACHE_TIME

            data
        }
    }

    private companion object {
        private const val CACHE_TIME = 20000L
    }
}