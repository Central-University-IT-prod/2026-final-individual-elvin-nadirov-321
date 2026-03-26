package com.imzontik.loans_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.loans_details.LoanDetailsRowItem
import com.imzontik.loans_details.R

@Composable
fun LoanDetailsTableRow(
    item: LoanDetailsRowItem
) {
    val emptyValue = stringResource(R.string.loan_details_empty_value)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Text(
            text = stringResource(item.labelResId),
            modifier = Modifier.weight(1f),
            style = DesignKitTheme.typography.bodyMedium,
            color = DesignKitTheme.color.onSurfaceVariant
        )

        Text(
            text = item.value.takeUnless {
                it.isNullOrBlank()
            } ?: emptyValue,
            modifier = Modifier.weight(1f),
            style = DesignKitTheme.typography.bodyLarge,
            color = item.valueColor ?: DesignKitTheme.color.onSurface,
            textAlign = TextAlign.End
        )
    }
}
