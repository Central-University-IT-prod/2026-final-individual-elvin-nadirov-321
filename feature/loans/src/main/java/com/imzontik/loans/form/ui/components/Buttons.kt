package com.imzontik.loans.form.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.buttons.DesignKitOutlineButton
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.loans.R

@Composable
fun BackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    DesignKitOutlineButton(
        modifier = modifier,
        onClick = onClick
    ) {
        Text(
            text = stringResource(R.string.back)
        )
    }
}

@Composable
fun SaveButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    DesignKitButton(
        modifier = modifier,
        onClick = onClick
    ) {
        Text(
            text = stringResource(R.string.save)
        )
    }
}

@Composable
fun NextButton(
    onClick: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    DesignKitButton(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled
    ) {
        Text(
            text = stringResource(R.string.next)
        )
    }
}

@Composable
fun SaveAndBackButton(
    onSaveClicked: () -> Unit,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        BackButton(
            modifier = Modifier.weight(1f),
            onClick = onBackClicked
        )

        Spacer(modifier = Modifier.width(DesignKitTheme.space.dp12))

        SaveButton(
            modifier = Modifier.weight(1f),
            onClick = onSaveClicked
        )
    }
}

@Composable
fun NextAndBackButton(
    isNextButtonEnabled: Boolean,
    onNextClicked: () -> Unit,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        BackButton(
            modifier = Modifier.weight(1f),
            onClick = onBackClicked
        )

        Spacer(modifier = Modifier.width(DesignKitTheme.space.dp12))

        NextButton(
            modifier = Modifier.weight(1f),
            onClick = onNextClicked,
            enabled = isNextButtonEnabled
        )
    }
}