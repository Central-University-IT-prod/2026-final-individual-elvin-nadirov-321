package com.imzontik.domain.usecases.loans

import com.imzontik.domain.repositories.LoanRepository

class DeleteLoanUseCase(
    private val repository: LoanRepository
) {
    suspend operator fun invoke(
        id: Long
    ) = repository.deleteLoanById(id)
}