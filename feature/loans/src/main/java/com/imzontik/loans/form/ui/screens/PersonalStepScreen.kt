package com.imzontik.loans.form.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.imzontik.designkit.components.dialogs.DesignKitDatePickerTextField
import com.imzontik.designkit.components.inputs.DesignKitNumericTextField
import com.imzontik.designkit.components.inputs.DesignKitSuggestTextField
import com.imzontik.designkit.components.inputs.filters.DesignKitInputFilter
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.designkit.transformations.DepartmentCodeVisualTransformation
import com.imzontik.designkit.transformations.PassportVisualTransformation
import com.imzontik.designkit.transformations.SnilsVisualTransformation
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.showSuggestions
import com.imzontik.loans.form.states.PersonalState
import com.imzontik.loans.form.ui.components.NextAndBackButton
import com.imzontik.loans.form.ui.components.Header
import com.imzontik.loans.form.validators.PersonalValidator
import java.time.LocalDate

@Composable
fun PersonalStepScreen(
    state: PersonalState,
    type: LoanType,
    onStateChange: (PersonalState) -> Unit,
    onNameChange: (TextFieldType, String) -> Unit,
    onPassportIssuedByChange: (String) -> Unit,
    onBackClicked: () -> Unit,
    onNextClicked: () -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?,
    errors: Map<TextFieldType, Int>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .imePadding()
            .padding(DesignKitTheme.paddings.screen),
        verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Header(
            title = stringResource(R.string.loan_personal_data),
            subtitle = stringResource(R.string.create_loan_step_1)
        )

        if (type == LoanType.AUTO) {
            NameSection(
                state = state,
                onFirstNameChange = {
                    onStateChange(
                        state.copy(firstName = it)
                    )
                },
                onMiddleNameChange = {
                    onStateChange(
                        state.copy(middleName = it)
                    )
                },
                onLastNameChange = {
                    onStateChange(
                        state.copy(lastName = it)
                    )
                },
                onNameChange = onNameChange,
                suggestions = suggestions,
                activeTextField = activeTextField,
                firstNameErrorResId = errors[TextFieldType.FIRST_NAME],
                lastNameErrorResId = errors[TextFieldType.LAST_NAME],
                middleNameErrorResId = errors[TextFieldType.MIDDLE_NAME]
            )
        } else {
            FioSection(
                state = state,
                onFioChange = { fio ->
                    val parts = fio.trim()
                        .split(" ")
                        .filter {
                            it.isNotBlank()
                        }

                    onStateChange(
                        state.copy(
                            lastName = parts.getOrNull(0).orEmpty(),
                            firstName = parts.getOrNull(1).orEmpty(),
                            middleName = parts.drop(2).joinToString(" ")
                        )
                    )

                    onNameChange(
                        TextFieldType.FIO,
                        fio.trim()
                    )
                },
                suggestions = suggestions,
                activeTextField = activeTextField,
                errorResId = errors[TextFieldType.FIO]
            )
        }

        PassportSection(
            state = state,
            onStateChange = onStateChange,
            onPassportIssuedByChange = onPassportIssuedByChange,
            suggestions = suggestions,
            activeTextField = activeTextField,
            onPassportIssuedDateChange = {
                onStateChange(state.copy(passportIssuedDate = it))
            },
            passportSeriesNumberErrorResId =
                errors[TextFieldType.PASSPORT_SERIES_NUMBER],
            passportDeptCodeErrorResId =
                errors[TextFieldType.PASSPORT_DEPT_CODE]
        )

        InnSection(
            inn = state.inn,
            onInnChange = {
                onStateChange(state.copy(inn = it))
            },
            errorResId = errors[TextFieldType.INN]
        )

        SnilsSection(
            snils = state.snils,
            onSnilsChange = {
                onStateChange(state.copy(snils = it))
            },
            errorResId = errors[TextFieldType.SNILS]
        )

        Spacer(modifier = Modifier.weight(1f))

        NextAndBackButton(
            onNextClicked = onNextClicked,
            onBackClicked = onBackClicked,
            isNextButtonEnabled = PersonalValidator.isValidForNext(
                state = state,
                loanType = type
            )
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.paddings.screenBottom))
    }
}

