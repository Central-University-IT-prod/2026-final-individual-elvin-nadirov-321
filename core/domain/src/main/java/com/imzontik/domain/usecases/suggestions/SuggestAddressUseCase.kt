package com.imzontik.domain.usecases.suggestions

import com.imzontik.domain.models.Suggestion
import com.imzontik.domain.repositories.SuggestionRepository
import com.imzontik.domain.result.AppResult

class SuggestAddressUseCase(
    private val repository: SuggestionRepository
) {
    suspend operator fun invoke(
        query: String
    ): AppResult<List<Suggestion>> = repository.suggestAddress(query)
}