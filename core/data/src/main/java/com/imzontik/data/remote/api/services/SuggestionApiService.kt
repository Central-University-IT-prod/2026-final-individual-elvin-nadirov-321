package com.imzontik.data.remote.api.services

import com.imzontik.data.remote.dto.requests.SuggestionRequest
import com.imzontik.data.remote.dto.responses.SuggestionsResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface SuggestionApiService {
    @POST("suggest/address")
    suspend fun suggestAddress(
        @Body body: SuggestionRequest
    ): SuggestionsResponse

    @POST("suggest/fio")
    suspend fun suggestFio(
        @Body body: SuggestionRequest
    ): SuggestionsResponse

    @POST("suggest/party")
    suspend fun suggestParty(
        @Body body: SuggestionRequest
    ): SuggestionsResponse

    @POST("suggest/email")
    suspend fun suggestEmail(
        @Body body: SuggestionRequest
    ): SuggestionsResponse

    @POST("suggest/car_brand")
    suspend fun suggestCarBrand(
        @Body body: SuggestionRequest
    ): SuggestionsResponse
}