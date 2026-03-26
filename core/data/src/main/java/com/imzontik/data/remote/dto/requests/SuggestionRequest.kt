package com.imzontik.data.remote.dto.requests

data class SuggestionRequest(
    val query: String,
    val count: Int = 5
)