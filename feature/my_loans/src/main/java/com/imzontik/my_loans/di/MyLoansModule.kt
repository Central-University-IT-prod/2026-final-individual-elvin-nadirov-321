package com.imzontik.my_loans.di

import com.imzontik.my_loans.MyLoansViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val myLoansModule = module {
    viewModelOf(::MyLoansViewModel)
}