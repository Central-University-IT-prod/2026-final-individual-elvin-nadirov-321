package com.imzontik.loanhub

import android.app.Application
import com.imzontik.analytics.di.analyticsModule
import com.imzontik.currency_rates.di.currencyExchangeModule
import com.imzontik.data.di.dataModule
import com.imzontik.domain.di.domainModule
import com.imzontik.loanhub.di.appModule
import com.imzontik.loans.di.loanModule
import com.imzontik.loans_details.di.loanDetailsModule
import com.imzontik.my_loans.di.myLoansModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)

            modules(
                appModule,

                loanModule,
                myLoansModule,
                loanDetailsModule,
                currencyExchangeModule,

                analyticsModule,

                dataModule,
                domainModule
            )
        }
    }
}