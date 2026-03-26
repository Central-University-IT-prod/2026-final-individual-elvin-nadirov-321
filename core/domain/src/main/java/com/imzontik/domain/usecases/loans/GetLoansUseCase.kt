package com.imzontik.domain.usecases.loans

import com.imzontik.domain.repositories.LoanRepository

class GetLoansUseCase(
    private val repository: LoanRepository
) {
    suspend operator fun invoke() = repository.getLoans()
}