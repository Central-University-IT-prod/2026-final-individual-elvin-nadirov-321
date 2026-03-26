package com.imzontik.loans.mappers

import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.drafts.AutoDetailsDraft
import com.imzontik.domain.models.loans.drafts.ConsumerDetailsDraft
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.models.loans.drafts.LeasingDetailsDraft
import com.imzontik.domain.models.loans.drafts.MortgageDetailsDraft
import com.imzontik.loans.form.states.ContactsState
import com.imzontik.loans.form.states.LoanFormScreenState
import com.imzontik.loans.form.states.MoneyInputState
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.PersonalState
import com.imzontik.loans.form.states.WorkState

fun MortgageDetailsDraft.toState() = ParamsState.Mortgage(
    address = address,
    desiredAmount = MoneyInputState(
        amount = desiredAmount,
        currencyType = CurrencyType.RUB
    ),
    term = term
)

fun AutoDetailsDraft.toState() = ParamsState.Auto(
    carBrand = carBrand,
    desiredAmount = MoneyInputState(
        amount = desiredAmount,
        currencyType = CurrencyType.RUB
    ),
    term = term
)

fun ConsumerDetailsDraft.toState() = ParamsState.Consumer(
    desiredAmount = MoneyInputState(
        amount = desiredAmount,
        currencyType = CurrencyType.RUB
    ),
    term = term
)

fun LeasingDetailsDraft.toState() = ParamsState.Leasing(
    objectType = objectType,
    objectDescription = objectDescription,
    cost = MoneyInputState(
        amount = cost,
        currencyType = CurrencyType.RUB
    ),
    advancePercent = advancePercent,
    term = term
)

fun LoanDraft.toState(): LoanFormScreenState {
    val personalState = PersonalState(
        firstName = firstName,
        lastName = lastName,
        middleName = middleName,
        passportSeriesNumber = passportSeriesNumber,
        passportIssuedBy = passportIssuedBy,
        passportIssuedDate = passportIssuedDate,
        passportDeptCode = passportDeptCode,
        inn = inn,
        snils = snils
    )

    val contactsState = ContactsState(
        address = address,
        email = email,
        phone = phone,
        postalCode = postalCode
    )

    val workState = WorkState(
        organization = organization,
        employerInn = employerInn,
        income = MoneyInputState(
            amount = income,
            currencyType = CurrencyType.RUB
        )
    )

    val paramsState = when (type) {
        LoanType.CREDIT -> ParamsState.Credit

        LoanType.CONSUMER -> consumerDetails?.toState()

        LoanType.MORTGAGE -> mortgageDetails?.toState()

        LoanType.AUTO -> autoDetails?.toState()

        LoanType.LEASING -> leasingDetails?.toState()
    }

    return LoanFormScreenState(
        loanType = type,
        personalState = personalState,
        contactsState = contactsState,
        workState = workState,
        paramsState = paramsState ?: ParamsState.forLoanType(type)
    )
}