package com.imzontik.designkit.transformations

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class SnilsVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text.filter {
            it.isDigit()
        }.take(SNILS_LENGTH)

        val formatted = format(digits)

        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                var digitCount = 0

                for (i in formatted.indices) {
                    if (formatted[i].isDigit()) {
                        digitCount++

                        if (digitCount == offset) {
                            return i + 1
                        }
                    }
                }

                return formatted.length
            }

            override fun transformedToOriginal(offset: Int): Int {
                var digitCount = 0

                for (i in 0 until offset.coerceIn(0, formatted.length)) {
                    if (formatted[i].isDigit()) {
                        digitCount++
                    }
                }

                return digitCount
            }
        }

        return TransformedText(
            AnnotatedString(formatted),
            offsetMapping
        )
    }

    private fun format(digits: String): String  {
        val stringBuilder = StringBuilder()

        for ((index, char) in digits.withIndex()) {
            stringBuilder.append(char)

            when (index) {
                2 -> {
                    if (digits.length > 3) {
                        stringBuilder.append('-')
                    }
                }

                5 -> {
                    if (digits.length > 6) {
                        stringBuilder.append('-')
                    }
                }

                8 -> {
                    if (digits.length > 9) {
                        stringBuilder.append(' ')
                    }
                }
            }
        }

        return stringBuilder.toString()
    }

    companion object {
        const val SNILS_LENGTH = 11
    }
}