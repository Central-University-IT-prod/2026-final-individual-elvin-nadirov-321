package com.imzontik.loans_details.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.components.layout.DesignKitDivider
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.loans_details.LoanDetailsRowItem

@Composable
fun LoanDetailsCard(
    title: String,
    rows: List<LoanDetailsRowItem>,
    modifier: Modifier = Modifier
) {
    DesignKitCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = DesignKitTheme.color.outline
    ) {
        Text(
            text = title,
            style = DesignKitTheme.typography.titleMedium,
            color = DesignKitTheme.color.onSurface
        )

        rows.forEach { row ->
            DesignKitDivider(
                modifier = Modifier.padding(vertical = DesignKitTheme.space.dp8)
            )

            LoanDetailsTableRow(item = row)
        }
    }
}
