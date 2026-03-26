package com.imzontik.analytics.impl

import android.content.Context
import io.appmetrica.analytics.AppMetrica
import io.appmetrica.analytics.AppMetricaConfig

object AppMetricaInitializer {
    fun init(
        context: Context,
        apiKey: String
    ) {
        val builder = AppMetricaConfig.newConfigBuilder(apiKey)
            .withLogs()
        AppMetrica.activate(context, builder.build())
    }
}