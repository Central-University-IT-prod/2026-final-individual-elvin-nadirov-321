package com.imzontik.loans.form.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.imzontik.designkit.components.inputs.DesignKitDropdown
import com.imzontik.designkit.components.inputs.DesignKitNumericTextField
import com.imzontik.designkit.components.inputs.DesignKitSuggestTextField
import com.imzontik.designkit.components.inputs.DesignKitTextField
import com.imzontik.designkit.components.inputs.filters.DesignKitInputFilter
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.showSuggestions
import com.imzontik.loans.form.states.MoneyInputState
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.WorkState
import com.imzontik.loans.form.ui.components.NextAndBackButton
import com.imzontik.loans.form.ui.components.Header
import com.imzontik.loans.form.validators.WorkAndParamsValidator
import com.imzontik.ui.loans.mappers.toUi

@Composable
fun WorkAndParamsStepScreen(
    workState: WorkState,
    type: LoanType,
    paramsState: ParamsState,
    onWorkStateChange: (WorkState) -> Unit,
    onParamsStateChange: (ParamsState) -> Unit,
    onCarBrandChange: (String) -> Unit,
    onObjectAddressChange: (String) -> Unit,
    onNextClicked: () -> Unit,
    onBackClicked: () -> Unit,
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
            title = stringResource(R.string.loan_work_and_params),
            subtitle = stringResource(R.string.create_loan_step_3)
        )

        OrganizationSection(
            organization = workState.organization,
            onOrganizationChange = {
                onWorkStateChange(
                    workState.copy(organization = it)
                )
            },
            errorResId = errors[TextFieldType.ORGANIZATION]
        )

        InnSection(
            inn = workState.employerInn,
            onInnChange = {
                onWorkStateChange(
                    workState.copy(employerInn = it)
                )
            },
            errorResId = errors[TextFieldType.EMPLOYER_INN]
        )

        IncomeSection(
            amount = workState.income.amount,
            currencyType = workState.income.currencyType,
            onCurrencyChange = {
                val income = workState.income.copy(
                    currencyType = it
                )

                onWorkStateChange(
                    workState.copy(income = income)
                )
            },
            onValueChange = {
                val income = workState.income.copy(
                    amount = it
                )

                onWorkStateChange(
                    workState.copy(income = income)
                )
            },
            errorResId = errors[TextFieldType.INCOME]
        )

        when (paramsState) {
            is ParamsState.Auto -> {
                AutoSection(
                    carBrand = paramsState.carBrand,
                    amount = paramsState.desiredAmount.amount,
                    currencyType = paramsState.desiredAmount.currencyType,
                    term = paramsState.term,
                    onCarBrandChange = {
                        onParamsStateChange(
                            paramsState.copy(carBrand = it)
                        )
                        onCarBrandChange(it)
                    },
                    onAmountChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    amount = it
                                )
                            )
                        )
                    },
                    onCurrencyChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    currencyType = it
                                )
                            )
                        )
                    },
                    onTermChange = {
                        onParamsStateChange(
                            paramsState.copy(term = it)
                        )
                    },
                    amountErrorResId = errors[TextFieldType.DESIRED_AMOUNT],
                    termErrorResId = errors[TextFieldType.TERM],
                    suggestions = suggestions,
                    activeTextField = activeTextField
                )
            }

            is ParamsState.Consumer -> {
                ConsumerSection(
                    amount = paramsState.desiredAmount.amount,
                    currencyType = paramsState.desiredAmount.currencyType,
                    term = paramsState.term,
                    onAmountChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    amount = it
                                )
                            )
                        )
                    },
                    onTermChange = {
                        onParamsStateChange(
                            paramsState.copy(term = it)
                        )
                    },
                    onCurrencyChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    currencyType = it
                                )
                            )
                        )
                    },
                    amountErrorResId = errors[TextFieldType.DESIRED_AMOUNT],
                    termErrorResId = errors[TextFieldType.TERM]
                )
            }

            is ParamsState.Mortgage -> {
                MortgageSection(
                    address = paramsState.address,
                    amount = paramsState.desiredAmount.amount,
                    currencyType = paramsState.desiredAmount.currencyType,
                    term = paramsState.term,
                    onAddressChange = {
                        onParamsStateChange(
                            paramsState.copy(address = it)
                        )
                        onObjectAddressChange(it)
                    },
                    onAmountChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    amount = it
                                )
                            )
                        )
                    },
                    onCurrencyChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                desiredAmount = paramsState.desiredAmount.copy(
                                    currencyType = it
                                )
                            )
                        )
                    },
                    onTermChange = {
                        onParamsStateChange(
                            paramsState.copy(term = it)
                        )
                    },
                    amountErrorResId = errors[TextFieldType.DESIRED_AMOUNT],
                    termErrorResId = errors[TextFieldType.TERM],
                    suggestions = suggestions,
                    activeTextField = activeTextField
                )
            }

            is ParamsState.Credit -> Unit

            is ParamsState.Leasing -> {
                LeasingSection(
                    objectType = paramsState.objectType,
                    objectDescription = paramsState.objectDescription,
                    cost = paramsState.cost,
                    advancePercent = paramsState.advancePercent,
                    term = paramsState.term,
                    onObjectTypeChange = {
                        onParamsStateChange(paramsState.copy(objectType = it))
                    },
                    onObjectDescriptionChange = {
                        onParamsStateChange(paramsState.copy(objectDescription = it))
                    },
                    onCostChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                cost = paramsState.cost.copy(amount = it)
                            )
                        )
                    },
                    onCostCurrencyChange = {
                        onParamsStateChange(
                            paramsState.copy(
                                cost = paramsState.cost.copy(
                                    currencyType = it
                                )
                            )
                        )
                    },
                    onAdvancePercentChange = {
                        onParamsStateChange(paramsState.copy(advancePercent = it))
                    },
                    onTermChange = {
                        onParamsStateChange(paramsState.copy(term = it))
                    },
                    objectTypeErrorResId = errors[TextFieldType.OBJECT_TYPE],
                    objectDescriptionErrorResId = errors[TextFieldType.OBJECT_DESCRIPTION],
                    costErrorResId = errors[TextFieldType.COST],
                    advancePercentErrorResId = errors[TextFieldType.ADVANCE_PERCENT],
                    termErrorResId = errors[TextFieldType.TERM]
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        NextAndBackButton(
            onNextClicked = onNextClicked,
            onBackClicked = onBackClicked,
            isNextButtonEnabled = WorkAndParamsValidator.isValidForNext(
                workState = workState,
                paramsState = paramsState,
                loanType = type
            )
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.paddings.screenBottom))
    }
}

