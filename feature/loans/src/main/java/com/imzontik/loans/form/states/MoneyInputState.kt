package com.imzontik.loans.form.states

import com.imzontik.domain.models.enums.CurrencyType

data class MoneyInputState(
    val amount: String = "",
    val currencyType: CurrencyType = CurrencyType.RUB
)