@Composable
private fun NameSection(
    state: PersonalState,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onMiddleNameChange: (String) -> Unit,
    onNameChange: (TextFieldType, String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?,
    firstNameErrorResId: Int?,
    lastNameErrorResId: Int?,
    middleNameErrorResId: Int?
) {
    DesignKitSuggestTextField(
        value = state.lastName,
        onValueChange = {
            onLastNameChange(it)
            onNameChange(TextFieldType.LAST_NAME, it)
        },
        label = stringResource(R.string.loan_personal_last_name_label),
        placeholder = stringResource(R.string.loan_personal_last_name_placeholder),
        suggestions = TextFieldType.LAST_NAME.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        ),
        inputFilter = DesignKitInputFilter.NoWhitespace,
        errorText = lastNameErrorResId?.let {
            stringResource(it)
        }
    )

    DesignKitSuggestTextField(
        value = state.firstName,
        onValueChange = {
            onFirstNameChange(it)
            onNameChange(TextFieldType.FIRST_NAME, it)
        },
        label = stringResource(R.string.loan_personal_first_name_label),
        placeholder = stringResource(R.string.loan_personal_first_name_placeholder),
        suggestions = TextFieldType.FIRST_NAME.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        ),
        inputFilter = DesignKitInputFilter.NoWhitespace,
        errorText = firstNameErrorResId?.let {
            stringResource(it)
        }
    )

    DesignKitSuggestTextField(
        value = state.middleName,
        onValueChange = {
            onMiddleNameChange(it.trim())
            onNameChange(TextFieldType.MIDDLE_NAME, it.trim())
        },
        label = stringResource(R.string.loan_personal_middle_name_label),
        placeholder = stringResource(R.string.loan_personal_middle_name_placeholder),
        suggestions = TextFieldType.MIDDLE_NAME.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        ),
        errorText = middleNameErrorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun FioSection(
    state: PersonalState,
    onFioChange: (String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType? = null,
    errorResId: Int?
) {
    val fio = listOf(
        state.lastName,
        state.firstName,
        state.middleName
    ).filter {
        it.isNotBlank()
    }.joinToString(" ")

    DesignKitSuggestTextField(
        value = fio,
        onValueChange = {
            onFioChange(it)
        },
        label = stringResource(R.string.loan_personal_fio_label),
        placeholder = stringResource(R.string.loan_personal_fio_placeholder),
        suggestions = TextFieldType.FIO.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        ),
        errorText = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun PassportSection(
    state: PersonalState,
    onStateChange: (PersonalState) -> Unit,
    onPassportIssuedByChange: (String) -> Unit,
    onPassportIssuedDateChange: (LocalDate?) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?,
    passportSeriesNumberErrorResId: Int?,
    passportDeptCodeErrorResId: Int?
) {
    DesignKitNumericTextField(
        value = state.passportSeriesNumber,
        onValueChange = {
            onStateChange(
                state.copy(passportSeriesNumber = it)
            )
        },
        label = stringResource(R.string.loan_personal_passport_series_number_label),
        placeholder = stringResource(R.string.loan_personal_passport_series_number_placeholder),
        maxDigits = PassportVisualTransformation.PASSPORT_LENGTH,
        visualTransformation = PassportVisualTransformation(),
        error = passportSeriesNumberErrorResId?.let {
            stringResource(it)
        }
    )

    DesignKitSuggestTextField(
        value = state.passportIssuedBy,
        onValueChange = {
            onStateChange(
                state.copy(passportIssuedBy = it)
            )
            onPassportIssuedByChange(it)
        },
        label = stringResource(R.string.loan_personal_passport_issued_by_label),
        placeholder = stringResource(R.string.loan_personal_passport_issued_by_placeholder),
        suggestions = TextFieldType.PASSPORT_ISSUED_BY.showSuggestions(
            active = activeTextField,
            suggestions = suggestions
        )
    )

    DesignKitDatePickerTextField(
        value = state.passportIssuedDate,
        onValueChange = {
            onPassportIssuedDateChange(it)
        },
        label = stringResource(R.string.loan_personal_passport_issued_date_label),
        placeholder = stringResource(R.string.loan_personal_passport_issued_date_placeholder),
        confirmLabel = stringResource(R.string.confirm),
        dismissLabel = stringResource(R.string.dismiss),
        maxDate = LocalDate.now()
    )

    DesignKitNumericTextField(
        value = state.passportDeptCode,
        onValueChange = {
            onStateChange(
                state.copy(passportDeptCode = it)
            )
        },
        label = stringResource(R.string.loan_personal_passport_dept_code_label),
        placeholder = stringResource(R.string.loan_personal_passport_dept_code_placeholder),
        maxDigits = DepartmentCodeVisualTransformation.DEPARTMENT_CODE_LENGTH,
        visualTransformation = DepartmentCodeVisualTransformation(),
        error = passportDeptCodeErrorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun InnSection(
    inn: String,
    onInnChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitNumericTextField(
        value = inn,
        onValueChange = onInnChange,
        label = stringResource(R.string.loan_personal_inn_label),
        placeholder = stringResource(R.string.loan_personal_inn_placeholder),
        maxDigits = LoanFormConstants.INN_LENGTH,
        error = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun SnilsSection(
    snils: String,
    onSnilsChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitNumericTextField(
        value = snils,
        onValueChange = onSnilsChange,
        label = stringResource(R.string.loan_personal_snils_label),
        placeholder = stringResource(R.string.loan_personal_snils_placeholder),
        maxDigits = SnilsVisualTransformation.SNILS_LENGTH,
        visualTransformation = SnilsVisualTransformation(),
        error = errorResId?.let {
            stringResource(it)
        }
    )
}