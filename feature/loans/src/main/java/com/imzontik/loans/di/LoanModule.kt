package com.imzontik.loans.di

import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.loans.form.LoanFormViewModel
import com.imzontik.loans.loans.LoansViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val loanModule = module {
    viewModelOf(::LoansViewModel)

    viewModel { (draft: LoanDraft, isEditing: Boolean) ->
        LoanFormViewModel(
            analytics = get(),
            draft = draft,
            isEditing = isEditing,
            suggestFioUseCase = get(),
            suggestEmailUseCase = get(),
            suggestAddressUseCase = get(),
            suggestPartyUseCase = get(),
            suggestCarBrandUseCase = get(),
            convertUseCase = get(),
            createLoanUseCase = get(),
            updateLoanUseCase = get()
        )
    }
}