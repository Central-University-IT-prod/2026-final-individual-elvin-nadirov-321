package com.imzontik.loanhub.navigation.graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.imzontik.loanhub.navigation.Graph
import com.imzontik.loans.form.LoanFormViewModel
import com.imzontik.loans_details.LoanDetailsViewModel

@Composable
fun AppNavGraph(
    navHostController: NavHostController,
    loansScreenContent: @Composable () -> Unit,
    createLoanScreenContent: @Composable (LoanFormViewModel) -> Unit,
    myLoansScreenContent: @Composable () -> Unit,
    loanDetailsScreenContent: @Composable (LoanDetailsViewModel) -> Unit,
    updateLoanScreenContent: @Composable (LoanFormViewModel) -> Unit,
    currencyExchangeScreenContent: @Composable () -> Unit
) {
    NavHost(
        navController = navHostController,
        startDestination = Graph.Loans.route
    ) {
        loanScreenNavGraph(
            loansScreenContent = loansScreenContent,
            createLoanScreenContent = createLoanScreenContent
        )

        myLoansNavGraph(
            myLoansScreenContent = myLoansScreenContent,
            loanDetailsScreenContent = loanDetailsScreenContent,
            updateLoanScreenContent = updateLoanScreenContent
        )

        currencyExchangeNavGraph(
            currencyExchangeScreenContent = currencyExchangeScreenContent
        )
    }
}