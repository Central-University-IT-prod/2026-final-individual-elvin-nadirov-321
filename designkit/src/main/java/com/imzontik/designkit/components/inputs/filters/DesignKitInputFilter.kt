package com.imzontik.designkit.components.inputs.filters

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

sealed interface DesignKitInputFilter {
    data object None : DesignKitInputFilter

    data object NoWhitespace : DesignKitInputFilter

    data class DigitsOnly(
        val maxDigits: Int? = null
    ) : DesignKitInputFilter

    data class DecimalComma(
        val maxFractionDigits: Int = 2
    ) : DesignKitInputFilter
}

internal fun applyDesignKitInputFilter(
    text: String,
    inputFilter: DesignKitInputFilter,
): String {
    return when (inputFilter) {
        DesignKitInputFilter.None -> {
            text
        }

        DesignKitInputFilter.NoWhitespace -> {
            text.filterNot {
                it.isWhitespace()
            }
        }

        is DesignKitInputFilter.DigitsOnly -> {
            val rawDigits = text.filter {
                it.isDigit()
            }

            inputFilter.maxDigits?.let {
                rawDigits.take(it)
            } ?: rawDigits
        }

        is DesignKitInputFilter.DecimalComma -> {
            val result = StringBuilder()
            var hasComma = false
            var fractionDigitsCount = 0

            text.forEach { char ->
                when {
                    char.isDigit() -> {
                        if (!hasComma) {
                            result.append(char)
                        } else if (fractionDigitsCount < inputFilter.maxFractionDigits) {
                            result.append(char)
                            fractionDigitsCount++
                        }
                    }

                    char == ',' && !hasComma -> {
                        result.append(char)
                        hasComma = true
                    }
                }
            }

            result.toString()
        }
    }
}

internal fun applyDesignKitInputFilter(
    newValue: TextFieldValue,
    inputFilter: DesignKitInputFilter,
): TextFieldValue {
    val raw = newValue.text

    val oldCursor = newValue.selection.end
        .coerceIn(0, raw.length)

    val cleaned = applyDesignKitInputFilter(
        text = raw,
        inputFilter = inputFilter
    )

    if (cleaned == raw) {
        val safeCursor = oldCursor
            .coerceIn(0, cleaned.length)

        return if (safeCursor == oldCursor) {
            newValue
        } else {
            newValue.copy(selection = TextRange(safeCursor))
        }
    }

    val cleanedBeforeCursor = applyDesignKitInputFilter(
        text = raw.take(oldCursor),
        inputFilter = inputFilter
    )

    val newCursor = cleanedBeforeCursor.length
        .coerceIn(0, cleaned.length)

    return TextFieldValue(
        text = cleaned,
        selection = TextRange(newCursor),
        composition = null
    )
}

