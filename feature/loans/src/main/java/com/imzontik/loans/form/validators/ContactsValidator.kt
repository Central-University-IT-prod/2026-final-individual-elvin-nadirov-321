package com.imzontik.loans.form.validators

import android.util.Patterns
import com.imzontik.designkit.transformations.PhoneVisualTransformation
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.LoanFormConstants
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.states.ContactsState

object ContactsValidator {
    fun isValid(
        type: LoanType,
        state: ContactsState
    ): Boolean {
        val valid = isValidEmail(state.email) &&
                isValidPhoneNumber(state.phone)

        if (type == LoanType.CREDIT) {
            return valid && isValidPostalCode(state.postalCode)
        }

        return valid
    }

    fun validateForUi(state: ContactsState): Map<TextFieldType, Int> {
        val errors = mutableMapOf<TextFieldType, Int>()

        isValidEmailForUi(state.email)?.let {
            errors[TextFieldType.EMAIL] = it
        }
        isValidPhoneNumberForUi(state.phone)?.let {
            errors[TextFieldType.PHONE_NUMBER] = it
        }
        isValidPostalCodeForUi(state.postalCode)?.let {
            errors[TextFieldType.POSTAL_CODE] = it
        }

        return errors
    }

    fun isValidEmailForUi(text: String): Int? =
        if (text.isEmpty() || isValidEmail(text)) {
            null
        } else {
            R.string.loan_contacts_email_error
        }

    fun isValidPhoneNumberForUi(text: String): Int? =
        if (text.isEmpty() || isValidPhoneNumber(text)) {
            null
        } else {
            R.string.loan_contacts_phone_error
        }

    fun isValidPostalCodeForUi(text: String?): Int? {
        if (text == null) return null

        return if (text.isEmpty() || isValidPostalCode(text)) {
            null
        } else {
            R.string.loan_contacts_postal_code_error
        }
    }

    fun isValidEmail(text: String): Boolean {
        val value = text.trim()

        return value.isNotEmpty() &&
                Patterns.EMAIL_ADDRESS.matcher(value).matches()
    }

    fun isValidPhoneNumber(text: String): Boolean =
        text.length == PhoneVisualTransformation.PHONE_LENGTH

    fun isValidPostalCode(text: String?): Boolean =
        text?.let {
            it.isNotEmpty() && it.length == LoanFormConstants.POSTAL_CODE_LENGTH
        } ?: false
}