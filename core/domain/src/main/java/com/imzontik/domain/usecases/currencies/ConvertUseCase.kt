package com.imzontik.domain.usecases.currencies

import com.imzontik.domain.models.Currency
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.models.enums.RoundingType
import com.imzontik.domain.models.enums.applyRounding
import com.imzontik.domain.repositories.CurrencyRepository
import com.imzontik.domain.result.AppResult

/**
Почему выкидываем IllegalArgumentException()?
API нам гарантированно должен вернуть данные валюты и если
он не возвращает эти валюты - значит мы неправильно спроектировали наше приложение
**/
class ConvertUseCase(
    private val repository: CurrencyRepository
) {
    suspend operator fun invoke(
        from: CurrencyType,
        to: CurrencyType,
        value: Double,
        roundingType: RoundingType = RoundingType.NONE,
        currencies: List<Currency>? = null
    ): AppResult<Double> {
        val currencies: List<Currency> = currencies
            ?: when (val result = repository.getCurrencies()) {
                is AppResult.Failure -> return result
                is AppResult.Success -> result.data
            }

        val fromCurrency = currencies.firstOrNull { it.type == from }
            ?: throw IllegalArgumentException()

        val toCurrency = currencies.firstOrNull { it.type == to }
            ?: throw IllegalArgumentException()

        return AppResult.Success(
            calculate(
                fromCurrency,
                toCurrency,
                value
            ).applyRounding(roundingType)
        )
    }

    private fun calculate(
        from: Currency,
        to: Currency,
        value: Double
    ): Double {
        return value * (to.value / from.value)
    }
}