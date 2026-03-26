package com.imzontik.my_loans.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.buttons.DesignKitOutlineButton
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.extensions.fullName
import com.imzontik.my_loans.R
import com.imzontik.ui.loans.mappers.toUi
import java.time.format.DateTimeFormatter

private val DefaultDateFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd.MM.yyyy")

@Composable
fun LoanItem(
    loan: Loan,
    onDeleteClicked: (Loan) -> Unit,
    onDetailsClicked: (Loan) -> Unit,
    onLoanExport: (FileType, Uri) -> Unit,
    onCreateSimilarClicked: (Loan) -> Unit,
    onEditClicked: (Loan) -> Unit,
    isButtonsEnabled: Boolean = false
) {
    val loanUi = loan.type.toUi()
    val dateText = loan.createdAt.format(DefaultDateFormatter)

    val createCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        uri?.let { onLoanExport(FileType.CSV, it) }
    }

    val createJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        uri?.let { onLoanExport(FileType.JSON, it) }
    }

    DesignKitCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = DesignKitTheme.color.surfaceVariant,
        borderColor = DesignKitTheme.color.outline
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(loanUi.nameResId),
                    style = DesignKitTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(DesignKitTheme.space.dp4))

                Text(
                    text = loan.fullName(),
                    style = DesignKitTheme.typography.bodyLarge,
                    color = DesignKitTheme.color.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(DesignKitTheme.space.dp12))

            Box(
                modifier = Modifier.size(40.dp)
                    .clip(CircleShape)
                    .background(DesignKitTheme.color.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = loanUi.icon,
                    contentDescription = null,
                    modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                )
            }
        }

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))

        Text(
            text = stringResource(R.string.my_loans_date_format, dateText),
            style = DesignKitTheme.typography.bodyMedium,
            color = DesignKitTheme.color.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp8)
        ) {
            DesignKitOutlineButton(
                onClick = { createCsvLauncher.launch("loan_${loan.id}.csv") },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                ),
                enabled = isButtonsEnabled
            ) {
                Text(
                    text = stringResource(R.string.my_loans_export_csv),
                    style = DesignKitTheme.typography.labelMedium
                )
            }

            DesignKitOutlineButton(
                onClick = { createJsonLauncher.launch("loan_${loan.id}.json") },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                ),
                enabled = isButtonsEnabled
            ) {
                Text(
                    text = stringResource(R.string.my_loans_export_json),
                    style = DesignKitTheme.typography.labelMedium
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp8),
        ) {
            DesignKitButton(
                onClick = {
                    onDetailsClicked(loan)
                },
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                )
            ) {
                Text(
                    text = stringResource(R.string.my_loans_details_action),
                    style = DesignKitTheme.typography.labelMedium
                )
            }

            DesignKitOutlineButton(
                onClick = {
                    onEditClicked(loan)
                },
                modifier = Modifier.weight(0.3f),
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                ),
                enabled = isButtonsEnabled
            ) {
                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = null,
                    modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                )
            }

            DesignKitOutlineButton(
                onClick = {
                    onCreateSimilarClicked(loan)
                },
                modifier = Modifier.weight(0.3f),
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                ),
                enabled = isButtonsEnabled
            ) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = null,
                    modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                )
            }

            DesignKitOutlineButton(
                onClick = {
                    onDeleteClicked(loan)
                },
                modifier = Modifier.weight(0.3f),
                borderColor = DesignKitTheme.color.error,
                contentColor = DesignKitTheme.color.error,
                contentPadding = PaddingValues(
                    horizontal = DesignKitTheme.space.dp8,
                    vertical = DesignKitTheme.space.dp4
                ),
                enabled = isButtonsEnabled
            ) {
                Icon(
                    imageVector = Icons.Outlined.DeleteOutline,
                    contentDescription = null,
                    modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                )
            }
        }
    }
}