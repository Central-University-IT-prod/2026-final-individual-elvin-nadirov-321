package com.imzontik.loans_details

import androidx.compose.ui.graphics.Color

data class LoanDetailsRowItem(
    val labelResId: Int,
    val value: String?,
    val valueColor: Color? = null
)