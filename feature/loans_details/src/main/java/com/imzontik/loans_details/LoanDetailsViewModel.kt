package com.imzontik.loans_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imzontik.analytics.api.Analytics
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.usecases.loans.CalculateLoanApprovalProbabilityUseCase
import com.imzontik.domain.usecases.loans.GetLoansByTypeUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoanDetailsViewModel(
    private val getLoansByTypeUseCase: GetLoansByTypeUseCase,
    private val calculateLoanApprovalProbabilityUseCase: CalculateLoanApprovalProbabilityUseCase,
    private val loan: Loan,
    analytics: Analytics,
) : ViewModel() {
    private val _state = MutableStateFlow<LoanDetailsScreenState>(LoanDetailsScreenState.Loading)
    val state: StateFlow<LoanDetailsScreenState> = _state.asStateFlow()

    init {
        analytics.screen(
            name = "loan_details",
            params = mapOf(
                "loan_id" to loan.id,
                "loan_type" to loan.type.name
            )
        )

        viewModelScope.launch {
            load()
        }
    }

    private suspend fun load() {
        val sameTypeLoans = getLoansByTypeUseCase(loan.type)
            .filter {
                it.id != loan.id
            }

        val probability = calculateLoanApprovalProbabilityUseCase(loan)

        _state.value = LoanDetailsScreenState.Content(
            loan = loan,
            probability = probability,
            sameLoans = sameTypeLoans
        )
    }
}