package com.imzontik.loanhub.navigation.graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.loanhub.navigation.navigationGson
import com.imzontik.loanhub.navigation.Graph
import com.imzontik.loanhub.navigation.Screen
import com.imzontik.loans.form.LoanFormViewModel
import com.imzontik.loans_details.LoanDetailsViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

fun NavGraphBuilder.myLoansNavGraph(
    myLoansScreenContent: @Composable () -> Unit,
    loanDetailsScreenContent: @Composable (LoanDetailsViewModel) -> Unit,
    updateLoanScreenContent: @Composable (LoanFormViewModel) -> Unit
) {
    navigation(
        startDestination = Screen.MyLoans.route,
        route = Graph.MyLoans.route
    ) {
        composable(route = Screen.MyLoans.route) {
            myLoansScreenContent()
        }

        composable(
            route = Screen.LoanDetails.route,
            arguments = listOf(
                navArgument(Screen.LOAN_KEY) {
                    type = NavType.StringType
                }
            )
        ) {
            val loanJson = it.arguments?.getString(Screen.LOAN_KEY)
                ?: throw IllegalArgumentException()

            val loan = navigationGson.fromJson(
                loanJson,
                Loan::class.java
            )

            val viewModel: LoanDetailsViewModel = koinViewModel {
                parametersOf(loan)
            }

            loanDetailsScreenContent(viewModel)
        }

        composable(
            route = Screen.LoanEditForm.route,
            arguments = listOf(
                navArgument(Screen.LOAN_DRAFT_KEY) {
                    type = NavType.StringType
                }
            )
        ) {
            val loanDraftJson = it.arguments
                ?.getString(Screen.LOAN_DRAFT_KEY)
                ?: throw IllegalArgumentException()

            val loanDraft = navigationGson.fromJson(
                loanDraftJson,
                LoanDraft::class.java
            )

            val viewModel: LoanFormViewModel = koinViewModel {
                parametersOf(loanDraft, true)
            }

            updateLoanScreenContent(viewModel)
        }
    }
}