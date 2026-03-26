package com.imzontik.loans.form.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.imzontik.designkit.theme.DesignKitTheme

@Composable
fun Header(
    title: String,
    subtitle: String
) {
    Text(
        text = title,
        style = DesignKitTheme.typography.displayMedium,
        color = DesignKitTheme.color.onSurface
    )

    Text(
        text = subtitle,
        style = DesignKitTheme.typography.labelMedium,
        color = DesignKitTheme.color.onSurfaceVariant
    )

    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp8))
}