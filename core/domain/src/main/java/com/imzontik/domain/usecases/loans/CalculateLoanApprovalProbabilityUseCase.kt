package com.imzontik.domain.usecases.loans

import com.imzontik.domain.models.enums.ApprovalProbability
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.extensions.desiredAmount
import com.imzontik.domain.models.loans.extensions.term

class CalculateLoanApprovalProbabilityUseCase {
     operator fun invoke(loan: Loan): ApprovalProbability {
         val desiredAmount = loan.desiredAmount()
         val term = loan.term() ?: 0

         val income = loan.income

         if (income <= 0 || desiredAmount <= 0 || term <= 0)
             return ApprovalProbability.NONE

         val totalInterest = desiredAmount * ANNUAL_RATE * (term / 12.0)
         val monthlyPayment = (desiredAmount + totalInterest) / term
         val percent = monthlyPayment / income * 100.0

         return when {
             percent <= 40.0 -> ApprovalProbability.HIGH
             percent <= 50.0 -> ApprovalProbability.MEDIUM
             else -> ApprovalProbability.LOW
         }
    }

    private companion object {
        const val ANNUAL_RATE = 0.1
    }
}