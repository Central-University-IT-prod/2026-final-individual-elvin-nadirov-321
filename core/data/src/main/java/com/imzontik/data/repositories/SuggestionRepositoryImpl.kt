package com.imzontik.data.repositories

import com.imzontik.data.mappers.toDomains
import com.imzontik.data.remote.apiCall
import com.imzontik.data.remote.api.services.SuggestionApiService
import com.imzontik.data.remote.dto.requests.SuggestionRequest
import com.imzontik.domain.models.Suggestion
import com.imzontik.domain.repositories.SuggestionRepository
import com.imzontik.domain.result.AppResult

class SuggestionRepositoryImpl(
    private val service: SuggestionApiService
) : SuggestionRepository {
    override suspend fun suggestAddress(
        query: String
    ): AppResult<List<Suggestion>> = apiCall {
        val request = SuggestionRequest(query = query)
        val response = service.suggestAddress(request)

        response.toDomains()
    }

    override suspend fun suggestParty(
        query: String
    ): AppResult<List<Suggestion>> = apiCall {
        val request = SuggestionRequest(query = query)
        val response = service.suggestParty(request)

        response.toDomains()
    }

    override suspend fun suggestEmail(
        query: String
    ): AppResult<List<Suggestion>> = apiCall {
        val request = SuggestionRequest(query = query)
        val response = service.suggestEmail(request)

        response.toDomains()
    }

    override suspend fun suggestFio(
        query: String
    ): AppResult<List<Suggestion>> = apiCall {
        val request = SuggestionRequest(query = query)
        val response = service.suggestFio(request)

        response.toDomains()
    }

    override suspend fun suggestCarBrand(
        query: String
    ): AppResult<List<Suggestion>> = apiCall {
        val request = SuggestionRequest(query = query)
        val response = service.suggestCarBrand(request)

        response.toDomains()
    }
}