package com.imzontik.analytics.api

interface Analytics {
    fun event(
        name: String,
        params: Map<String, Any?> = emptyMap()
    )

    fun screen(
        name: String,
        params: Map<String, Any?> = emptyMap()
    )

    fun error(
        message: String,
        throwable: Throwable? = null
    )

    fun error(message: String)
}