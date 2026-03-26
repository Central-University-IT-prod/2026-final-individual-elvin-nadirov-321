package com.imzontik.domain.usecases.loans

import android.net.Uri
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.repositories.LoanFileRepository
import com.imzontik.domain.result.AppResult

class ImportLoanUseCase(
    private val repository: LoanFileRepository
) {
    suspend operator fun invoke(
        uri: Uri
    ): AppResult<LoanDraft> = repository.importLoan(uri)
}