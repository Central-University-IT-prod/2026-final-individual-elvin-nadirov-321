package com.imzontik.loans.form.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.loans.form.LoanFormEvent
import com.imzontik.loans.form.LoanFormStep
import com.imzontik.loans.form.LoanFormViewModel
import com.imzontik.loans.form.ui.screens.preview.PreviewStepScreen

@Composable
fun LoanFormScreen(
    viewModel: LoanFormViewModel,
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit,
    onSave: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            if (event is LoanFormEvent.LoanSaved) {
                onSave()
            }
        }
    }

    when (state.step) {
        LoanFormStep.PERSONAL -> {
            PersonalStepScreen(
                modifier = modifier,
                state = state.personalState,
                type = state.loanType,
                suggestions = state.suggestions,
                activeTextField = state.activeTextField,
                onBackClicked = onBackClicked,
                onNextClicked = viewModel::onNext,
                onStateChange = viewModel::updatePersonalState,
                onNameChange = viewModel::suggestNames,
                onPassportIssuedByChange = viewModel::suggestPassportsIssuedBy,
                errors = state.errors
            )
        }

        LoanFormStep.CONTACTS -> {
            ContactsStepScreen(
                modifier = modifier,
                state = state.contactsState,
                type = state.loanType,
                suggestions = state.suggestions,
                activeTextField = state.activeTextField,
                onStateChange = viewModel::updateContactsState,
                onNextClicked = viewModel::onNext,
                onBackClicked = viewModel::onBack,
                onAddressChange = viewModel::suggestAddresses,
                onEmailChange = viewModel::suggestEmails,
                errors = state.errors
            )
        }

        LoanFormStep.WORK_AND_PARAMS -> {
            WorkAndParamsStepScreen(
                workState = state.workState,
                paramsState = state.paramsState,
                type = state.loanType,
                modifier = modifier,
                onWorkStateChange = viewModel::updateWorkState,
                onParamsStateChange = viewModel::updateParamsState,
                onCarBrandChange = viewModel::suggestCarBrands,
                onObjectAddressChange = viewModel::suggestObjectAddresses,
                onBackClicked = viewModel::onBack,
                onNextClicked = viewModel::onNext,
                suggestions = state.suggestions,
                activeTextField = state.activeTextField,
                errors = state.errors
            )
        }

        LoanFormStep.PREVIEW -> {
            PreviewStepScreen(
                modifier = modifier,
                type = state.loanType,
                workState = state.workState,
                personalState = state.personalState,
                contactsState = state.contactsState,
                paramsState = state.paramsState,
                previewState = state.previewState,
                onSaveClicked = {
                    viewModel.onSaveClicked()
                },
                onBackClicked = viewModel::onBack
            )
        }
    }
}