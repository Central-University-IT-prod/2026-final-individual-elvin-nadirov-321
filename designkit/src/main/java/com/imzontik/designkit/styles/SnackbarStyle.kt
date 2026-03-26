package com.imzontik.designkit.styles

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.imzontik.designkit.theme.DesignKitTheme

enum class SnackbarStyle {
    NORMAL,
    ERROR
}

@Composable
fun SnackbarStyle.containerColor(): Color {
    return when (this) {
        SnackbarStyle.NORMAL -> {
            DesignKitTheme.color.secondaryContainer
        }

        SnackbarStyle.ERROR -> {
            DesignKitTheme.color.errorContainer
        }
    }
}

@Composable
fun SnackbarStyle.contentColor(): Color {
    return when (this) {
        SnackbarStyle.NORMAL -> {
            DesignKitTheme.color.onPrimaryContainer
        }


        SnackbarStyle.ERROR -> {
            DesignKitTheme.color.onErrorContainer
        }
    }
}