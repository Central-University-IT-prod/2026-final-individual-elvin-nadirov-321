package com.imzontik.my_loans.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.imzontik.designkit.components.effects.DesignKitShimmerEffect
import com.imzontik.designkit.components.layout.DesignKitCard
import com.imzontik.designkit.theme.DesignKitTheme

@Composable
fun ShimmerCard() {
    DesignKitCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = DesignKitTheme.color.outline
    ) {
        DesignKitShimmerEffect(
            modifier = Modifier
                .width(200.dp)
                .height(24.dp)
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp4))

        DesignKitShimmerEffect(
            modifier = Modifier
                .width(120.dp)
                .height(18.dp)
        )

        Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))

        repeat(3) {
            DesignKitShimmerEffect(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
            )

            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp8))
        }
    }

    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp12))
}