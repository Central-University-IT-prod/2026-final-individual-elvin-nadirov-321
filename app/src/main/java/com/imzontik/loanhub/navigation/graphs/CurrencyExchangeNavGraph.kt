package com.imzontik.loanhub.navigation.graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.imzontik.loanhub.navigation.Graph
import com.imzontik.loanhub.navigation.Screen

fun NavGraphBuilder.currencyExchangeNavGraph(
    currencyExchangeScreenContent: @Composable () -> Unit
) {
    navigation(
        startDestination = Screen.CurrencyExchange.route,
        route = Graph.CurrencyExchange.route
    ) {
        composable(route = Screen.CurrencyExchange.route) {
            currencyExchangeScreenContent()
        }
    }
}
