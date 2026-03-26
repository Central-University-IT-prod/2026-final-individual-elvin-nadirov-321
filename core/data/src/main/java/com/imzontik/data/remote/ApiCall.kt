package com.imzontik.data.remote

import com.imzontik.domain.result.AppResult
import java.lang.Exception

// Было сгенерировано с помощью AI
suspend fun <T> apiCall(
    block: suspend () -> T
): AppResult<T> {
    return try {
        AppResult.Success(block())
    } catch (_: Exception) {
        AppResult.Failure
    }
}