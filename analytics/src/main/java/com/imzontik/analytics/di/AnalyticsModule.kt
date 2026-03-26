package com.imzontik.analytics.di

import com.imzontik.analytics.api.Analytics
import com.imzontik.analytics.impl.AppMetricaAnalytics
import com.imzontik.analytics.impl.AppMetricaInitializer
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

private const val API_KEY = ""

val analyticsModule = module {
    single<Analytics> {
        val context = androidContext()

        AppMetricaInitializer.init(
            context = context,
            apiKey = API_KEY
        )

        AppMetricaAnalytics()
    }
}