package com.imzontik.my_loans.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Sort
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.buttons.DesignKitOutlineButton
import com.imzontik.designkit.components.inputs.DesignKitCheckbox
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.my_loans.MyLoansQuery
import com.imzontik.my_loans.MyLoansSortType
import com.imzontik.my_loans.R
import com.imzontik.ui.loans.mappers.toUi

// Сгенерировано с помощью AI
@Composable
fun FilterAndSortBar(
    query: MyLoansQuery,
    onSortSelect: (MyLoansSortType) -> Unit,
    onFilterTypeToggle: (LoanType) -> Unit,
    onResetClick: () -> Unit
) {
    var isFilterMenuVisible by remember {
        mutableStateOf(false)
    }

    var isSortMenuVisible by remember {
        mutableStateOf(false)
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp8),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DesignKitTheme.color.surface)
            ) {
                DesignKitOutlineButton(
                    onClick = {
                        isFilterMenuVisible = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    contentColor = DesignKitTheme.color.onSurfaceVariant
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Tune,
                        contentDescription = null,
                        modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                    )
                }
            }

            DropdownMenu(
                expanded = isFilterMenuVisible,
                onDismissRequest = {
                    isFilterMenuVisible = false
                },
                modifier = Modifier
                    .background(DesignKitTheme.color.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DesignKitTheme.space.dp12)
                ) {
                    val entries = LoanType.entries

                    entries.forEachIndexed { index, type ->
                        val item = type.toUi()

                        DesignKitCheckbox(
                            checked = query.types.contains(type),
                            onCheckedChange = {
                                onFilterTypeToggle(type)
                            },
                            label = stringResource(item.nameResId),
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (index != entries.size - 1) {
                            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp8))
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DesignKitTheme.color.surface)
            ) {
                DesignKitOutlineButton(
                    onClick = {
                        isSortMenuVisible = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    contentColor = DesignKitTheme.color.onSurfaceVariant
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Sort,
                        contentDescription = null,
                        modifier = Modifier.size(DesignKitTheme.iconSizes.dp18)
                    )
                }
            }

            DropdownMenu(
                expanded = isSortMenuVisible,
                onDismissRequest = {
                    isSortMenuVisible = false
                },
                modifier = Modifier
                    .background(DesignKitTheme.color.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DesignKitTheme.space.dp12)
                ) {
                    SortMenuOption(
                        text = stringResource(R.string.my_loans_newest_first),
                        selected = query.sortType == MyLoansSortType.NEWEST,
                    ) {
                        onSortSelect(MyLoansSortType.NEWEST)
                        isSortMenuVisible = false
                    }

                    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp8))

                    SortMenuOption(
                        text = stringResource(R.string.my_loans_oldest_first),
                        selected = query.sortType == MyLoansSortType.OLDEST,
                    ) {
                        onSortSelect(MyLoansSortType.OLDEST)
                        isSortMenuVisible = false
                    }
                }
            }
        }

        DesignKitButton(
            onClick = onResetClick,
            modifier = Modifier.size(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DesignKitTheme.color.error,
                contentColor = DesignKitTheme.color.onError
            )
        ) {
            Icon(
                modifier = Modifier.size(DesignKitTheme.iconSizes.dp18),
                imageVector = Icons.Filled.Close,
                contentDescription = null
            )
        }
    }
}

@Composable
private fun SortMenuOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val textColor = if (selected) {
        DesignKitTheme.color.primary
    } else {
        DesignKitTheme.color.onSurface
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                horizontal = DesignKitTheme.space.dp12,
                vertical = DesignKitTheme.space.dp8
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            style = DesignKitTheme.typography.bodyMedium,
            color = textColor
        )
    }
}