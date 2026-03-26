package com.imzontik.domain.result

sealed interface AppResult<out T> {
    data class Success<out T>(val data: T) : AppResult<T>
    data object Failure : AppResult<Nothing>
}