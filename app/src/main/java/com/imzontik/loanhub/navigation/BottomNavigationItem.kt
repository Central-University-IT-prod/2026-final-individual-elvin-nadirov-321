package com.imzontik.loanhub.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CurrencyExchange
import androidx.compose.ui.graphics.vector.ImageVector
import com.imzontik.loanhub.R

sealed class BottomNavigationItem(
    val route: String,
    val labelId: Int,
    val imageVector: ImageVector
) {
    data object Loans : BottomNavigationItem(
        route = Graph.Loans.route,
        labelId = R.string.bottom_item_loans,
        imageVector = Icons.Outlined.AccountBalanceWallet
    )

    data object MyLoans : BottomNavigationItem(
        route = Graph.MyLoans.route,
        labelId = R.string.bottom_item_my_loans,
        imageVector = Icons.AutoMirrored.Outlined.ReceiptLong
    )

    data object CurrencyRates : BottomNavigationItem(
        route = Graph.CurrencyExchange.route,
        labelId = R.string.bottom_item_exchange,
        imageVector = Icons.Outlined.CurrencyExchange
    )
}