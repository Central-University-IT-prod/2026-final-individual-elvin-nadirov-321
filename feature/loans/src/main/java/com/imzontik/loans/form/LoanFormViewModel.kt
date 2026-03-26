package com.imzontik.loans.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imzontik.analytics.api.Analytics
import com.imzontik.domain.models.Suggestion
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.enums.RoundingType
import com.imzontik.domain.models.enums.applyRounding
import com.imzontik.domain.models.loans.AutoDetails
import com.imzontik.domain.models.loans.ConsumerDetails
import com.imzontik.domain.models.loans.LeasingDetails
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.MortgageDetails
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.result.AppResult
import com.imzontik.domain.usecases.currencies.ConvertUseCase
import com.imzontik.domain.usecases.loans.CreateLoanUseCase
import com.imzontik.domain.usecases.loans.UpdateLoanUseCase
import com.imzontik.domain.usecases.suggestions.SuggestCarBrandUseCase
import com.imzontik.domain.usecases.suggestions.SuggestEmailUseCase
import com.imzontik.domain.usecases.suggestions.SuggestFioUseCase
import com.imzontik.domain.usecases.suggestions.SuggestPartyUseCase
import com.imzontik.domain.usecases.suggestions.SuggestAddressUseCase
import com.imzontik.loans.form.states.ContactsState
import com.imzontik.loans.form.states.LoanFormScreenState
import com.imzontik.loans.form.states.MoneyInputState
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.PersonalState
import com.imzontik.loans.form.states.PreviewState
import com.imzontik.loans.form.states.WorkState
import com.imzontik.loans.form.validators.ContactsValidator
import com.imzontik.loans.form.validators.PersonalValidator
import com.imzontik.loans.form.validators.WorkAndParamsValidator
import com.imzontik.loans.mappers.toState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.lang.IllegalArgumentException

