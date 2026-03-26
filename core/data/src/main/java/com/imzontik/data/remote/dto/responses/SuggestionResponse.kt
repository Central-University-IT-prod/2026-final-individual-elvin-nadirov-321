package com.imzontik.data.remote.dto.responses

import com.google.gson.annotations.SerializedName

data class SuggestionResponse(
    @SerializedName("value")
    val value: String
)
