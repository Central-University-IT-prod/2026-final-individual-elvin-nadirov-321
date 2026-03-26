package com.imzontik.designkit.components.inputs

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.imzontik.designkit.components.inputs.filters.DesignKitInputFilter
import com.imzontik.designkit.components.inputs.filters.applyDesignKitInputFilter
import com.imzontik.designkit.theme.DesignKitTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DesignKitTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    error: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    inputFilter: DesignKitInputFilter = DesignKitInputFilter.None,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    leading: (@Composable (() -> Unit))? = null,
    trailing: (@Composable (() -> Unit))? = null,
    textStyle: TextStyle = DesignKitTheme.typography.bodyLarge,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val isError = !error.isNullOrBlank()
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val bringIntoViewRequester = remember {
        BringIntoViewRequester()
    }
    val scope = rememberCoroutineScope()

    var textFieldValue by remember {
        mutableStateOf(
            TextFieldValue(
                text = value,
                selection = TextRange(value.length)
            )
        )
    }

    LaunchedEffect(value) {
        if (value != textFieldValue.text) {
            textFieldValue = TextFieldValue(
                text = value,
                selection = TextRange(value.length)
            )
        }
    }

    val shape = RoundedCornerShape(DesignKitTheme.radius.dp16)
    val borderColor = when {
        !enabled -> DesignKitTheme.color.outline.copy(alpha = 0.2f)
        isError -> DesignKitTheme.color.error
        else -> DesignKitTheme.color.outline.copy(alpha = 0.35f)
    }

    Column(
        modifier = modifier.bringIntoViewRequester(bringIntoViewRequester)
    ) {
        if (!label.isNullOrBlank()) {
            Text(
                text = label,
                style = DesignKitTheme.typography.labelMedium,
                color = if (isError) {
                    DesignKitTheme.color.error
                } else {
                    DesignKitTheme.color.onSurfaceVariant
                }
            )
            Spacer(Modifier.height(DesignKitTheme.space.dp8))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(DesignKitTheme.color.surfaceVariant)
                .border(
                    width = DesignKitTheme.border.widthThin,
                    color = borderColor,
                    shape = shape
                )
                .padding(
                    horizontal = DesignKitTheme.space.dp16,
                    vertical = DesignKitTheme.space.dp16
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leading != null) {
                leading()
                Spacer(Modifier.width(DesignKitTheme.space.dp8))
            }

            Box(Modifier.weight(1f)) {
                val textFieldTextStyle = if (enabled) {
                    DesignKitTheme.color.onSurface
                } else {
                    DesignKitTheme.color.onSurface.copy(alpha = 0.4f)
                }

                if (textFieldValue.text.isEmpty() && !placeholder.isNullOrBlank()) {
                    Text(
                        text = placeholder,
                        style = textStyle,
                        color = DesignKitTheme.color.onSurfaceVariant.copy(alpha = 0.5f),
                    )
                }

                BasicTextField(
                    value = textFieldValue,
                    onValueChange = { newValue ->
                        val cleanedValue = applyDesignKitInputFilter(newValue, inputFilter)

                        textFieldValue = cleanedValue
                        onValueChange(cleanedValue.text)
                    },
                    enabled = enabled,
                    readOnly = readOnly,
                    singleLine = singleLine,
                    textStyle = textStyle.copy(
                        color = textFieldTextStyle
                    ),
                    cursorBrush = SolidColor(DesignKitTheme.color.primary),
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged {
                            if (it.isFocused) {
                                scope.launch {
                                    bringIntoViewRequester.bringIntoView()
                                }
                            }
                        }
                )
            }

            if (trailing != null) {
                Spacer(Modifier.width(DesignKitTheme.space.dp8))
                trailing()
            }
        }

        error?.let {
            Spacer(Modifier.height(DesignKitTheme.space.dp8))
            Text(
                text = it,
                style = DesignKitTheme.typography.labelMedium,
                color = DesignKitTheme.color.error
            )
        }
    }
}

/**
 * Сгенерировано с помощью AI (Composable функция выше написана мною полностью).
 * Данная функция нужна для того, чтобы при подсказках
 * перетаскивать наш курсор к концу текста.
 * Было решено оставить два Composable функции (с TextFieldValue и с String)
 **/
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DesignKitTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    error: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    inputFilter: DesignKitInputFilter = DesignKitInputFilter.None,
    isPasswordField: Boolean = false,
    leading: (@Composable (() -> Unit))? = null,
    trailing: (@Composable (() -> Unit))? = null,
    textStyle: TextStyle = DesignKitTheme.typography.bodyLarge,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val isError = !error.isNullOrBlank()
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val bringIntoViewRequester = remember {
        BringIntoViewRequester()
    }
    val scope = rememberCoroutineScope()

    val shape = RoundedCornerShape(DesignKitTheme.radius.dp16)
    val borderColor = when {
        !enabled -> DesignKitTheme.color.outline.copy(alpha = 0.2f)
        isError -> DesignKitTheme.color.error
        else -> DesignKitTheme.color.outline.copy(alpha = 0.4f)
    }

    val visualTransformation = if (isPasswordField) {
        PasswordVisualTransformation()
    } else {
        VisualTransformation.None
    }

    Column(
        modifier = modifier.bringIntoViewRequester(bringIntoViewRequester)
    ) {
        if (!label.isNullOrBlank()) {
            Text(
                text = label,
                style = DesignKitTheme.typography.labelMedium,
                color = if (isError) {
                    DesignKitTheme.color.error
                } else {
                    DesignKitTheme.color.onSurfaceVariant
                }
            )
            Spacer(Modifier.height(DesignKitTheme.space.dp8))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(DesignKitTheme.color.surfaceVariant)
                .border(
                    width = DesignKitTheme.border.widthThin,
                    color = borderColor,
                    shape = shape
                )
                .padding(
                    horizontal = DesignKitTheme.space.dp16,
                    vertical = DesignKitTheme.space.dp16
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leading != null) {
                leading()
                Spacer(Modifier.width(DesignKitTheme.space.dp8))
            }

            Box(Modifier.weight(1f)) {
                val textFieldTextStyle = if (enabled) {
                    DesignKitTheme.color.onSurface
                } else {
                    DesignKitTheme.color.onSurface.copy(alpha = 0.4f)
                }

                if (value.text.isEmpty() && !placeholder.isNullOrBlank()) {
                    Text(
                        text = placeholder,
                        style = textStyle,
                        color = DesignKitTheme.color.onSurfaceVariant.copy(alpha = 0.5f),
                    )
                }

                BasicTextField(
                    value = value,
                    onValueChange = { newValue ->
                        val cleanedValue = applyDesignKitInputFilter(newValue, inputFilter)
                        onValueChange(cleanedValue)
                    },
                    enabled = enabled,
                    readOnly = readOnly,
                    singleLine = singleLine,
                    textStyle = textStyle.copy(
                        color = textFieldTextStyle
                    ),
                    cursorBrush = SolidColor(DesignKitTheme.color.primary),
                    visualTransformation = visualTransformation,
                    interactionSource = interactionSource,
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged {
                            if (it.isFocused) {
                                scope.launch {
                                    bringIntoViewRequester.bringIntoView()
                                }
                            }
                        }
                )
            }

            if (trailing != null) {
                Spacer(Modifier.width(DesignKitTheme.space.dp8))
                trailing()
            }
        }

        error?.let {
            Spacer(Modifier.height(DesignKitTheme.space.dp8))
            Text(
                text = it,
                style = DesignKitTheme.typography.labelMedium,
                color = DesignKitTheme.color.error
            )
        }
    }
}