package com.imzontik.loanhub.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.imzontik.currency_rates.CurrencyExchangeScreen
import com.imzontik.designkit.components.buttons.DesignKitTextButton
import com.imzontik.designkit.styles.SnackbarStyle
import com.imzontik.designkit.styles.containerColor
import com.imzontik.designkit.styles.contentColor
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.loanhub.navigation.BottomNavigationItem
import com.imzontik.loanhub.navigation.Screen
import com.imzontik.loanhub.navigation.graphs.AppNavGraph
import com.imzontik.loanhub.navigation.rememberNavigationState
import com.imzontik.loans.form.ui.screens.LoanFormScreen
import com.imzontik.loans.loans.LoansScreen
import com.imzontik.loans_details.LoanDetailsScreen
import com.imzontik.my_loans.MyLoansScreen

@Composable
fun RootScreen() {
    val navigationState = rememberNavigationState()

    val snackbarHostState = remember {
        SnackbarHostState()
    }
    var snackbarStyle by remember {
        mutableStateOf(SnackbarStyle.NORMAL)
    }

    val navController = navigationState.navHostController
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val items = listOf(
        BottomNavigationItem.Loans,
        BottomNavigationItem.MyLoans,
        BottomNavigationItem.CurrencyRates
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    modifier = Modifier
                        .padding(DesignKitTheme.paddings.dp12),
                    action = {
                        data.visuals.actionLabel?.let { label ->
                            DesignKitTextButton(
                                onClick = {
                                    data.performAction()
                                }
                            ) {
                                Text(
                                    text = label,
                                    style = DesignKitTheme.typography.labelMedium
                                )
                            }
                        }
                    },
                    containerColor = snackbarStyle.containerColor(),
                    contentColor = snackbarStyle.contentColor()
                ) {
                    Text(
                        text = data.visuals.message,
                        style = DesignKitTheme.typography.bodyMedium
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = DesignKitTheme.color.surfaceVariant
            ) {
                items.forEach { item ->
                    val selected = currentDestination
                        ?.hierarchy
                        ?.any {
                            it.route == item.route
                        } == true

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            if (!selected) {
                                navigationState.navigateTo(item.route)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = item.imageVector,
                                contentDescription = null
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(item.labelId)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            unselectedIconColor = DesignKitTheme.color.onSurfaceVariant,
                            unselectedTextColor = DesignKitTheme.color.onSurfaceVariant,
                            indicatorColor = Color.Transparent,
                            selectedIconColor = DesignKitTheme.color.primary,
                            selectedTextColor = DesignKitTheme.color.primary
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        AppNavGraph(
            navHostController = navigationState.navHostController,
            loansScreenContent = {
                LoansScreen(
                    modifier = Modifier.padding(paddingValues),
                    onLoanClicked = { loanType ->
                        val draft = LoanDraft(
                            type = loanType
                        )

                        navigationState.navigateTo(
                            Screen.LoanCreateForm.getRouteWithArgs(draft)
                        )
                    }
                )
            },
            createLoanScreenContent = { viewModel ->
                LoanFormScreen(
                    modifier = Modifier.padding(paddingValues),
                    viewModel = viewModel,
                    onBackClicked = {
                        navigationState.popBackStack()
                    },
                    onSave = {
                        navigationState.navigateTo(
                            route = Screen.MyLoans.route,
                            popUpToRoute = Screen.Loans.route,
                            inclusive = false
                        )
                    }
                )
            },
            updateLoanScreenContent = { viewModel ->
                LoanFormScreen(
                    modifier = Modifier.padding(paddingValues),
                    viewModel = viewModel,
                    onBackClicked = {
                        navigationState.popBackStack()
                    },
                    onSave = {
                        navigationState.navigateTo(
                            route = Screen.MyLoans.route,
                            popUpToRoute = Screen.Loans.route,
                            inclusive = false
                        )
                    }
                )

            },
            myLoansScreenContent = {
                MyLoansScreen(
                    modifier = Modifier.padding(paddingValues),
                    snackbarHostState = snackbarHostState,
                    onDetailsClicked = { loan ->
                        navigationState.navigateTo(
                            Screen.LoanDetails.getRouteWithArgs(loan)
                        )
                    },
                    setSnackbarStyle = {
                        snackbarStyle = it
                    },
                    onImport = { draft ->
                        navigationState.navigateTo(
                            Screen.LoanCreateForm.getRouteWithArgs(draft)
                        )
                    },
                    onCreateSimilarClicked = { draft ->
                        navigationState.navigateTo(
                            Screen.LoanCreateForm.getRouteWithArgs(draft)
                        )
                    },
                    onEditClicked = { draft ->
                        navigationState.navigateTo(
                            Screen.LoanEditForm.getRouteWithArgs(draft)
                        )
                    }
                )
            },
            loanDetailsScreenContent = { viewModel ->
                LoanDetailsScreen(
                    modifier = Modifier.padding(paddingValues),
                    viewModel = viewModel,
                    onBackClicked = {
                        navigationState.popBackStack()
                    }
                )
            },
            currencyExchangeScreenContent = {
                CurrencyExchangeScreen(
                    modifier = Modifier.padding(paddingValues)
                )
            }
        )
    }
}