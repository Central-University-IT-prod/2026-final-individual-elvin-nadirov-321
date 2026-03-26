package com.imzontik.loanhub.navigation

import android.net.Uri
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.LoanDraft

sealed class Graph(
    val route: String
) {
    data object Loans : Graph(GRAPH_LOANS)
    data object MyLoans : Graph(GRAPH_MY_LOANS)
    data object CurrencyExchange : Graph(GRAPH_CURRENCY_EXCHANGE)

    companion object {
        private const val GRAPH_LOANS = "graph_loans"
        private const val GRAPH_MY_LOANS = "graph_my_loans"
        private const val GRAPH_CURRENCY_EXCHANGE = "graph_currency_exchange"
    }
}

sealed class Screen(
    val route: String
) {
    data object Loans : Screen(SCREEN_LOANS)

    data object LoanCreateForm : Screen(SCREEN_LOAN_CREATE_FORM) {
        const val ROUTE_WITHOUT_ARGS = "screen_loan_create_form"

        fun getRouteWithArgs(draft: LoanDraft): String {
            val loanDraftJson = navigationGson.toJson(draft)
            return "$ROUTE_WITHOUT_ARGS/${loanDraftJson.encode()}"
        }
    }

    data object MyLoans : Screen(SCREEN_MY_LOANS)

    data object LoanDetails : Screen(SCREEN_LOAN_DETAILS) {
        const val ROUTE_WITHOUT_ARGS = "screen_loan_details"

        fun getRouteWithArgs(loan: Loan): String {
            val loanJson = navigationGson.toJson(loan)
            return "$ROUTE_WITHOUT_ARGS/${loanJson.encode()}"
        }
    }

    data object LoanEditForm : Screen(SCREEN_LOAN_EDIT_FORM) {
        const val ROUTE_WITHOUT_ARGS = "screen_loan_edit_form"

        fun getRouteWithArgs(draft: LoanDraft): String {
            val loanDraftJson = navigationGson.toJson(draft)
            return "$ROUTE_WITHOUT_ARGS/${loanDraftJson.encode()}"
        }
    }

    data object CurrencyExchange : Screen(SCREEN_CURRENCY_EXCHANGE)

    companion object {
        const val LOAN_DRAFT_KEY = "loanDraft"
        const val LOAN_KEY = "loan"

        private const val SCREEN_LOANS = "screen_loans"
        private const val SCREEN_LOAN_CREATE_FORM = "screen_loan_create_form/{$LOAN_DRAFT_KEY}"

        private const val SCREEN_MY_LOANS = "screen_my_loans"
        private const val SCREEN_LOAN_DETAILS = "screen_loan_details/{$LOAN_KEY}"
        private const val SCREEN_LOAN_EDIT_FORM = "screen_loan_edit_form/{$LOAN_DRAFT_KEY}"

        private const val SCREEN_CURRENCY_EXCHANGE = "screen_currency_exchange"
    }
}

fun String.encode(): String {
    return Uri.encode(this)
}