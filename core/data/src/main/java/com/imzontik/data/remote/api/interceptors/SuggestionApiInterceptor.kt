package com.imzontik.data.remote.api.interceptors

import okhttp3.Interceptor
import okhttp3.Response

class SuggestionApiInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
            .newBuilder()
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("Authorization", "Token $API_KEY")
            .header("X-Secret", SECRET_KEY)
            .build()

        return chain.proceed(request)
    }

    private companion object {
        const val API_KEY = ""
        const val SECRET_KEY = ""
    }
}