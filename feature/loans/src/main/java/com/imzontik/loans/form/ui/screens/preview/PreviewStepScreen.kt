package com.imzontik.loans.form.ui.screens.preview

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.designkit.transformations.DepartmentCodeVisualTransformation
import com.imzontik.designkit.transformations.PassportVisualTransformation
import com.imzontik.designkit.transformations.PhoneVisualTransformation
import com.imzontik.designkit.transformations.SnilsVisualTransformation
import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.states.ContactsState
import com.imzontik.loans.form.states.MoneyInputState
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.PersonalState
import com.imzontik.loans.form.states.PreviewState
import com.imzontik.loans.form.states.WorkState
import com.imzontik.loans.form.ui.components.BackButton
import com.imzontik.loans.form.ui.components.SaveAndBackButton
import com.imzontik.loans.form.ui.components.Header
import com.imzontik.loans.form.ui.screens.preview.components.PreviewSectionCard
import com.imzontik.loans.form.ui.screens.preview.components.ShimmerCard
import com.imzontik.ui.loans.mappers.toUi
import java.time.format.DateTimeFormatter

@Composable
fun PreviewStepScreen(
    personalState: PersonalState,
    contactsState: ContactsState,
    workState: WorkState,
    paramsState: ParamsState,
    previewState: PreviewState,
    type: LoanType,
    onSaveClicked: () -> Unit,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val emptyValue = stringResource(R.string.loan_preview_empty_value)
    val previewReady = previewState as? PreviewState.Ready
    val isLoading = previewState is PreviewState.Loading
    val context = LocalContext.current

    BackHandler {
        onBackClicked()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(DesignKitTheme.paddings.screen),
        verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Header(
            title = stringResource(R.string.loan_preview_title),
            subtitle = stringResource(R.string.create_loan_step_4)
        )

        if (isLoading) {
            repeat(4) {
                ShimmerCard()
            }
        } else {
            PreviewSectionCard(
                title = stringResource(R.string.loan_preview_section_application),
                rows = listOf(
                    PreviewRowItem(
                        labelResId = R.string.loan_preview_field_loan_type,
                        value = stringResource(type.toUi().nameResId)
                    )
                )
            )

            PreviewSectionCard(
                title = stringResource(R.string.loan_preview_section_personal),
                rows = buildPersonalRows(
                    type = type,
                    personalState = personalState
                )
            )

            PreviewSectionCard(
                title = stringResource(R.string.loan_preview_section_contacts),
                rows = buildContactsRows(contactsState = contactsState)
            )

            PreviewSectionCard(
                title = stringResource(R.string.loan_preview_section_work),
                rows = listOf(
                    PreviewRowItem(
                        labelResId = R.string.loan_work_and_params_organization_label,
                        value = workState.organization
                    ),
                    PreviewRowItem(
                        labelResId = R.string.loan_work_and_params_employeer_inn_label,
                        value = workState.employerInn
                    ),
                    PreviewRowItem(
                        labelResId = R.string.loan_work_and_params_income_label,
                        value = previewReady?.incomeRub?.let {
                            "$it RUB"
                        } ?: formatMoney(workState.income, emptyValue)
                    )
                )
            )

            PreviewSectionCard(
                title = stringResource(R.string.loan_preview_section_params),
                rows = buildParamsRows(
                    paramsState = paramsState,
                    emptyValue = emptyValue,
                    desiredAmount = previewReady?.desiredAmountRub,
                    costRub = previewReady?.costRub,
                    getString = context::getString,
                    getTermFormatted = { context.getString(R.string.term_months_format, it) }
                )
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        if (isLoading) {
            BackButton(
                onClick = onBackClicked,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            SaveAndBackButton(
                onSaveClicked = onSaveClicked,
                onBackClicked = onBackClicked
            )
        }

        Spacer(modifier = Modifier.height(DesignKitTheme.paddings.screenBottom))
    }
}

private fun buildContactsRows(
    contactsState: ContactsState
): List<PreviewRowItem> {
    val rows = mutableListOf<PreviewRowItem>()

    val phone = PhoneVisualTransformation().filter(
        AnnotatedString(contactsState.phone)
    ).text.text

    rows += PreviewRowItem(
        labelResId = R.string.loan_contacts_address_label,
        value = contactsState.address
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_contacts_email_label,
        value = contactsState.email
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_contacts_phone_label,
        value = phone
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_contacts_postal_code_label,
        value = contactsState.postalCode
    )

    return rows
}

private fun buildPersonalRows(
    type: LoanType,
    personalState: PersonalState
): List<PreviewRowItem> {
    val rows = mutableListOf<PreviewRowItem>()

    val snils = SnilsVisualTransformation().filter(
        AnnotatedString(personalState.snils)
    ).text.text

    val deptCode = DepartmentCodeVisualTransformation().filter(
        AnnotatedString(personalState.passportDeptCode)
    ).text.text

    val passportSeriesNumber = PassportVisualTransformation().filter(
        AnnotatedString(personalState.passportSeriesNumber)
    ).text.text

    if (type == LoanType.AUTO) {
        rows += PreviewRowItem(
            labelResId = R.string.loan_personal_last_name_label,
            value = personalState.lastName
        )

        rows += PreviewRowItem(
            labelResId = R.string.loan_personal_first_name_label,
            value = personalState.firstName
        )

        rows += PreviewRowItem(
            labelResId = R.string.loan_personal_middle_name_label,
            value = personalState.middleName
        )
    } else {
        rows += PreviewRowItem(
            labelResId = R.string.loan_preview_field_full_name,
            value = listOf(
                personalState.lastName,
                personalState.firstName,
                personalState.middleName
            ).joinToString(" ")
        )
    }

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_passport_series_number_label,
        value = passportSeriesNumber
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_passport_issued_by_label,
        value = personalState.passportIssuedBy
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_passport_issued_date_label,
        value = personalState.passportIssuedDate?.format(
            DateTimeFormatter.ofPattern(
                LoanFormConstants.PREVIEW_DATE_PATTERN
            )
        )
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_passport_dept_code_label,
        value = deptCode
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_inn_label,
        value = personalState.inn
    )

    rows += PreviewRowItem(
        labelResId = R.string.loan_personal_snils_label,
        value = snils
    )

    return rows
}

private fun buildParamsRows(
    paramsState: ParamsState,
    emptyValue: String,
    desiredAmount: Long?,
    costRub: Long?,
    getString: (Int) -> String,
    getTermFormatted: (Int) -> String
): List<PreviewRowItem> {
    return when (paramsState) {
        is ParamsState.Consumer -> listOf(
            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_desired_amount_label,
                value = desiredAmount?.let {
                    "$it RUB"
                } ?: formatMoney(paramsState.desiredAmount, emptyValue)
            ),

            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_term_label,
                value = paramsState.term.takeIf { it.isNotBlank() }?.toIntOrNull()?.let(getTermFormatted) ?: emptyValue
            )
        )

        is ParamsState.Mortgage -> listOf(
            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_object_address_label,
                value = paramsState.address
            ),

            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_mortgage_desired_amount_label,
                value = desiredAmount?.let {
                    "$it RUB"
                } ?: formatMoney(paramsState.desiredAmount, emptyValue)
            ),

            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_term_label,
                value = paramsState.term.takeIf { it.isNotBlank() }?.toIntOrNull()?.let(getTermFormatted) ?: emptyValue
            )
        )

        is ParamsState.Auto -> listOf(
            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_car_brand_label,
                value = paramsState.carBrand
            ),

            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_desired_amount_label,
                value = desiredAmount?.let {
                    "$it RUB"
                } ?: formatMoney(paramsState.desiredAmount, emptyValue)
            ),

            PreviewRowItem(
                labelResId = R.string.loan_work_and_params_term_label,
                value = paramsState.term.takeIf { it.isNotBlank() }?.toIntOrNull()?.let(getTermFormatted) ?: emptyValue
            )
        )

        is ParamsState.Leasing -> {
            val objectTypeLabel = paramsState.objectType.let { name ->
                LeasingObjectType.entries.find { it.name == name }?.let { type ->
                    getString(type.toUi().nameResId)
                } ?: name
            }

            listOf(
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_object_type_label,
                    value = objectTypeLabel
                ),
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_object_description_label,
                    value = paramsState.objectDescription.ifEmpty {
                        emptyValue
                    }
                ),
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_cost_label,
                    value = costRub?.let {
                        "$it RUB"
                    } ?: formatMoney(paramsState.cost, emptyValue)
                ),
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_advance_percent_label,
                    value = paramsState.advancePercent.ifEmpty { emptyValue }
                ),
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_financing_amount_label,
                    value = desiredAmount?.let {
                        "$it RUB"
                    } ?: emptyValue
                ),
                PreviewRowItem(
                    labelResId = R.string.loan_work_and_params_term_label,
                    value = paramsState.term.takeIf { it.isNotBlank() }?.toIntOrNull()?.let(getTermFormatted) ?: emptyValue
                )
            )
        }

        ParamsState.Credit -> listOf(
            PreviewRowItem(
                labelResId = R.string.loan_preview_no_extra_params,
                value = emptyValue
            )
        )
    }
}

private fun formatMoney(
    value: MoneyInputState,
    emptyValue: String
): String {
    if (value.amount.isBlank())
        return emptyValue

    return "${value.amount} ${value.currencyType.name}"
}