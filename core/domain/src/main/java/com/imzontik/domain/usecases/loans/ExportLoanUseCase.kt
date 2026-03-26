package com.imzontik.domain.usecases.loans

import android.net.Uri
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.repositories.LoanFileRepository
import com.imzontik.domain.result.AppResult

class ExportLoanUseCase(
    private val repository: LoanFileRepository
) {
    suspend operator fun invoke(
        uri: Uri,
        loan: Loan,
        format: FileType
    ): AppResult<Unit> = repository.exportLoan(
        loan = loan,
        format = format,
        uri = uri
    )
}