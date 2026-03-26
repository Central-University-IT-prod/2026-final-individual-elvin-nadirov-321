package com.imzontik.domain.usecases.currencies

import com.imzontik.domain.repositories.CurrencyRepository

class GetCurrenciesUseCase(
    private val repository: CurrencyRepository
) {
    suspend operator fun invoke() = repository.getCurrencies()
}