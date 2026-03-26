package com.imzontik.data.remote.api

import com.imzontik.data.remote.api.interceptors.CurrencyApiInterceptor
import com.imzontik.data.remote.api.interceptors.SuggestionApiInterceptor
import com.imzontik.data.remote.api.services.CurrencyApiService
import com.imzontik.data.remote.api.services.SuggestionApiService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiFactory {
    private const val DADATA_SUGGESTION_SERVICE_URL =
        "https://suggestions.dadata.ru/suggestions/api/4_1/rs/"

    private const val UNI_RATE_SERVICE_URL =
        "https://api.unirateapi.com/api/"

    private val suggestionServiceOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(SuggestionApiInterceptor())
        .build()

    private val currencyServiceOkHttpClient = OkHttpClient.Builder()
        .addInterceptor(CurrencyApiInterceptor())
        .build()

    val suggestionService: SuggestionApiService =
        Retrofit.Builder()
            .baseUrl(DADATA_SUGGESTION_SERVICE_URL)
            .client(suggestionServiceOkHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SuggestionApiService::class.java)

    val currencyService: CurrencyApiService =
        Retrofit.Builder()
            .baseUrl(UNI_RATE_SERVICE_URL)
            .client(currencyServiceOkHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CurrencyApiService::class.java)
}