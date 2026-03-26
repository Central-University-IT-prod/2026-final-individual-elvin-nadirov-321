package com.imzontik.loans.form.ui.screens.preview.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.loans.R
import com.imzontik.loans.form.ui.screens.preview.PreviewRowItem

@Composable
fun PreviewTableRow(
    item: PreviewRowItem
) {
    val emptyValue = stringResource(R.string.loan_preview_empty_value)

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
            color = DesignKitTheme.color.onSurface,
            textAlign = TextAlign.End
        )
    }
}