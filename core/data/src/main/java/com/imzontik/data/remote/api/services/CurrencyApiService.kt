package com.imzontik.data.remote.api.services

import com.imzontik.data.remote.dto.responses.RatesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CurrencyApiService {
    @GET("rates")
    suspend fun getRates(
        @Query("from") from: String = GET_RATES_FROM_DEFAULT_VALUE,
        @Query("amount") amount: Double = GET_RATES_AMOUNT_DEFAULT_VALUE
    ): RatesResponse

    private companion object {
        const val GET_RATES_FROM_DEFAULT_VALUE = "USD"
        const val GET_RATES_AMOUNT_DEFAULT_VALUE = 1.0
    }
}