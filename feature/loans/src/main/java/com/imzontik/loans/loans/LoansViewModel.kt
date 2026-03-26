package com.imzontik.loans.loans

import androidx.lifecycle.ViewModel
import com.imzontik.analytics.api.Analytics
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.ui.loans.mappers.toUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoansViewModel(
    analytics: Analytics
) : ViewModel() {
    private val _state = MutableStateFlow<LoansScreenState>(LoansScreenState.Loading)
    val state: StateFlow<LoansScreenState> = _state.asStateFlow()

    init {
        analytics.screen(name = "loans")

        val loans = LoanType.entries
            .map { it.toUi() }

        _state.value = LoansScreenState.Content(
            loans = loans
        )
    }
}