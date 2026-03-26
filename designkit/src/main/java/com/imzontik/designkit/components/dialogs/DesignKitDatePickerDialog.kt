package com.imzontik.designkit.components.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.buttons.DesignKitTextButton
import com.imzontik.designkit.theme.DesignKitTheme
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesignKitDatePickerDialog(
    onDismissRequest: () -> Unit,
    confirmLabel: String,
    dismissLabel: String,
    onConfirm: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    minDate: LocalDate? = null,
    maxDate: LocalDate? = null,
    initialDate: LocalDate? = null
) {
    val zoneId = remember {
        ZoneId.systemDefault()
    }

    val minDateMillis = remember(minDate) {
        minDate
            ?.atStartOfDay(zoneId)
            ?.toInstant()
            ?.toEpochMilli()
    }

    val maxDateMillis = remember(maxDate) {
        maxDate
            ?.atStartOfDay(zoneId)
            ?.toInstant()
            ?.toEpochMilli()
    }

    val initialDateMillis = remember(initialDate) {
        initialDate
            ?.atStartOfDay(zoneId)
            ?.toInstant()
            ?.toEpochMilli()
    }

    val selectableDates = object : SelectableDates {
        override fun isSelectableDate(utcTimeMillis: Long): Boolean {
            val afterMin = minDateMillis?.let {
                utcTimeMillis >= it
            } ?: true

            val beforeMax = maxDateMillis?.let {
                utcTimeMillis <= it
            } ?: true

            return afterMin && beforeMax
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialDateMillis,
        selectableDates = selectableDates
    )

    DatePickerDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            DesignKitButton(
                onClick = {
                    val selectedMillis = datePickerState.selectedDateMillis
                    if (selectedMillis != null) {
                        val selectedDate = Instant.ofEpochMilli(selectedMillis)
                            .atZone(zoneId)
                            .toLocalDate()
                        onConfirm(selectedDate)
                    }
                }
            ) {
                Text(
                    text = confirmLabel,
                    style = DesignKitTheme.typography.labelLarge
                )
            }
        },
        dismissButton = {
            DesignKitTextButton(
                onClick = onDismissRequest
            ) {
                Text(
                    text = dismissLabel,
                    style = DesignKitTheme.typography.labelLarge
                )
            }
        },
        modifier = modifier
    ) {
        Column {
            if (!title.isNullOrBlank()) {
                Text(
                    text = title,
                    style = DesignKitTheme.typography.titleLarge,
                    color = DesignKitTheme.color.onSurface
                )
                Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))
            }

            DatePicker(
                state = datePickerState
            )
        }
    }
}

