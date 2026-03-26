package com.imzontik.data.remote.dto.responses

import com.google.gson.annotations.SerializedName

data class SuggestionsResponse(
    @SerializedName("suggestions")
    val suggestions: List<SuggestionResponse>
)
