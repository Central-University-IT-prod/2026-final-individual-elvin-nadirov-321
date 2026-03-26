package com.imzontik.loans.loans

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.designkit.components.indicators.DesignKitLoadingIndicator
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.ui.loans.LoanItemUi
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoansScreen(
    modifier: Modifier = Modifier,
    viewModel: LoansViewModel = koinViewModel(),
    onLoanClicked: (LoanType) -> Unit
) {
    val screenState by viewModel.state.collectAsStateWithLifecycle()

    when (val state = screenState) {
        LoansScreenState.Loading -> {
            Loading(modifier = modifier)
        }

        is LoansScreenState.Content -> {
            Content(
                modifier = modifier,
                loans = state.loans,
                onLoanClicked = onLoanClicked
            )
        }
    }
}

@Composable
fun Loading(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        DesignKitLoadingIndicator()
    }
}

@Composable
fun Content(
    loans: List<LoanItemUi>,
    modifier: Modifier = Modifier,
    onLoanClicked: (LoanType) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(DesignKitTheme.paddings.screen)
    ) {
        item {
            Text(
                text = stringResource(R.string.loans_title),
                style = DesignKitTheme.typography.displayLarge
            )

            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp24))
        }

        items(loans) { item ->
            LoanItem(
                item = item,
                onClick = {
                    onLoanClicked(item.type)
                }
            )

            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp16))
        }
    }
}

@Composable
fun LoanItem(
    item: LoanItemUi,
    onClick: () -> Unit
) {
    DesignKitCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            onClick()
        }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(DesignKitTheme.iconSizes.dp48)
                    .clip(CircleShape)
                    .background(DesignKitTheme.color.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    modifier = Modifier.size(
                        DesignKitTheme.iconSizes.dp24
                    ),
                    tint = DesignKitTheme.color.onPrimaryContainer
                )
            }

            Spacer(modifier = Modifier.width(DesignKitTheme.space.dp12))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(item.nameResId),
                    style = DesignKitTheme.typography.titleMedium,
                    color = DesignKitTheme.color.onSurface
                )

                Spacer(modifier = Modifier.height(DesignKitTheme.space.dp4))

                Text(
                    text = stringResource(item.descriptionResId),
                    style = DesignKitTheme.typography.bodyMedium,
                    color = DesignKitTheme.color.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}