@Composable
private fun AutoSection(
    carBrand: String,
    amount: String,
    currencyType: CurrencyType,
    term: String,
    onAmountChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    onTermChange: (String) -> Unit,
    amountErrorResId: Int?,
    termErrorResId: Int?,
    onCarBrandChange: (String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?
) {
    DesignKitSuggestTextField(
        value = carBrand,
        onValueChange = onCarBrandChange,
        label = stringResource(R.string.loan_work_and_params_car_brand_label),
        placeholder = stringResource(R.string.loan_work_and_params_car_brand_placeholder),
        suggestions = TextFieldType.CAR_BRAND.showSuggestions(
            active  = activeTextField,
            suggestions = suggestions
        )
    )

    DesiredAmountSection(
        amount = amount,
        currencyType = currencyType,
        onAmountChange = onAmountChange,
        onCurrencyChange = onCurrencyChange,
        errorResId = amountErrorResId
    )

    TermSection(
        term = term,
        onTermChange = onTermChange,
        errorResId = termErrorResId
    )
}

@Composable
private fun MortgageSection(
    address: String,
    amount: String,
    currencyType: CurrencyType,
    term: String,
    onAmountChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    onTermChange: (String) -> Unit,
    amountErrorResId: Int?,
    termErrorResId: Int?,
    onAddressChange: (String) -> Unit,
    suggestions: List<String>,
    activeTextField: TextFieldType?
) {
    DesignKitSuggestTextField(
        value = address,
        onValueChange = onAddressChange,
        label = stringResource(R.string.loan_work_and_params_object_address_label),
        placeholder = stringResource(R.string.loan_work_and_params_object_address_placeholder),
        suggestions = TextFieldType.OBJECT_ADDRESS.showSuggestions(
            active  = activeTextField,
            suggestions = suggestions
        )
    )

    DesiredAmountSection(
        amount = amount,
        currencyType = currencyType,
        onAmountChange = onAmountChange,
        onCurrencyChange = onCurrencyChange,
        errorResId = amountErrorResId
    )

    TermSection(
        term = term,
        onTermChange = onTermChange,
        errorResId = termErrorResId
    )
}

@Composable
private fun ConsumerSection(
    amount: String,
    currencyType: CurrencyType,
    term: String,
    onAmountChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    onTermChange: (String) -> Unit,
    amountErrorResId: Int?,
    termErrorResId: Int?,
) {
    DesiredAmountSection(
        amount = amount,
        currencyType = currencyType,
        onAmountChange = onAmountChange,
        onCurrencyChange = onCurrencyChange,
        errorResId = amountErrorResId
    )

    TermSection(
        term = term,
        onTermChange = onTermChange,
        errorResId = termErrorResId
    )
}

@Composable
private fun LeasingSection(
    objectType: String,
    objectDescription: String,
    cost: MoneyInputState,
    advancePercent: String,
    term: String,
    onObjectTypeChange: (String) -> Unit,
    onObjectDescriptionChange: (String) -> Unit,
    onCostChange: (String) -> Unit,
    onCostCurrencyChange: (CurrencyType) -> Unit,
    onAdvancePercentChange: (String) -> Unit,
    onTermChange: (String) -> Unit,
    objectTypeErrorResId: Int?,
    objectDescriptionErrorResId: Int?,
    costErrorResId: Int?,
    advancePercentErrorResId: Int?,
    termErrorResId: Int?
) {
    val objectTypeItems = LeasingObjectType.entries.map { type ->
        type to stringResource(type.toUi().nameResId)
    }

    DesignKitDropdown(
        items = objectTypeItems.map {
            it.second
        },
        selectedItem = objectTypeItems.find { it.first.name == objectType }?.second,
        label = stringResource(R.string.loan_work_and_params_object_type_label),
        placeholder = stringResource(R.string.loan_work_and_params_object_type_placeholder),
        onSelect = { selected ->
            objectTypeItems.find { it.second == selected }?.first?.let {
                onObjectTypeChange(it.name)
            }
        },
        error = objectTypeErrorResId?.let { stringResource(it) }
    )

    DesignKitTextField(
        value = objectDescription,
        onValueChange = onObjectDescriptionChange,
        label = stringResource(R.string.loan_work_and_params_object_description_label),
        placeholder = stringResource(R.string.loan_work_and_params_object_description_placeholder),
        error = objectDescriptionErrorResId?.let { stringResource(it) }
    )

    MoneyTextField(
        value = cost.amount,
        currencyType = cost.currencyType,
        label = stringResource(R.string.loan_work_and_params_cost_label),
        placeholder = stringResource(R.string.loan_work_and_params_cost_placeholder),
        onValueChange = onCostChange,
        onCurrencyChange = onCostCurrencyChange,
        errorResId = costErrorResId
    )

    DesignKitNumericTextField(
        value = advancePercent,
        onValueChange = onAdvancePercentChange,
        label = stringResource(R.string.loan_work_and_params_advance_percent_label),
        placeholder = stringResource(R.string.loan_work_and_params_advance_percent_placeholder),
        maxDigits = 3,
        error = advancePercentErrorResId?.let { stringResource(it) }
    )

    TermSection(
        term = term,
        onTermChange = onTermChange,
        errorResId = termErrorResId
    )
}

@Composable
private fun DesiredAmountSection(
    amount: String,
    currencyType: CurrencyType,
    onAmountChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    errorResId: Int?
) {
    MoneyTextField(
        value = amount,
        label = stringResource(R.string.loan_work_and_params_desired_amount_label),
        placeholder = stringResource(R.string.loan_work_and_params_desired_amount_placeholder),
        currencyType = currencyType,
        onValueChange = onAmountChange,
        onCurrencyChange = onCurrencyChange,
        errorResId = errorResId
    )
}

@Composable
private fun TermSection(
    term: String,
    onTermChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitNumericTextField(
        value = term,
        onValueChange = onTermChange,
        label = stringResource(R.string.loan_work_and_params_term_label),
        placeholder = stringResource(R.string.loan_work_and_params_term_placeholder),
        error = errorResId?.let {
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
        label = stringResource(R.string.loan_work_and_params_employeer_inn_label),
        placeholder = stringResource(R.string.loan_work_and_params_employeer_inn_placeholder),
        maxDigits = LoanFormConstants.EMPLOYER_INN_LENGTH,
        error = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun OrganizationSection(
    organization: String,
    onOrganizationChange: (String) -> Unit,
    errorResId: Int?
) {
    DesignKitTextField(
        value = organization,
        onValueChange = onOrganizationChange,
        label = stringResource(R.string.loan_work_and_params_organization_label),
        placeholder = stringResource(R.string.loan_work_and_params_organization_placeholder),
        error = errorResId?.let {
            stringResource(it)
        }
    )
}

@Composable
private fun IncomeSection(
    amount: String,
    currencyType: CurrencyType,
    onValueChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    errorResId: Int?
) {
    MoneyTextField(
        label = stringResource(R.string.loan_work_and_params_income_label),
        placeholder = stringResource(R.string.loan_work_and_params_income_placeholder),
        value = amount,
        currencyType = currencyType,
        onValueChange = onValueChange,
        onCurrencyChange = onCurrencyChange,
        errorResId = errorResId
    )
}

@Composable
private fun MoneyTextField(
    value: String,
    currencyType: CurrencyType,
    label: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    onCurrencyChange: (CurrencyType) -> Unit,
    errorResId: Int?,
    modifier: Modifier = Modifier
) {
    val currencyItems = CurrencyType.entries.map {
        it.name
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12),
        verticalAlignment = Alignment.Top
    ) {
        DesignKitTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            label = label,
            placeholder = placeholder,
            inputFilter = DesignKitInputFilter.DecimalComma(
                maxFractionDigits = 2
            ),
            error = errorResId?.let {
                stringResource(it)
            }
        )

        DesignKitDropdown(
            items = currencyItems,
            selectedItem = currencyType.name,
            label = stringResource(R.string.loan_currency),
            onSelect = {
                onCurrencyChange(CurrencyType.valueOf(it))
            },
            modifier = Modifier
                .align(Alignment.Top)
                .width(120.dp)
        )
    }
}