package com.imzontik.loans_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.components.layout.DesignKitDivider
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.loans_details.ComparisonRow
import com.imzontik.loans_details.R

@Composable
fun ComparisonCard(
    title: String,
    rows: List<ComparisonRow>,
    modifier: Modifier = Modifier
) {
    val yourLoanLabel = stringResource(R.string.loan_details_comparison_your_loan)
    val averageLabel = stringResource(R.string.loan_details_comparison_average)

    DesignKitCard(
        modifier = modifier.fillMaxWidth(),
        borderColor = DesignKitTheme.color.outline
    ) {
        Text(
            text = title,
            style = DesignKitTheme.typography.titleMedium,
            color = DesignKitTheme.color.onSurface
        )

        DesignKitDivider(
            modifier = Modifier.padding(vertical = DesignKitTheme.space.dp8)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
        ) {
            Text(
                text = "",
                modifier = Modifier.weight(1f),
                style = DesignKitTheme.typography.bodyMedium,
                color = DesignKitTheme.color.onSurfaceVariant
            )
            Text(
                text = yourLoanLabel,
                modifier = Modifier.weight(1f),
                style = DesignKitTheme.typography.bodyMedium,
                color = DesignKitTheme.color.onSurfaceVariant,
                textAlign = TextAlign.End
            )
            Text(
                text = averageLabel,
                modifier = Modifier.weight(1f),
                style = DesignKitTheme.typography.bodyMedium,
                color = DesignKitTheme.color.onSurfaceVariant,
                textAlign = TextAlign.End
            )
        }

        rows.forEach { row ->
            DesignKitDivider(
                modifier = Modifier.padding(vertical = DesignKitTheme.space.dp8)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
            ) {
                Text(
                    text = stringResource(row.labelResId),
                    modifier = Modifier.weight(1f),
                    style = DesignKitTheme.typography.bodyMedium,
                    color = DesignKitTheme.color.onSurfaceVariant
                )
                Text(
                    text = row.yourValue,
                    modifier = Modifier.weight(1f),
                    style = DesignKitTheme.typography.bodyLarge,
                    color = DesignKitTheme.color.onSurface,
                    textAlign = TextAlign.End
                )
                Text(
                    text = row.averageValue,
                    modifier = Modifier.weight(1f),
                    style = DesignKitTheme.typography.bodyLarge,
                    color = DesignKitTheme.color.onSurface,
                    textAlign = TextAlign.End
                )
            }
        }
    }
}