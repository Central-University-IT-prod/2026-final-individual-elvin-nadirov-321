package com.imzontik.data.di

import android.content.ContentResolver
import android.content.Context
import android.content.SharedPreferences
import com.imzontik.data.local.LoanHubDatabase
import com.imzontik.data.parsers.readers.LoanCsvParser
import com.imzontik.data.parsers.readers.LoanJsonParser
import com.imzontik.data.parsers.writers.LoanCsvWriter
import com.imzontik.data.parsers.writers.LoanJsonWriter
import com.imzontik.data.remote.api.ApiFactory
import com.imzontik.data.repositories.CurrencyRepositoryImpl
import com.imzontik.data.repositories.LoanFileRepositoryImpl
import com.imzontik.data.repositories.LoanRepositoryImpl
import com.imzontik.data.repositories.OnboardingRepositoryImpl
import com.imzontik.data.repositories.SuggestionRepositoryImpl
import com.imzontik.domain.repositories.CurrencyRepository
import com.imzontik.domain.repositories.LoanFileRepository
import com.imzontik.domain.repositories.LoanRepository
import com.imzontik.domain.repositories.OnboardingRepository
import com.imzontik.domain.repositories.SuggestionRepository
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

private const val SHARED_PREFERENCES_NAME = "loanhub_preferences"

val dataModule = module {
    single<SharedPreferences> {
        androidContext().getSharedPreferences(
            SHARED_PREFERENCES_NAME,
            Context.MODE_PRIVATE
        )
    }

    single {
        ApiFactory.suggestionService
    }

    single {
        ApiFactory.currencyService
    }

    single {
        LoanHubDatabase.getInstance(androidContext())
    }

    single {
        get<LoanHubDatabase>().loanDao()
    }

    single<Json> {
        Json {
            prettyPrint = true
            explicitNulls = false
            encodeDefaults = true
            ignoreUnknownKeys = true
        }
    }

    single<ContentResolver> {
        androidContext().contentResolver
    }

    singleOf(::LoanCsvParser)
    singleOf(::LoanCsvWriter)
    singleOf(::LoanJsonWriter)
    singleOf(::LoanJsonParser)

    singleOf(::SuggestionRepositoryImpl) bind SuggestionRepository::class
    singleOf(::CurrencyRepositoryImpl) bind CurrencyRepository::class
    singleOf(::LoanRepositoryImpl) bind LoanRepository::class
    singleOf(::LoanFileRepositoryImpl) bind LoanFileRepository::class
    singleOf(::OnboardingRepositoryImpl) bind OnboardingRepository::class
}