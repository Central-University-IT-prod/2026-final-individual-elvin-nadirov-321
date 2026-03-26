package com.imzontik.currency_rates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.effects.DesignKitShimmerEffect
import com.imzontik.designkit.components.inputs.DesignKitDropdown
import com.imzontik.designkit.components.inputs.DesignKitNumericTextField
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.CurrencyType
import org.koin.androidx.compose.koinViewModel

@Composable
fun CurrencyExchangeScreen(
    modifier: Modifier = Modifier,
    viewModel: CurrencyExchangeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val current = state) {
        is CurrencyExchangeScreenState.Content -> {
            Content(
                state = current,
                modifier = modifier,
                onRefresh = viewModel::refresh,
                onValueChange = viewModel::onValueChange,
                onCurrencyTypeChange = viewModel::onCurrencyTypeChange,
                onConvert = viewModel::onConvertButtonClicked
            )
        }

        is CurrencyExchangeScreenState.Error -> {
            ErrorContent(
                modifier = modifier,
                onRetry = viewModel::load
            )
        }

        CurrencyExchangeScreenState.Loading -> {
            LoadingContent(
                modifier = modifier
            )
        }
    }
}

@Composable
private fun Header(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(DesignKitTheme.paddings.screen),
        verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Text(
            text = stringResource(R.string.currency_rates_title),
            style = DesignKitTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))

        content()
    }
}

@Composable
private fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Header(modifier = modifier) {
        repeat(4) {
            ShimmerCard()
        }
    }
}

@Composable
private fun ErrorContent(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(DesignKitTheme.paddings.screen),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
        ) {
            Icon(
                imageVector = Icons.Outlined.ErrorOutline,
                contentDescription = null,
                tint = DesignKitTheme.color.error,
                modifier = Modifier.size(DesignKitTheme.iconSizes.dp96)
            )

            Text(
                text = stringResource(R.string.currency_rates_error_title),
                style = DesignKitTheme.typography.titleLarge,
                color = DesignKitTheme.color.onSurface
            )

            DesignKitButton(
                onClick = onRetry
            ) {
                Text(text = stringResource(R.string.currency_rates_retry))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    state: CurrencyExchangeScreenState.Content,
    modifier: Modifier = Modifier,
    onRefresh: () -> Unit,
    onValueChange: (String) -> Unit,
    onCurrencyTypeChange: (CurrencyType) -> Unit,
    onConvert: () -> Unit
) {
    val enabled = !(state.isConverting || state.isRefreshing)
    val scrollState = rememberScrollState()

    PullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = onRefresh,
        modifier = modifier.fillMaxSize()
    ) {
        Header(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            ConverterForm(
                value = state.value,
                currencyType = state.currencyType,
                enabled = enabled,
                onValueChange = onValueChange,
                onCurrencyTypeChange = onCurrencyTypeChange,
                onConvert = onConvert
            )

            ResultSection(
                result = state.result,
                isConverting = state.isConverting
            )
        }
    }
}

@Composable
private fun ConverterForm(
    value: String,
    currencyType: CurrencyType,
    enabled: Boolean,
    onValueChange: (String) -> Unit,
    onCurrencyTypeChange: (CurrencyType) -> Unit,
    onConvert: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12),
        verticalAlignment = Alignment.Top
    ) {
        DesignKitNumericTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.weight(1f),
            enabled = enabled,
            label = stringResource(R.string.currency_rates_amount_label),
            placeholder = stringResource(R.string.currency_rates_amount_placeholder),
            maxDigits = 15
        )

        val items = CurrencyType.entries.map { it.name }

        DesignKitDropdown(
            items = items,
            selectedItem = currencyType.name,
            onSelect = { selected ->
                onCurrencyTypeChange(CurrencyType.valueOf(selected))
            },
            enabled = enabled,
            label = stringResource(R.string.currency_rates_currency_label),
            modifier = Modifier.width(140.dp)
        )
    }

    DesignKitButton(
        onClick = onConvert,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = stringResource(R.string.currency_rates_convert))
    }
}

@Composable
private fun ResultSection(
    result: List<ConversionRow>,
    isConverting: Boolean
) {
    if (isConverting) {
        ShimmerCard()
        return
    }

    if (result.isEmpty()) {
        return
    }

    result.forEach { row ->
        DesignKitCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = DesignKitTheme.color.surfaceVariant,
            borderColor = DesignKitTheme.color.outline
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = row.currencyType.name,
                    style = DesignKitTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = row.value,
                    style = DesignKitTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
private fun ShimmerCard() {
    DesignKitShimmerEffect(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
    )
}