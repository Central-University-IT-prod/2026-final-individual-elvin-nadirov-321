package com.imzontik.ui.loans

import androidx.compose.ui.graphics.vector.ImageVector
import com.imzontik.domain.models.enums.LoanType

data class LoanItemUi(
    val nameResId: Int,
    val descriptionResId: Int,
    val icon: ImageVector,
    val type: LoanType
)