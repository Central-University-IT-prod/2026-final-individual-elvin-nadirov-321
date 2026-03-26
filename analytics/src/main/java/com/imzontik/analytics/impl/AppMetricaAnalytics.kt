package com.imzontik.analytics.impl

import com.imzontik.analytics.api.Analytics
import io.appmetrica.analytics.AppMetrica

internal class AppMetricaAnalytics : Analytics {
    override fun event(
        name: String,
        params: Map<String, Any?>
    ) {
        AppMetrica.reportEvent(name, params)
        AppMetrica.sendEventsBuffer()
    }

    override fun screen(
        name: String,
        params: Map<String, Any?>
    ) = event(
        SCREEN_EVENT_NAME,
        mapOf(SCREEN_EVENT_PARAMETR to name) + params
    )

    override fun error(
        message: String,
        throwable: Throwable?
    ) = AppMetrica.reportError(message, throwable ?: Throwable(message))

    override fun error(
        message: String
    ) = AppMetrica.reportEvent(message)

    private companion object {
        const val SCREEN_EVENT_NAME = "screen_view"
        const val SCREEN_EVENT_PARAMETR = "screen"
    }
}