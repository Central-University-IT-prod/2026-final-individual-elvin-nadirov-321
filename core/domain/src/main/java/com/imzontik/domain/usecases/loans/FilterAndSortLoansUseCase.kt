package com.imzontik.domain.usecases.loans

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan

class FilterAndSortLoansUseCase {
    operator fun invoke(
        loans: List<Loan>,
        isNewestFirst: Boolean,
        selectedTypes: Set<LoanType>
    ): List<Loan> {
        val filteredLoans = if (selectedTypes.isEmpty()) {
            loans
        } else {
            loans.filter { loan ->
                loan.type in selectedTypes
            }
        }

        return if (isNewestFirst) {
            filteredLoans.sortedWith(
                compareByDescending<Loan> {
                    it.createdAt
                }.thenByDescending {
                    it.id
                }
            )
        } else {
            filteredLoans.sortedWith(
                compareBy<Loan> {
                    it.createdAt
                }.thenBy {
                    it.id
                }
            )
        }
    }
}
