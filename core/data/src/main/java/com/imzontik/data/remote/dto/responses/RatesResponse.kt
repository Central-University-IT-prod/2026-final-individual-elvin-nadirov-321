package com.imzontik.data.remote.dto.responses

import com.google.gson.annotations.SerializedName

data class RatesResponse(
    @SerializedName("rates")
    val rates: Map<String, Double>
)
