package com.imzontik.designkit.transformations

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation

class DepartmentCodeVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val digits = text.text.filter {
            it.isDigit()
        }.take(DEPARTMENT_CODE_LENGTH)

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

    private fun format(digits: String): String {
        val stringBuilder = StringBuilder()

        for ((index, char) in digits.withIndex()) {
            stringBuilder.append(char)

            if (index == 2 && digits.length > 3) {
                stringBuilder.append('-')
            }
        }

        return stringBuilder.toString()
    }

    companion object {
        const val DEPARTMENT_CODE_LENGTH = 6
    }
}