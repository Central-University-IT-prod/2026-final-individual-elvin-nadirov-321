package com.imzontik.loanhub.navigation.graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.imzontik.loanhub.navigation.navigationGson
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.loanhub.navigation.Graph
import com.imzontik.loanhub.navigation.Screen
import com.imzontik.loans.form.LoanFormViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

fun NavGraphBuilder.loanScreenNavGraph(
    loansScreenContent: @Composable () -> Unit,
    createLoanScreenContent: @Composable (LoanFormViewModel) -> Unit
) {
    navigation(
        startDestination = Screen.Loans.route,
        route = Graph.Loans.route
    ) {
        composable(route = Screen.Loans.route) {
            loansScreenContent()
        }

        composable(
            route = Screen.LoanCreateForm.route,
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
                parametersOf(loanDraft, false)
            }

            createLoanScreenContent(viewModel)
        }
    }
}