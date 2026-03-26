package com.imzontik.domain.di

import com.imzontik.domain.usecases.currencies.ConvertUseCase
import com.imzontik.domain.usecases.currencies.GetCurrenciesUseCase
import com.imzontik.domain.usecases.loans.CalculateLoanApprovalProbabilityUseCase
import com.imzontik.domain.usecases.loans.CreateLoanUseCase
import com.imzontik.domain.usecases.loans.DeleteLoanUseCase
import com.imzontik.domain.usecases.loans.ExportLoanUseCase
import com.imzontik.domain.usecases.loans.FilterAndSortLoansUseCase
import com.imzontik.domain.usecases.loans.GetLoansByTypeUseCase
import com.imzontik.domain.usecases.loans.GetLoansUseCase
import com.imzontik.domain.usecases.loans.ImportLoanUseCase
import com.imzontik.domain.usecases.loans.UpdateLoanUseCase
import com.imzontik.domain.usecases.onboarding.GetOnboardingStepUseCase
import com.imzontik.domain.usecases.onboarding.UpdateOnboardingStepUseCase
import com.imzontik.domain.usecases.suggestions.SuggestCarBrandUseCase
import com.imzontik.domain.usecases.suggestions.SuggestEmailUseCase
import com.imzontik.domain.usecases.suggestions.SuggestFioUseCase
import com.imzontik.domain.usecases.suggestions.SuggestPartyUseCase
import com.imzontik.domain.usecases.suggestions.SuggestAddressUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(::SuggestAddressUseCase)
    factoryOf(::SuggestPartyUseCase)
    factoryOf(::SuggestEmailUseCase)
    factoryOf(::SuggestFioUseCase)
    factoryOf(::SuggestCarBrandUseCase)

    factoryOf(::ConvertUseCase)
    factoryOf(::GetCurrenciesUseCase)

    factoryOf(::UpdateLoanUseCase)
    factoryOf(::ImportLoanUseCase)
    factoryOf(::GetLoansByTypeUseCase)
    factoryOf(::CreateLoanUseCase)
    factoryOf(::DeleteLoanUseCase)
    factoryOf(::FilterAndSortLoansUseCase)
    factoryOf(::GetLoansUseCase)
    factoryOf(::CalculateLoanApprovalProbabilityUseCase)
    factoryOf(::ExportLoanUseCase)

    factoryOf(::GetOnboardingStepUseCase)
    factoryOf(::UpdateOnboardingStepUseCase)
}
