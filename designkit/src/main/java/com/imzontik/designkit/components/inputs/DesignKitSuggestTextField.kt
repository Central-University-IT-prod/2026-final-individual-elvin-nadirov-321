package com.imzontik.designkit.components.inputs

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.imzontik.designkit.components.inputs.filters.DesignKitInputFilter
import com.imzontik.designkit.components.inputs.filters.applyDesignKitInputFilter
import com.imzontik.designkit.theme.DesignKitTheme

// Сгенерирована с помощью AI
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesignKitSuggestTextField(
    value: String,
    onValueChange: (String) -> Unit,
    suggestions: List<String>,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    inputFilter: DesignKitInputFilter = DesignKitInputFilter.None,
    maxMenuHeight: Dp = 320.dp,
    textStyle: TextStyle = DesignKitTheme.typography.bodyLarge,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    var lastChosenText by remember {
        mutableStateOf<String?>(null)
    }

    var textFieldValue by remember {
        mutableStateOf(
            TextFieldValue(
                text = value,
                selection = TextRange(value.length)
            )
        )
    }

    val canShowSuggestions = enabled &&
            !readOnly &&
            suggestions.isNotEmpty() &&
            textFieldValue.text.isNotBlank()

    LaunchedEffect(value) {
        if (value != textFieldValue.text) {
            textFieldValue = TextFieldValue(
                text = value,
                selection = TextRange(value.length)
            )
        }
    }

    LaunchedEffect(
        textFieldValue.text,
        suggestions,
        enabled,
        readOnly,
        lastChosenText
    ) {
        if (!canShowSuggestions) {
            expanded = false
            lastChosenText = null
        } else {
            expanded = textFieldValue.text != lastChosenText
        }
    }

    ExposedDropdownMenuBox(
        expanded = expanded && canShowSuggestions,
        onExpandedChange = {
            if (enabled && !readOnly && suggestions.isNotEmpty()) {
                expanded = !expanded
            }
        },
        modifier = modifier
    ) {
        DesignKitTextField(
            value = textFieldValue,
            onValueChange = { newValue ->
                textFieldValue = newValue
                onValueChange(newValue.text)
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable),
            label = label,
            placeholder = placeholder,
            error = errorText,
            enabled = enabled,
            readOnly = readOnly,
            singleLine = singleLine,
            inputFilter = inputFilter,
            textStyle = textStyle,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions
        )

        ExposedDropdownMenu(
            expanded = expanded && canShowSuggestions,
            onDismissRequest = {
                expanded = false
            },
            containerColor = DesignKitTheme.color.surface,
            shape = DesignKitTheme.shapes.medium
        ) {
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .heightIn(max = maxMenuHeight)
                    .verticalScroll(scrollState)
                    .padding(vertical = DesignKitTheme.paddings.dp8)
            ) {
                suggestions.forEach { suggestion ->
                    val isHighlighted = suggestion.equals(
                        textFieldValue.text,
                        ignoreCase = true
                    )

                    val currentItemBackground = if (isHighlighted) {
                        DesignKitTheme.color.primary.copy(alpha = 0.10f)
                    } else {
                        DesignKitTheme.color.surface
                    }
                    val currentTextColor = if (isHighlighted) {
                        DesignKitTheme.color.primary
                    } else {
                        DesignKitTheme.color.onSurface
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(DesignKitTheme.shapes.small)
                            .background(currentItemBackground)
                            .clickable(
                                interactionSource = remember {
                                    MutableInteractionSource()
                                },
                                indication = ripple(bounded = true),
                                onClick = {
                                    val filteredSuggestion = applyDesignKitInputFilter(
                                        text = suggestion,
                                        inputFilter = inputFilter
                                    )
                                    textFieldValue = TextFieldValue(
                                        text = filteredSuggestion,
                                        selection = TextRange(filteredSuggestion.length)
                                    )
                                    onValueChange(filteredSuggestion)
                                    lastChosenText = filteredSuggestion
                                    expanded = false
                                }
                            )
                            .padding(
                                horizontal = DesignKitTheme.paddings.dp16,
                                vertical = DesignKitTheme.paddings.dp12
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = suggestion,
                            style = DesignKitTheme.typography.bodyLarge,
                            color = currentTextColor,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

