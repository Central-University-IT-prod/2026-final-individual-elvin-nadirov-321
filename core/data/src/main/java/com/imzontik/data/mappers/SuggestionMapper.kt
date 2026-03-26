package com.imzontik.data.mappers

import com.imzontik.data.remote.dto.responses.SuggestionResponse
import com.imzontik.data.remote.dto.responses.SuggestionsResponse
import com.imzontik.domain.models.Suggestion

fun SuggestionResponse.toDomain() = Suggestion(
    value = value
)

fun SuggestionsResponse.toDomains() = suggestions.map {
    it.toDomain()
}