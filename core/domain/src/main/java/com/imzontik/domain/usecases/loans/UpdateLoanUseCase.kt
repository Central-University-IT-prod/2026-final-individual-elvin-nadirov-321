package com.imzontik.domain.usecases.loans

import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.repositories.LoanRepository

class UpdateLoanUseCase(
    private val repository: LoanRepository
) {
    suspend operator fun invoke(
        loan: Loan
    ) = repository.updateLoan(loan)
}