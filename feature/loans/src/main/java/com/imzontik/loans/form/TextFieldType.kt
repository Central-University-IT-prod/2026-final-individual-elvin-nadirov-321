package com.imzontik.loans.form

enum class TextFieldType {
    FIRST_NAME, LAST_NAME, MIDDLE_NAME, FIO, ORGANIZATION, EMPLOYER_INN, INCOME,
    DESIRED_AMOUNT, TERM, PASSPORT_SERIES_NUMBER, PASSPORT_DEPT_CODE, PASSPORT_ISSUED_BY, INN,
    SNILS, ADDRESS, EMAIL, PHONE_NUMBER, POSTAL_CODE, CAR_BRAND, OBJECT_ADDRESS,
    OBJECT_TYPE, OBJECT_DESCRIPTION, COST, ADVANCE_PERCENT
}

fun TextFieldType.showSuggestions(
    active: TextFieldType?,
    suggestions: List<String>
): List<String> {
    if (active == this) return suggestions
    return emptyList()
}