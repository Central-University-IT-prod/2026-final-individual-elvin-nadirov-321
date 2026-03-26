package com.imzontik.ui.loans.mappers

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.House
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.ui.R
import com.imzontik.ui.loans.LoanItemUi

fun LoanType.toUi() = when (this) {
    LoanType.CONSUMER -> {
        LoanItemUi(
            nameResId = R.string.loan_consumer,
            descriptionResId = R.string.loan_consumer_description,
            icon = Icons.Outlined.AccountBalanceWallet,
            type = this
        )
    }

    LoanType.MORTGAGE -> {
        LoanItemUi(
            nameResId = R.string.loan_mortgage,
            descriptionResId = R.string.loan_mortgage_description,
            icon = Icons.Outlined.House,
            type = this
        )
    }

    LoanType.CREDIT -> {
        LoanItemUi(
            nameResId = R.string.loan_credit,
            descriptionResId = R.string.loan_credit_description,
            icon = Icons.Outlined.CreditCard,
            type = this
        )
    }

    LoanType.AUTO -> {
        LoanItemUi(
            nameResId = R.string.loan_auto,
            descriptionResId = R.string.loan_auto_description,
            icon = Icons.Outlined.DirectionsCar,
            type = this
        )
    }

    LoanType.LEASING -> {
        LoanItemUi(
            nameResId = R.string.loan_leasing,
            descriptionResId = R.string.loan_leasing_description,
            icon = Icons.Outlined.AccountBalance,
            type = this
        )
    }
}