package com.imzontik.loans.form.validators

import com.imzontik.designkit.transformations.DepartmentCodeVisualTransformation
import com.imzontik.designkit.transformations.PassportVisualTransformation
import com.imzontik.designkit.transformations.SnilsVisualTransformation
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.states.PersonalState
import java.time.LocalDate

object PersonalValidator {
    private const val NAME_MAX_LENGTH = 100
    private const val FIO_MIN_WORDS = 3

    fun isValidForNext(state: PersonalState, loanType: LoanType): Boolean {
        val isNameValid = if (loanType == LoanType.AUTO) {
            isValidFirstName(state.firstName) &&
                    isValidLastName(state.lastName) &&
                    isValidMiddleName(state.middleName)
        } else {
            isValidFio(buildFio(state))
        }

        return isNameValid &&
                isValidPassportSeriesNumber(state.passportSeriesNumber) &&
                isValidPassportIssuedBy(state.passportIssuedBy) &&
                isValidPassportIssuedDate(state.passportIssuedDate) &&
                isValidPassportDeptCode(state.passportDeptCode) &&
                isValidInn(state.inn) &&
                isValidSnils(state.snils)
    }

    fun validateForUi(
        state: PersonalState,
        loanType: LoanType
    ): Map<TextFieldType, Int> {
        val errors = mutableMapOf<TextFieldType, Int>()

        if (loanType == LoanType.AUTO) {
            isValidFirstNameForUi(state.firstName)?.let {
                errors[TextFieldType.FIRST_NAME] = it
            }
            isValidLastNameForUi(state.lastName)?.let {
                errors[TextFieldType.LAST_NAME] = it
            }
            isValidMiddleNameForUi(state.middleName)?.let {
                errors[TextFieldType.MIDDLE_NAME] = it
            }
        } else {
            isValidFioForUi(buildFio(state))?.let {
                errors[TextFieldType.FIO] = it
            }
        }

        isValidPassportSeriesNumberForUi(state.passportSeriesNumber)?.let {
            errors[TextFieldType.PASSPORT_SERIES_NUMBER] = it
        }
        isValidPassportDeptCodeForUi(state.passportDeptCode)?.let {
            errors[TextFieldType.PASSPORT_DEPT_CODE] = it
        }
        isValidInnForUi(state.inn)?.let {
            errors[TextFieldType.INN] = it
        }
        isValidSnilsForUi(state.snils)?.let {
            errors[TextFieldType.SNILS] = it
        }

        return errors
    }

    private fun buildFio(state: PersonalState): String {
        return listOf(
            state.lastName,
            state.firstName,
            state.middleName
        ).filter {
            it.isNotBlank()
        }.joinToString(" ")
    }

    fun isValidFioForUi(text: String): Int? {
        val value = text.trim()
        if (value.isEmpty()) return null
        if (value.length > NAME_MAX_LENGTH) {
            return R.string.loan_personal_fio_max_length_error
        }

        val wordsCount = value.split(" ").count {
            it.isNotBlank()
        }
        return if (wordsCount < FIO_MIN_WORDS) {
            R.string.loan_personal_fio_min_words_error
        } else {
            null
        }
    }

    fun isValidFirstNameForUi(text: String): Int? =
        maxLengthError(
            text = text,
            errorResId = R.string.loan_personal_first_name_max_length_error
        )

    fun isValidLastNameForUi(text: String): Int? =
        maxLengthError(
            text = text,
            errorResId = R.string.loan_personal_last_name_max_length_error
        )

    fun isValidMiddleNameForUi(text: String): Int? =
        maxLengthError(
            text = text,
            errorResId = R.string.loan_personal_middle_name_max_length_error
        )

    private fun maxLengthError(text: String, errorResId: Int): Int? {
        if (text.isEmpty()) return null
        return if (text.length > NAME_MAX_LENGTH) {
            errorResId
        } else {
            null
        }
    }

    fun isValidPassportSeriesNumberForUi(text: String): Int? =
        if (text.isEmpty() || isValidPassportSeriesNumber(text)) {
            null
        } else {
            R.string.loan_personal_passport_series_number_error
        }

    fun isValidPassportDeptCodeForUi(text: String): Int? =
        if (text.isEmpty() || isValidPassportDeptCode(text)) {
            null
        } else {
            R.string.loan_personal_passport_dept_code_error
        }

    fun isValidInnForUi(text: String): Int? =
        if (text.isEmpty() || isValidInn(text)) {
            null
        } else {
            R.string.loan_personal_inn_error
        }

    fun isValidSnilsForUi(text: String): Int? =
        if (text.isEmpty() || isValidSnils(text)) {
            null
        } else {
            R.string.loan_personal_snils_error
        }

    fun isValidFirstName(text: String): Boolean =
        text.isNotEmpty() && text.length <= NAME_MAX_LENGTH

    fun isValidLastName(text: String): Boolean =
        text.isNotEmpty() && text.length <= NAME_MAX_LENGTH

    fun isValidMiddleName(text: String): Boolean =
        text.isNotEmpty() && text.length <= NAME_MAX_LENGTH

    fun isValidFio(text: String): Boolean {
        val value = text.trim()
        if (value.isEmpty()) return false
        if (value.length > NAME_MAX_LENGTH) return false

        val wordsCount = value.split(" ").count {
            it.isNotBlank()
        }
        return wordsCount >= FIO_MIN_WORDS
    }

    fun isValidPassportSeriesNumber(text: String): Boolean =
        text.length == PassportVisualTransformation.PASSPORT_LENGTH

    fun isValidPassportIssuedBy(text: String): Boolean =
        text.isNotEmpty()

    fun isValidPassportIssuedDate(date: LocalDate?): Boolean =
        date != null

    fun isValidPassportDeptCode(text: String): Boolean =
        text.length == DepartmentCodeVisualTransformation.DEPARTMENT_CODE_LENGTH

    fun isValidInn(text: String): Boolean =
        text.length == LoanFormConstants.INN_LENGTH

    fun isValidSnils(text: String): Boolean =
        text.length == SnilsVisualTransformation.SNILS_LENGTH
}