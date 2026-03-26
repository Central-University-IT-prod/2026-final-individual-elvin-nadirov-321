package com.imzontik.loans.form.validators

import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.WorkState
import java.math.BigDecimal

// Было сгенерировано с помощью AI
object WorkAndParamsValidator {
    private const val TEXT_MAX_LENGTH = 100
    private val MIN_MONEY = BigDecimal("1")
    private val MAX_MONEY = BigDecimal("100000000")
    private const val MIN_TERM = 1L
    private const val MAX_TERM = 360L

    fun isValidForNext(
        workState: WorkState,
        paramsState: ParamsState,
        loanType: LoanType
    ): Boolean {
        val isWorkValid = isValidOrganization(workState.organization) &&
                isValidEmployerInn(workState.employerInn) &&
                isValidMoneyAmount(workState.income.amount)

        if (!isWorkValid) return false

        return when (loanType) {
            LoanType.CREDIT -> true

            LoanType.CONSUMER -> {
                (paramsState as? ParamsState.Consumer)?.let {
                    isValidMoneyAmount(it.desiredAmount.amount) &&
                            isValidTerm(it.term)
                } ?: false
            }

            LoanType.MORTGAGE -> {
                (paramsState as? ParamsState.Mortgage)?.let {
                    isValidMoneyAmount(it.desiredAmount.amount) &&
                            isValidTerm(it.term)
                } ?: false
            }

            LoanType.AUTO -> {
                (paramsState as? ParamsState.Auto)?.let {
                    isValidMoneyAmount(it.desiredAmount.amount) &&
                            isValidTerm(it.term)
                } ?: false
            }

            LoanType.LEASING -> {
                (paramsState as? ParamsState.Leasing)?.let {
                    isValidObjectType(it.objectType) &&
                            isValidObjectDescription(it.objectDescription) &&
                            isValidMoneyAmount(it.cost.amount) &&
                            isValidAdvancePercent(it.advancePercent) &&
                            isValidTerm(it.term)
                } ?: false
            }
        }
    }

    fun validateForUi(
        workState: WorkState,
        paramsState: ParamsState,
        loanType: LoanType
    ): Map<TextFieldType, Int> {
        val errors = mutableMapOf<TextFieldType, Int>()

        isValidOrganizationForUi(workState.organization)?.let {
            errors[TextFieldType.ORGANIZATION] = it
        }
        isValidEmployerInnForUi(workState.employerInn)?.let {
            errors[TextFieldType.EMPLOYER_INN] = it
        }
        isValidIncomeForUi(workState.income.amount)?.let {
            errors[TextFieldType.INCOME] = it
        }

        when (loanType) {
            LoanType.CREDIT -> Unit
            LoanType.CONSUMER -> {
                val state = paramsState as? ParamsState.Consumer ?: return errors
                isValidDesiredAmountForUi(state.desiredAmount.amount)?.let {
                    errors[TextFieldType.DESIRED_AMOUNT] = it
                }
                isValidTermForUi(state.term)?.let {
                    errors[TextFieldType.TERM] = it
                }
            }

            LoanType.MORTGAGE -> {
                val state = paramsState as? ParamsState.Mortgage ?: return errors
                isValidDesiredAmountForUi(state.desiredAmount.amount)?.let {
                    errors[TextFieldType.DESIRED_AMOUNT] = it
                }
                isValidTermForUi(state.term)?.let {
                    errors[TextFieldType.TERM] = it
                }
            }

            LoanType.AUTO -> {
                val state = paramsState as? ParamsState.Auto ?: return errors
                isValidDesiredAmountForUi(state.desiredAmount.amount)?.let {
                    errors[TextFieldType.DESIRED_AMOUNT] = it
                }
                isValidTermForUi(state.term)?.let {
                    errors[TextFieldType.TERM] = it
                }
            }

            LoanType.LEASING -> {
                val state = paramsState as? ParamsState.Leasing ?: return errors
                isValidObjectDescriptionForUi(state.objectDescription)?.let {
                    errors[TextFieldType.OBJECT_DESCRIPTION] = it
                }
                isValidCostForUi(state.cost.amount)?.let {
                    errors[TextFieldType.COST] = it
                }
                isValidAdvancePercentForUi(state.advancePercent)?.let {
                    errors[TextFieldType.ADVANCE_PERCENT] = it
                }
                isValidTermForUi(state.term)?.let {
                    errors[TextFieldType.TERM] = it
                }
            }
        }

        return errors
    }

    fun isValidOrganizationForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (text.length > TEXT_MAX_LENGTH) {
            R.string.loan_work_and_params_organization_max_length_error
        } else {
            null
        }
    }

    fun isValidEmployerInnForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidEmployerInn(text)) {
            null
        } else {
            R.string.loan_work_and_params_employeer_inn_error
        }
    }

    fun isValidIncomeForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidMoneyAmount(text)) {
            null
        } else {
            R.string.loan_work_and_params_income_range_error
        }
    }

    fun isValidDesiredAmountForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidMoneyAmount(text)) {
            null
        } else {
            R.string.loan_work_and_params_desired_amount_range_error
        }
    }

    fun isValidTermForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidTerm(text)) {
            null
        } else {
            R.string.loan_work_and_params_term_range_error
        }
    }

    fun isValidOrganization(text: String): Boolean =
        text.isNotEmpty() && text.length <= TEXT_MAX_LENGTH

    fun isValidEmployerInn(text: String): Boolean =
        text.length == LoanFormConstants.EMPLOYER_INN_LENGTH

    fun isValidMoneyAmount(text: String): Boolean {
        val value = parseMoneyAmount(text) ?: return false
        return value in MIN_MONEY..MAX_MONEY
    }

    fun isValidTerm(text: String): Boolean {
        val value = text.toLongOrNull() ?: return false
        return value in MIN_TERM..MAX_TERM
    }

    private const val MAX_OBJECT_DESCRIPTION_LENGTH = 200

    fun isValidObjectType(text: String): Boolean =
        text.isNotBlank() && LeasingObjectType.entries.any { it.name == text }

    fun isValidObjectDescription(text: String): Boolean =
        text.length <= MAX_OBJECT_DESCRIPTION_LENGTH

    fun isValidAdvancePercent(text: String): Boolean {
        val value = text.toIntOrNull() ?: return false
        return value in 0..100
    }

    fun isValidObjectDescriptionForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (text.length > MAX_OBJECT_DESCRIPTION_LENGTH) {
            R.string.loan_work_and_params_object_description_max_length_error
        } else {
            null
        }
    }

    fun isValidCostForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidMoneyAmount(text)) {
            null
        } else {
            R.string.loan_work_and_params_cost_range_error
        }
    }

    fun isValidAdvancePercentForUi(text: String): Int? {
        if (text.isEmpty()) return null

        return if (isValidAdvancePercent(text)) {
            null
        } else {
            R.string.loan_work_and_params_advance_percent_error
        }
    }

    private fun parseMoneyAmount(text: String): BigDecimal? {
        if (text.isBlank()) return null

        val normalized = buildString {
            if (text.startsWith(',')) {
                append('0')
            }
            append(text)
        }

        val value = normalized.replace(',', '.')
        return value.toBigDecimalOrNull()
    }
}

