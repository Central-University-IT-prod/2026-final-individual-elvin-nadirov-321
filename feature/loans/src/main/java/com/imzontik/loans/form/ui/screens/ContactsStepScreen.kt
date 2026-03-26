package com.imzontik.loans.form.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.imzontik.designkit.components.inputs.DesignKitNumericTextField
import com.imzontik.designkit.components.inputs.DesignKitSuggestTextField
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.designkit.transformations.PhoneVisualTransformation
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.showSuggestions
import com.imzontik.loans.form.states.ContactsState
import com.imzontik.loans.form.ui.components.NextAndBackButton
import com.imzontik.loans.form.ui.components.Header
import com.imzontik.loans.form.validators.ContactsValidator

@Composable
fun ContactsStepScreen(
    state: ContactsState,
    type: LoanType,
    onStateChange: (ContactsState) -> Unit,
    onAddressChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onBackClicked: () -> Unit,
    onNextClicked: () -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?,
    errors: Map<TextFieldType, Int>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    BackHandler {
        onBackClicked()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .imePadding()
            .padding(DesignKitTheme.paddings.screen),
        verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Header(
            title = stringResource(R.string.loan_contacts),
            subtitle = stringResource(R.string.create_loan_step_2)
        )

        AddressSection(
            state = state,
            onAddressChange = {
                onStateChange(
                    state.copy(address = it)
                )

                onAddressChange(it)
            },
            suggestions = suggestions,
            activeTextField = activeTextField
        )

        EmailSection(
            state = state,
            onEmailChange = {
                onStateChange(
                    state.copy(email = it)
                )

                onEmailChange(it)
            },
            suggestions = suggestions,
            activeTextField = activeTextField,
            errorResId = errors[TextFieldType.EMAIL]
        )

        PhoneSection(
            state = state,
            onPhoneChange = {
                onStateChange(
                    state.copy(phone = it)
                )
            },
            errorResId = errors[TextFieldType.PHONE_NUMBER]
        )

        if (type == LoanType.CREDIT) {
            PostalCodeSection(
                state = state,
                onPostalCodeChange = {
                    onStateChange(
                        state.copy(postalCode = it)
                    )
                },
                errorResId = errors[TextFieldType.POSTAL_CODE]
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        NextAndBackButton(
            onNextClicked = onNextClicked,
            onBackClicked = onBackClicked,
            isNextButtonEnabled = ContactsValidator.isValid(
                type = type,
                state = state
            )
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.paddings.screenBottom))
    }
}

@Composable
fun AddressSection(
    state: ContactsState,
    onAddressChange: (String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?
) {
    DesignKitSuggestTextField(
        value = state.address,
        onValueChange = onAddressChange,
        label = stringResource(R.string.loan_contacts_address_label),
        placeholder = stringResource(R.string.loan_contacts_address_placeholder),
        suggestions = TextFieldType.ADDRESS.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        )
    )
}

@Composable
fun EmailSection(
    state: ContactsState,
    onEmailChange: (String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?,
    errorResId: Int?
) {
    DesignKitSuggestTextField(
        value = state.email,
        onValueChange = onEmailChange,
        label = stringResource(R.string.loan_contacts_email_label),
        placeholder = stringResource(R.string.loan_contacts_email_placeholder),
        suggestions = TextFieldType.EMAIL.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email
        ),
        errorText = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
fun PhoneSection(
    state: ContactsState,
    onPhoneChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitNumericTextField(
        value = state.phone,
        onValueChange = onPhoneChange,
        label = stringResource(R.string.loan_contacts_phone_label),
        placeholder = stringResource(R.string.loan_contacts_phone_placeholder),
        visualTransformation = PhoneVisualTransformation(),
        maxDigits = PhoneVisualTransformation.PHONE_LENGTH,
        error = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
fun PostalCodeSection(
    state: ContactsState,
    onPostalCodeChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitNumericTextField(
        value = state.postalCode.orEmpty(),
        onValueChange = onPostalCodeChange,
        label = stringResource(R.string.loan_contacts_postal_code_label),
        placeholder = stringResource(R.string.loan_contacts_postal_code_placeholder),
        maxDigits = LoanFormConstants.POSTAL_CODE_LENGTH,
        error = errorResId?.let {
            stringResource(it)
        }
    )
}


