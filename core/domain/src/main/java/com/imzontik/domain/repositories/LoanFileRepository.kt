package com.imzontik.domain.repositories

import android.net.Uri
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.result.AppResult

interface LoanFileRepository {
    suspend fun exportLoan(
        loan: Loan,
        uri: Uri,
        format: FileType
    ): AppResult<Unit>

    suspend fun importLoan(
        uri: Uri
    ): AppResult<LoanDraft>
}