class LoanFormViewModel(
    private val analytics: Analytics,
    private val suggestFioUseCase: SuggestFioUseCase,
    private val suggestEmailUseCase: SuggestEmailUseCase,
    private val suggestAddressUseCase: SuggestAddressUseCase,
    private val suggestPartyUseCase: SuggestPartyUseCase,
    private val suggestCarBrandUseCase: SuggestCarBrandUseCase,
    private val convertUseCase: ConvertUseCase,
    private val createLoanUseCase: CreateLoanUseCase,
    private val updateLoanUseCase: UpdateLoanUseCase,
    private val draft: LoanDraft,
    private val isEditing: Boolean
) : ViewModel() {
    private var suggestJob: Job? = null
    private var previewJob: Job? = null

    private val _state = MutableStateFlow(
        draft.toState().let { initial ->
            initial.copy(errors = buildAllErrors(initial))
        }
    )
    private val _events = MutableSharedFlow<LoanFormEvent>()

    val state: StateFlow<LoanFormScreenState> = _state.asStateFlow()
    val events: SharedFlow<LoanFormEvent> = _events.asSharedFlow()

    init {
        analytics.screen(
            name = "create_loan",
            params = mapOf(
                "loan_type" to draft.type.name,
                "step" to "personal"
            )
        )
    }

    fun onNext() {
        val current = _state.value

        when (current.step) {
            LoanFormStep.PERSONAL -> {
                analytics.event(
                    name = "create_loan_step_next",
                    params = mapOf(
                        "from_step" to current.step.name,
                        "to_step" to LoanFormStep.CONTACTS.name
                    )
                )

                _state.value = current.copy(
                    step = LoanFormStep.CONTACTS,
                    suggestions = emptyList(),
                    activeTextField = null,
                    previewState = PreviewState.Initial
                )
            }

            LoanFormStep.CONTACTS -> {
                analytics.event(
                    name = "create_loan_step_next",
                    params = mapOf(
                        "from_step" to current.step.name,
                        "to_step" to LoanFormStep.WORK_AND_PARAMS.name
                    )
                )

                _state.value = current.copy(
                    step = LoanFormStep.WORK_AND_PARAMS,
                    suggestions = emptyList(),
                    activeTextField = null,
                    previewState = PreviewState.Initial
                )
            }

            LoanFormStep.WORK_AND_PARAMS -> {
                analytics.event(
                    name = "create_loan_step_next",
                    params = mapOf(
                        "from_step" to current.step.name,
                        "to_step" to LoanFormStep.PREVIEW.name
                    )
                )

                _state.value = current.copy(
                    step = LoanFormStep.PREVIEW,
                    suggestions = emptyList(),
                    activeTextField = null,
                    previewState = PreviewState.Loading
                )

                startPreview()
            }

            LoanFormStep.PREVIEW -> {}
        }
    }

    fun onBack() {
        val current = _state.value

        analytics.event(
            name = "create_loan_step_back",
            params = mapOf("from_step" to current.step.name)
        )

        if (current.step == LoanFormStep.PREVIEW) {
            previewJob?.cancel()
        }

        val previousStep = when (current.step) {
            LoanFormStep.PERSONAL -> LoanFormStep.PERSONAL
            LoanFormStep.CONTACTS -> LoanFormStep.PERSONAL
            LoanFormStep.WORK_AND_PARAMS -> LoanFormStep.CONTACTS
            LoanFormStep.PREVIEW -> LoanFormStep.WORK_AND_PARAMS
        }

        _state.value = current.copy(
            step = previousStep,
            suggestions = emptyList(),
            activeTextField = null,
            previewState = PreviewState.Initial
        )
    }

    fun updatePersonalState(personalState: PersonalState) {
        val contentState = _state.value

        val errors = PersonalValidator.validateForUi(
            state = personalState,
            loanType = contentState.loanType
        )

        _state.value = contentState
            .copy(
                personalState = personalState,
                errors = errors,
                previewState = PreviewState.Initial
            )
    }

    fun updateWorkState(workState: WorkState) {
        val contentState = _state.value

        val errors = WorkAndParamsValidator.validateForUi(
            workState = workState,
            paramsState = contentState.paramsState,
            loanType = contentState.loanType
        )

        _state.value = contentState
            .copy(
                workState = workState,
                errors = errors,
                previewState = PreviewState.Initial
            )
    }

    fun updateParamsState(paramsState: ParamsState) {
        val contentState = _state.value

        val errors = WorkAndParamsValidator.validateForUi(
            workState = contentState.workState,
            paramsState = paramsState,
            loanType = contentState.loanType
        )

        _state.value = contentState
            .copy(
                paramsState = paramsState,
                errors = errors,
                previewState = PreviewState.Initial
            )
    }

    fun updateContactsState(contactsState: ContactsState) {
        val errors = ContactsValidator.validateForUi(contactsState)

        _state.value = _state.value.copy(
            contactsState = contactsState,
            errors = errors,
            previewState = PreviewState.Initial
        )
    }

    fun onSaveClicked() {
        val stateValue = _state.value

        if (stateValue.step != LoanFormStep.PREVIEW)
            return

        if (stateValue.previewState !is PreviewState.Ready)
            return

        analytics.event(
            name = "loan_create_submitted",
            params = mapOf("loan_type" to stateValue.loanType.name)
        )

        val previewReady = stateValue.previewState

        viewModelScope.launch {
            val loan = getLoanByState(
                state = stateValue,
                preview = previewReady
            )

            if (!isEditing) {
                createLoanUseCase(loan)
            } else {
                updateLoanUseCase(loan)
            }

            _events.emit(LoanFormEvent.LoanSaved)
        }
    }

    private suspend fun getLoanByState(
        state: LoanFormScreenState,
        preview: PreviewState.Ready
    ): Loan {
        val personal = state.personalState
        val contacts = state.contactsState
        val work = state.workState
        val params = state.paramsState

        val passportIssuedDate = personal.passportIssuedDate
            ?: throw IllegalArgumentException()

        var consumerDetails: ConsumerDetails? = null
        var mortgageDetails: MortgageDetails? = null
        var autoDetails: AutoDetails? = null
        var leasingDetails: LeasingDetails? = null

        when (params) {
            is ParamsState.Consumer -> {
                val desiredAmount = preview.desiredAmountRub
                    ?: throw IllegalArgumentException()

                val term = params.term.toIntOrNull()
                    ?: throw IllegalArgumentException()

                consumerDetails = ConsumerDetails(
                    desiredAmount = desiredAmount,
                    term = term
                )
            }

            is ParamsState.Mortgage -> {
                val desiredAmount = preview.desiredAmountRub
                    ?: throw IllegalArgumentException()

                val term = params.term.toIntOrNull()
                    ?: throw IllegalArgumentException()

                mortgageDetails = MortgageDetails(
                    address = params.address,
                    desiredAmount = desiredAmount,
                    term = term
                )
            }

            is ParamsState.Auto -> {
                val desiredAmount = preview.desiredAmountRub
                    ?: throw IllegalArgumentException()

                val term = params.term.toIntOrNull()
                    ?: throw IllegalArgumentException()

                autoDetails = AutoDetails(
                    carBrand = params.carBrand,
                    desiredAmount = desiredAmount,
                    term = term
                )
            }

            is ParamsState.Leasing -> {
                val advancePercent = params.advancePercent.toIntOrNull()?.coerceIn(0, 100) ?: 0
                val desiredAmount = preview.desiredAmountRub
                    ?: throw IllegalArgumentException()

                val costRub = convertMoneyToRub(
                    money = params.cost,
                    roundingType = RoundingType.CEIL
                ) ?: run {
                    val denominator = 100 - advancePercent
                    if (denominator <= 0) {
                        if (desiredAmount == 0L) {
                            0L
                        } else {
                            throw IllegalArgumentException()
                        }
                    } else {
                        ((desiredAmount * 100) + denominator - 1) / denominator
                    }
                }

                val term = params.term.toIntOrNull()
                    ?: throw IllegalArgumentException()

                val objectType = LeasingObjectType.entries
                    .find { it.name == params.objectType }
                    ?: LeasingObjectType.OTHER

                leasingDetails = LeasingDetails(
                    objectType = objectType,
                    objectDescription = params.objectDescription,
                    cost = costRub,
                    advancePercent = advancePercent,
                    term = term
                )
            }

            ParamsState.Credit -> Unit
        }

        return Loan(
            id = draft.id,
            type = state.loanType,
            firstName = personal.firstName,
            lastName = personal.lastName,
            middleName = personal.middleName,
            passportSeriesNumber = personal.passportSeriesNumber,
            passportIssuedBy = personal.passportIssuedBy,
            passportIssuedDate = passportIssuedDate,
            passportDeptCode = personal.passportDeptCode,
            inn = personal.inn,
            snils = personal.snils,
            employeerInn = work.employerInn,
            address = contacts.address,
            email = contacts.email,
            phone = contacts.phone,
            postalCode = contacts.postalCode,
            organization = work.organization,
            income = preview.incomeRub,
            mortgageDetails = mortgageDetails,
            consumerDetails = consumerDetails,
            autoDetails = autoDetails,
            leasingDetails = leasingDetails
        )
    }

    private fun buildAllErrors(state: LoanFormScreenState): Map<TextFieldType, Int> {
        val personal = PersonalValidator.validateForUi(
            state = state.personalState,
            loanType = state.loanType
        )

        val contacts = ContactsValidator.validateForUi(state.contactsState)

        val workAndParams = WorkAndParamsValidator.validateForUi(
            workState = state.workState,
            paramsState = state.paramsState,
            loanType = state.loanType
        )

        return personal + contacts + workAndParams
    }

    private fun startPreview() {
        val current = _state.value

        if (current.step != LoanFormStep.PREVIEW)
            return

        if (current.previewState is PreviewState.Ready)
            return

        previewJob?.cancel()
        previewJob = viewModelScope.launch {
            var income: Long? = null
            var desiredAmount: Long? = null
            var costRub: Long? = null

            while (isActive) {
                val stateValue = _state.value

                if (stateValue.step != LoanFormStep.PREVIEW)
                    return@launch

                val needsDesiredAmount = stateValue.paramsState !is ParamsState.Credit

                if (income == null) {
                    income = convertMoneyToRub(
                        money = stateValue.workState.income,
                        roundingType = RoundingType.FLOOR
                    )
                }

                val needsCostRub = stateValue.paramsState is ParamsState.Leasing

                if (needsCostRub && costRub == null) {
                    val leasing = stateValue.paramsState
                    costRub = convertMoneyToRub(
                        money = leasing.cost,
                        roundingType = RoundingType.CEIL
                    )
                }

                if (needsDesiredAmount && desiredAmount == null) {
                    desiredAmount = convertDesiredAmountToRub(
                        paramsState = stateValue.paramsState
                    )
                }

                val isReady = income != null &&
                        (!needsDesiredAmount || desiredAmount != null)

                if (isReady) {
                    val incomeReady = income

                    _state.value = stateValue.copy(
                        previewState = PreviewState.Ready(
                            incomeRub = incomeReady,
                            desiredAmountRub = if (needsDesiredAmount) {
                                desiredAmount
                            } else {
                                null
                            },
                            costRub = if (needsCostRub) costRub else null
                        )
                    )

                    return@launch
                }

                delay(PREVIEW_RETRY_DELAY_MS)
            }
        }
    }

    private suspend fun convertDesiredAmountToRub(
        paramsState: ParamsState
    ): Long? {
        return when (paramsState) {
            is ParamsState.Consumer -> convertMoneyToRub(
                money = paramsState.desiredAmount,
                roundingType = RoundingType.CEIL
            )

            is ParamsState.Mortgage -> convertMoneyToRub(
                money = paramsState.desiredAmount,
                roundingType = RoundingType.CEIL
            )

            is ParamsState.Auto -> convertMoneyToRub(
                money = paramsState.desiredAmount,
                roundingType = RoundingType.CEIL
            )

            is ParamsState.Leasing -> {
                val costRub = convertMoneyToRub(
                    money = paramsState.cost,
                    roundingType = RoundingType.CEIL
                ) ?: return null

                val advancePercent = paramsState.advancePercent
                    .toIntOrNull()
                    ?.coerceIn(0, 100) ?: 0

                ((costRub * (100 - advancePercent)) + 99) / 100
            }

            ParamsState.Credit -> null
        }
    }

    private suspend fun convertMoneyToRub(
        money: MoneyInputState,
        roundingType: RoundingType
    ): Long? {
        val amount = parseStringToDouble(money.amount) ?: return null

        if (money.currencyType == CurrencyType.RUB) {
            return amount.applyRounding(roundingType)
                .toLong()
        }

        return when (
            val result = convertUseCase(
                from = money.currencyType,
                to = CurrencyType.RUB,
                value = amount,
                roundingType = roundingType
            )
        ) {
            is AppResult.Failure -> null
            is AppResult.Success -> result.data.toLong()
        }
    }

    private fun parseStringToDouble(text: String): Double? {
        if (text.isBlank())
            return null

        val normalized = text.replace(',', '.')
        return normalized.toDoubleOrNull()
    }

    fun suggestNames(
        type: TextFieldType,
        text: String
    ) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestFioUseCase(text)
                updateSuggestions(
                    result = result,
                    type = type
                )
            }
        )
    }

    fun suggestPassportsIssuedBy(text: String) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestPartyUseCase(text)
                updateSuggestions(
                    result = result,
                    type = TextFieldType.PASSPORT_ISSUED_BY
                )
            }
        )
    }

    fun suggestAddresses(text: String) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestAddressUseCase(text)
                updateSuggestions(
                    result = result,
                    type = TextFieldType.ADDRESS
                )
            }
        )
    }

    fun suggestObjectAddresses(text: String) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestAddressUseCase(text)
                updateSuggestions(
                    result = result,
                    type = TextFieldType.OBJECT_ADDRESS
                )
            }
        )
    }

    fun suggestEmails(text: String) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestEmailUseCase(text)
                updateSuggestions(
                    result = result,
                    type = TextFieldType.EMAIL
                )
            }
        )
    }

    fun suggestCarBrands(text: String) {
        callSuggestions(
            text = text,
            block = {
                val result = suggestCarBrandUseCase(text)
                updateSuggestions(
                    result = result,
                    type = TextFieldType.CAR_BRAND
                )
            }
        )
    }

    private fun callSuggestions(
        text: String,
        block: suspend () -> Unit
    ) {
        suggestJob?.cancel()

        if (text.length <= 2) {
            clearSuggestions()
            return
        }

        suggestJob = viewModelScope.launch {
            delay(SUGGEST_API_CALL_DELAY)
            block()
        }
    }

    private fun updateSuggestions(
        result: AppResult<List<Suggestion>>,
        type: TextFieldType
    ) {
        val stateValue = _state.value

        when (result) {
            is AppResult.Success -> {
                val suggestions = result.data.map {
                    it.value
                }
                _state.value = stateValue.copy(
                    suggestions = suggestions,
                    activeTextField = type
                )
            }

            is AppResult.Failure -> {
                clearSuggestions()
            }
        }
    }

    fun clearSuggestions() {
        val stateValue = _state.value
        _state.value = stateValue.copy(suggestions = emptyList())
    }

    override fun onCleared() {
        suggestJob?.cancel()
        previewJob?.cancel()
        super.onCleared()
    }

    private companion object {
        const val SUGGEST_API_CALL_DELAY = 100L
        const val PREVIEW_RETRY_DELAY_MS = 1500L
    }
}