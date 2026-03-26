package com.imzontik.loans.form.states

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.form.LoanFormStep
import com.imzontik.loans.form.TextFieldType

data class LoanFormScreenState(
    val loanType: LoanType,
    val step: LoanFormStep = LoanFormStep.PERSONAL,
    val activeTextField: TextFieldType? = null,
    val personalState: PersonalState = PersonalState(),
    val contactsState: ContactsState = ContactsState(),
    val workState: WorkState = WorkState(),
    val paramsState: ParamsState = ParamsState.forLoanType(loanType),
    val suggestions: List<String> = emptyList(),
    val errors: Map<TextFieldType, Int> = mapOf(),
    val previewState: PreviewState = PreviewState.Initial
)
