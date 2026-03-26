package com.imzontik.my_loans

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.designkit.styles.SnackbarStyle
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.my_loans.components.FilterAndSortBar
import com.imzontik.my_loans.components.ImportLoanFab
import com.imzontik.my_loans.components.LoanItem
import com.imzontik.my_loans.components.ShimmerCard
import com.imzontik.my_loans.mappers.toDraft
import com.imzontik.my_loans.states.ExportState
import com.imzontik.my_loans.states.ImportState
import com.imzontik.my_loans.states.MyLoansScreenState
import org.koin.androidx.compose.koinViewModel

@Composable
fun MyLoansScreen(
    onDetailsClicked: (Loan) -> Unit,
    onImport: (LoanDraft) -> Unit,
    onCreateSimilarClicked: (LoanDraft) -> Unit,
    onEditClicked: (LoanDraft) -> Unit,
    snackbarHostState: SnackbarHostState,
    setSnackbarStyle: (SnackbarStyle) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MyLoansViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val exportErrorMessage = stringResource(R.string.my_loans_export_error)
    val exportSuccessMessage = stringResource(R.string.my_loans_export_success)

    val importErrorMessage = stringResource(R.string.my_loans_import_error)

    val deleteMessage = stringResource(R.string.my_loans_loan_is_deleted)
    val undoMessage = stringResource(R.string.my_loans_undo_action)

    when (val state = state) {
        is MyLoansScreenState.Content -> {
            val exportState = state.exportState
            val importState = state.importState
            val pendingDeleteLoanForUndo = state.pendingDeleteLoanForUndo

            Content(
                modifier = modifier,
                loans = state.loans,
                query = state.query,
                onDeleteClicked = viewModel::deleteLoan,
                onSortSelected = viewModel::updateSort,
                onFilterTypeToggled = viewModel::toggleType,
                onResetClicked = viewModel::resetQuery,
                onDetailsClicked = onDetailsClicked,
                onLoanExport = viewModel::exportLoan,
                onImportClicked = viewModel::importLoan,
                onCreateSimilarClicked = { loan ->
                    onCreateSimilarClicked(
                        loan.toDraft()
                            .copy(id = 0)
                    )
                },
                onEditClicked = { loan ->
                    onEditClicked(loan.toDraft())
                },
                isLoading = state.isLoading
            )

            LaunchedEffect(pendingDeleteLoanForUndo) {
                if (pendingDeleteLoanForUndo == null)
                    return@LaunchedEffect

                setSnackbarStyle(SnackbarStyle.ERROR)

                val result = snackbarHostState.showSnackbar(
                    message = deleteMessage,
                    actionLabel = undoMessage,
                    duration = SnackbarDuration.Short
                )

                when (result) {
                    SnackbarResult.ActionPerformed -> {
                        viewModel.undoDelete()
                    }

                    SnackbarResult.Dismissed -> Unit
                }
            }

            LaunchedEffect(exportState) {
                when (exportState) {
                    is ExportState.Error -> {
                        setSnackbarStyle(SnackbarStyle.ERROR)

                        snackbarHostState.showSnackbar(
                            message = exportErrorMessage,
                            duration = SnackbarDuration.Short
                        )

                        viewModel.resetStates()
                    }

                    is ExportState.Success -> {
                        setSnackbarStyle(SnackbarStyle.NORMAL)

                        snackbarHostState.showSnackbar(
                            message = exportSuccessMessage,
                            duration = SnackbarDuration.Short
                        )

                        viewModel.resetStates()
                    }

                    else -> Unit
                }
            }

            LaunchedEffect(importState) {
                when (importState) {
                    is ImportState.Error -> {
                        setSnackbarStyle(SnackbarStyle.ERROR)

                        snackbarHostState.showSnackbar(
                            message = importErrorMessage,
                            duration = SnackbarDuration.Short
                        )

                        viewModel.resetStates()
                    }

                    is ImportState.Success -> {
                        viewModel.resetStates()
                        onImport(importState.draft)
                    }

                    else -> Unit
                }
            }

        }

        is MyLoansScreenState.Loading -> {
            Loading(
                modifier = modifier,
                onImportClicked = viewModel::importLoan
            )
        }
    }
}

@Composable
private fun Content(
    loans: List<Loan>,
    query: MyLoansQuery,
    modifier: Modifier = Modifier,
    onDeleteClicked: (Loan) -> Unit,
    onSortSelected: (MyLoansSortType) -> Unit,
    onFilterTypeToggled: (LoanType) -> Unit,
    onResetClicked: () -> Unit,
    onDetailsClicked: (Loan) -> Unit,
    onLoanExport: (Loan, Uri, FileType) -> Unit,
    onImportClicked: (Uri) -> Unit,
    onCreateSimilarClicked: (Loan) -> Unit,
    onEditClicked: (Loan) -> Unit,
    isLoading: Boolean
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(DesignKitTheme.paddings.screen)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Header(onImportClicked = onImportClicked)

            FilterAndSortBar(
                query = query,
                onSortSelect = onSortSelected,
                onFilterTypeToggle = onFilterTypeToggled,
                onResetClick = onResetClicked
            )

            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp16))

            if (loans.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyState()
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(loans) { loan ->
                        LoanItem(
                            loan = loan,
                            onDeleteClicked = onDeleteClicked,
                            onDetailsClicked = onDetailsClicked,
                            onLoanExport = { type, uri ->
                                onLoanExport(loan, uri, type)
                            },
                            onCreateSimilarClicked = onCreateSimilarClicked,
                            onEditClicked = onEditClicked,
                            isButtonsEnabled = !isLoading
                        )

                        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp16))
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .size(DesignKitTheme.iconSizes.dp48)
                .background(DesignKitTheme.color.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Inbox,
                contentDescription = null,
                tint = DesignKitTheme.color.onPrimaryContainer
            )
        }

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))

        Text(
            text = stringResource(R.string.my_loans_empty_message),
            style = DesignKitTheme.typography.titleMedium,
            color = DesignKitTheme.color.onSurfaceVariant
        )
    }
}

@Composable
private fun Loading(
    modifier: Modifier = Modifier,
    onImportClicked: (Uri) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(DesignKitTheme.paddings.screen)
    ) {
        Header(onImportClicked = onImportClicked)

        repeat(3) {
            ShimmerCard()
        }
    }
}

@Composable
private fun Header(onImportClicked: (Uri) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.my_loans_title),
            style = DesignKitTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.weight(1f))

        ImportLoanFab(onImport = onImportClicked)
    }

    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp24))
}