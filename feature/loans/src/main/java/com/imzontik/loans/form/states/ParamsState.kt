package com.imzontik.loans.form.states

import com.imzontik.domain.models.enums.LoanType

// Было сгенерировано с помощью AI
sealed interface ParamsState {
    data class Consumer(
        val desiredAmount: MoneyInputState = MoneyInputState(),
        val term: String = ""
    ) : ParamsState

    data class Mortgage(
        val address: String = "",
        val desiredAmount: MoneyInputState = MoneyInputState(),
        val term: String = ""
    ) : ParamsState

    data class Auto(
        val carBrand: String = "",
        val desiredAmount: MoneyInputState = MoneyInputState(),
        val term: String = ""
    ) : ParamsState

    data object Credit : ParamsState

    data class Leasing(
        val objectType: String = "",
        val objectDescription: String = "",
        val cost: MoneyInputState = MoneyInputState(),
        val advancePercent: String = "",
        val term: String = ""
    ) : ParamsState

    companion object {
        fun forLoanType(
            loanType: LoanType
        ): ParamsState = when (loanType) {
            LoanType.CONSUMER -> Consumer()
            LoanType.MORTGAGE -> Mortgage()
            LoanType.AUTO -> Auto()
            LoanType.CREDIT -> Credit
            LoanType.LEASING -> Leasing()
        }
    }
}

