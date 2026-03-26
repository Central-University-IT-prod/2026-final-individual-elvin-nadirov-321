package com.imzontik.domain.usecases.loans

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.repositories.LoanRepository

class GetLoansByTypeUseCase(
    private val repository: LoanRepository
) {
    suspend operator fun invoke(
        type: LoanType
    ): List<Loan> = repository.getLoans().filter {
        it.type == type
    }
}