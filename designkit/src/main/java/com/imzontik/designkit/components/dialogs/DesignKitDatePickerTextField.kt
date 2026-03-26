package com.imzontik.designkit.components.dialogs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.imzontik.designkit.components.inputs.DesignKitTextField
import com.imzontik.designkit.theme.DesignKitTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val DefaultDateFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd.MM.yyyy")

@Composable
fun DesignKitDatePickerTextField(
    value: LocalDate?,
    onValueChange: (LocalDate) -> Unit,
    confirmLabel: String,
    dismissLabel: String,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    error: String? = null,
    enabled: Boolean = true,
    title: String? = null,
    format: (LocalDate) -> String = { date ->
        date.format(DefaultDateFormatter)
    },
    minDate: LocalDate? = null,
    maxDate: LocalDate? = null,
    textStyle: TextStyle = DesignKitTheme.typography.bodyLarge,
) {
    var showDialog by remember {
        mutableStateOf(false)
    }

    Box(modifier = modifier) {
        DesignKitTextField(
            value = value?.let(format).orEmpty(),
            onValueChange = {},
            label = label,
            placeholder = placeholder,
            error = error,
            enabled = enabled,
            readOnly = true,
            singleLine = true,
            textStyle = textStyle,
            trailing = {
                Icon(
                    modifier = Modifier.size(DesignKitTheme.iconSizes.dp18),
                    imageVector = Icons.Outlined.DateRange,
                    contentDescription = null,
                    tint = DesignKitTheme.color.onSurfaceVariant
                )
            }
        )

        /**
         * Это нужно для того, чтобы все охватывалось
         * для нажатия
         **/
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable(
                    enabled = enabled,
                    onClick = { showDialog = true }
                )
        )
    }

    if (showDialog) {
        DesignKitDatePickerDialog(
            onDismissRequest = {
                showDialog = false
            },
            confirmLabel = confirmLabel,
            dismissLabel = dismissLabel,
            onConfirm = { selectedDate ->
                showDialog = false
                onValueChange(selectedDate)
            },
            title = title,
            minDate = minDate,
            maxDate = maxDate,
            initialDate = value
        )
    }
}

