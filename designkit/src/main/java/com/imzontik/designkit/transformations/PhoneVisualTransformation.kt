package com.imzontik.designkit.transformations

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class PhoneVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text.filter {
            it.isDigit()
        }.take(PHONE_LENGTH)

        val formatted = format(digits)

        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                if (offset <= 0) return PREFIX_LENGTH
                var digitCount = 0

                for (i in formatted.indices) {
                    if (formatted[i].isDigit()) {
                        if (i < PREFIX_LENGTH) {
                            continue
                        }

                        digitCount++

                        if (digitCount == offset) {
                            return i + 1
                        }
                    }
                }

                return formatted.length
            }

            override fun transformedToOriginal(offset: Int): Int {
                if (offset <= PREFIX_LENGTH) return 0
                var digitCount = 0

                for (i in 0 until offset.coerceIn(0, formatted.length)) {
                    if (formatted[i].isDigit()) {
                        digitCount++
                    }
                }

                /*
                formatted содержит "+7 " (там есть цифра '7'), поэтому digitCount включает её.
                Вычитаем 1, чтобы получить количество пользовательских цифр,
                и клампим в 0..digits.length, иначе Compose может получить
                original offset вне диапазона и упасть
                 */
                val userDigits = (digitCount - 1).coerceAtLeast(0)
                return userDigits.coerceAtMost(digits.length)
            }
        }

        return TransformedText(
            AnnotatedString(formatted),
            offsetMapping
        )
    }

    private fun format(digits: String): String {
        val stringBuilder = StringBuilder()
        stringBuilder.append("+7 ")

        for ((index, char) in digits.withIndex()) {
            stringBuilder.append(char)

            when (index) {
                2 -> {
                    if (digits.length > 3) {
                        stringBuilder.append(" ")
                    }
                }

                5 -> {
                    if (digits.length > 6) {
                        stringBuilder.append(" ")
                    }
                }

                7 -> {
                    if (digits.length > 8) {
                        stringBuilder.append(" ")
                    }
                }
            }
        }

        return stringBuilder.toString()
    }

    companion object {
        private const val PREFIX_LENGTH = 3
        const val PHONE_LENGTH = 10
    }
}