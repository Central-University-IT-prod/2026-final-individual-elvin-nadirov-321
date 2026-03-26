package com.imzontik.domain.repositories

import com.imzontik.domain.models.loans.Loan

interface LoanRepository {
    suspend fun getLoans(): List<Loan>

    suspend fun createLoan(loan: Loan)

    suspend fun deleteLoanById(id: Long)

    suspend fun updateLoan(loan: Loan)
}