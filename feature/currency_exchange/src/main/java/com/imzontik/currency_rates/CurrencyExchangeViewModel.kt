package com.imzontik.currency_rates

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.result.AppResult
import com.imzontik.domain.usecases.currencies.ConvertUseCase
import com.imzontik.domain.usecases.currencies.GetCurrenciesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

class CurrencyExchangeViewModel(
    private val getCurrenciesUseCase: GetCurrenciesUseCase,
    private val convertUseCase: ConvertUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<CurrencyExchangeScreenState>(CurrencyExchangeScreenState.Loading)
    val state: StateFlow<CurrencyExchangeScreenState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = CurrencyExchangeScreenState.Loading

            when (val result = getCurrenciesUseCase()) {
                is AppResult.Failure -> {
                    _state.value = CurrencyExchangeScreenState.Error
                }

                is AppResult.Success -> {
                    _state.value = CurrencyExchangeScreenState.Content(
                        currencies = result.data
                    )
                }
            }
        }
    }

    fun refresh() {
        if (_state.value !is CurrencyExchangeScreenState.Content)
            return

        val content = _state.value as CurrencyExchangeScreenState.Content

        viewModelScope.launch {
            _state.value = content.copy(isRefreshing = true)

            when (val result = getCurrenciesUseCase()) {
                is AppResult.Failure -> {
                    _state.value = content.copy(isRefreshing = false)
                }

                is AppResult.Success -> {
                    _state.value = content.copy(
                        currencies = result.data,
                        isRefreshing = false
                    )
                }
            }
        }
    }

    fun onValueChange(value: String) {
        if (_state.value !is CurrencyExchangeScreenState.Content)
            return

        val content = _state.value as CurrencyExchangeScreenState.Content

        _state.value = content.copy(
            value = value,
            result = emptyList()
        )
    }

    fun onCurrencyTypeChange(type: CurrencyType) {
        if (_state.value !is CurrencyExchangeScreenState.Content)
            return

        val content = _state.value as CurrencyExchangeScreenState.Content
        if (content.currencyType == type)
            return

        _state.value = content.copy(
            currencyType = type,
            result = emptyList()
        )
    }

    fun onConvertButtonClicked() {
        if (_state.value !is CurrencyExchangeScreenState.Content)
            return

        val content = _state.value as CurrencyExchangeScreenState.Content
        if (content.isConverting || content.isRefreshing)
            return

        viewModelScope.launch {
            _state.value = content.copy(isConverting = true, result = emptyList())

            val amount = parseAmount(content.value)
            if (amount == null) {
                _state.value = content.copy(isConverting = false, result = emptyList())
                return@launch
            }

            val rows = CurrencyType.entries
                .filter {
                    it != content.currencyType
                }
                .mapNotNull { to ->
                    val converted = runCatching {
                        convertUseCase(
                            from = content.currencyType,
                            to = to,
                            value = amount,
                            currencies = content.currencies
                        )
                    }.getOrNull()

                    when (converted) {
                        is AppResult.Success -> ConversionRow(
                            currencyType = to,
                            value = String.format(Locale.getDefault(), "%.2f", converted.data)
                        )

                        else -> null
                    }
                }

            _state.value = content.copy(isConverting = false, result = rows)
        }
    }

    private fun parseAmount(text: String): Double? {
        val normalized = text.trim().replace(',', '.')
        if (normalized.isBlank()) return null

        return normalized.toDoubleOrNull()
    }
}