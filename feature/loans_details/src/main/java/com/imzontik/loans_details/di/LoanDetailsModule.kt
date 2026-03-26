package com.imzontik.loans_details.di

import com.imzontik.loans_details.LoanDetailsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val loanDetailsModule = module {
    viewModelOf(::LoanDetailsViewModel)
}