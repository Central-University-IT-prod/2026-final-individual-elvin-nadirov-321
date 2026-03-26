package com.imzontik.data.remote.api.interceptors

import okhttp3.Interceptor
import okhttp3.Response

class CurrencyApiInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val current = chain.request()
        val newUrl = current.url.newBuilder()
            .addQueryParameter("api_key", API_KEY)
            .build()

        val request = current.newBuilder()
            .url(newUrl)
            .build()

        return chain.proceed(request)
    }

    private companion object {
        const val API_KEY = ""
    }
}