package com.imzontik.data.parsers

object LoanCsvConstants {
    const val ID = "id"
    const val TYPE = "type"

    const val FIRST_NAME = "first_name"
    const val LAST_NAME = "last_name"
    const val MIDDLE_NAME = "middle_name"

    const val PASSPORT_SERIES_NUMBER = "passport_series_number"
    const val PASSPORT_ISSUED_BY = "passport_issued_by"
    const val PASSPORT_ISSUED_DATE = "passport_issued_date"
    const val PASSPORT_DEPT_CODE = "passport_dept_code"

    const val INN = "inn"
    const val SNILS = "snils"

    const val ADDRESS = "address"
    const val EMAIL = "email"
    const val PHONE = "phone"
    const val POSTAL_CODE = "postal_code"

    const val ORGANIZATION = "organization"
    const val EMPLOYEER_INN = "employeer_inn"
    const val INCOME = "income"

    object Mortgage {
        const val TYPE_NAME = "MORTGAGE"
        const val ADDRESS = "object_address"
        const val DESIRED_AMOUNT = "desired_amount"
        const val TERM = "term"
    }

    object Consumer {
        const val TYPE_NAME = "CONSUMER"
        const val DESIRED_AMOUNT = "desired_amount"
        const val TERM = "term"
    }

    object Auto {
        const val TYPE_NAME = "AUTO"
        const val CAR_BRAND = "car_brand"
        const val DESIRED_AMOUNT = "desired_amount"
        const val TERM = "term"
    }

    object Leasing {
        const val TYPE_NAME = "LEASING"
        const val OBJECT_TYPE = "object_type"
        const val OBJECT_DESCRIPTION = "object_description"
        const val COST = "cost"
        const val ADVANCE_PERCENT = "advance_percent"
        const val TERM = "term"
    }
}