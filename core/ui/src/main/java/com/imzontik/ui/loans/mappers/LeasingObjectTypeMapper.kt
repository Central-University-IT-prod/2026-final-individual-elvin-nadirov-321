package com.imzontik.ui.loans.mappers

import com.imzontik.domain.models.enums.LeasingObjectType
import com.imzontik.ui.R
import com.imzontik.ui.loans.LeasingObjectItemUi

fun LeasingObjectType.toUi() = when (this) {
    LeasingObjectType.AUTO -> {
        LeasingObjectItemUi(
            nameResId = R.string.loan_leasing_object_type_auto
        )
    }

    LeasingObjectType.EQUIPMENT -> {
        LeasingObjectItemUi(
            nameResId = R.string.loan_leasing_object_type_equipment
        )
    }

    LeasingObjectType.REAL_ESTATE -> {
        LeasingObjectItemUi(
            nameResId = R.string.loan_leasing_object_type_real_estate
        )
    }

    LeasingObjectType.OTHER -> {
        LeasingObjectItemUi(
            nameResId = R.string.loan_leasing_object_type_other
        )
    }
}