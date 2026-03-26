package com.imzontik.domain.repositories

import com.imzontik.domain.models.Suggestion
import com.imzontik.domain.result.AppResult

interface SuggestionRepository {
    suspend fun suggestAddress(
        query: String
    ): AppResult<List<Suggestion>>

    suspend fun suggestParty(
        query: String
    ): AppResult<List<Suggestion>>

    suspend fun suggestEmail(
        query: String
    ): AppResult<List<Suggestion>>

    suspend fun suggestFio(
        query: String
    ): AppResult<List<Suggestion>>

    suspend fun suggestCarBrand(
        query: String
    ): AppResult<List<Suggestion>>
}