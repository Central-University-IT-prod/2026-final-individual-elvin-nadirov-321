package com.imzontik.loanhub.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

class NavigationState(
    val navHostController: NavHostController
) {
    fun navigateTo(
        route: String,
        popUpToRoute: String? = null,
        inclusive: Boolean = false,
        uniqueByScreenType: Boolean = true
    ) {
        if (uniqueByScreenType) {
            popExistingDestination(route)
        }

        navHostController.navigate(route) {
            popUpToRoute?.let {
                popUpTo(it) {
                    this.inclusive = inclusive
                }
            }
            launchSingleTop = true
        }
    }

    private fun popExistingDestination(route: String) {
        val targetRoute = route.toDestinationRoute()
        val currentRoute = navHostController.currentDestination
            ?.route
            ?.toDestinationRoute()

        if (currentRoute == targetRoute) {
            return
        }

        navHostController.popBackStack(
            route = targetRoute,
            inclusive = true
        )
    }

    private fun String.toDestinationRoute(): String {
        val key = substringBefore("/")

        return when (key) {
            Graph.Loans.route -> Graph.Loans.route
            Graph.MyLoans.route -> Graph.MyLoans.route
            Screen.Loans.route -> Screen.Loans.route
            Screen.MyLoans.route -> Screen.MyLoans.route
            Screen.LoanCreateForm.ROUTE_WITHOUT_ARGS -> Screen.LoanCreateForm.route
            Screen.LoanDetails.ROUTE_WITHOUT_ARGS -> Screen.LoanDetails.route
            else -> this
        }
    }

    fun popBackStack() {
        navHostController.popBackStack()
    }
}

@Composable
fun rememberNavigationState(
    navHostController: NavHostController = rememberNavController()
): NavigationState = remember {
    NavigationState(navHostController)
}