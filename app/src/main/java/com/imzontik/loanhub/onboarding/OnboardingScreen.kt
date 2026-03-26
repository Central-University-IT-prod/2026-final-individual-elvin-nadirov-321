package com.imzontik.loanhub.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.designkit.components.buttons.DesignKitButton
import com.imzontik.designkit.components.buttons.DesignKitOutlineButton
import com.imzontik.designkit.components.buttons.DesignKitTextButton
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.loanhub.R
import com.imzontik.loanhub.onboarding.utils.description
import com.imzontik.loanhub.onboarding.utils.drawable
import com.imzontik.loanhub.onboarding.utils.index
import com.imzontik.loanhub.onboarding.utils.next
import com.imzontik.loanhub.onboarding.utils.previous
import com.imzontik.loanhub.onboarding.utils.title
import org.koin.androidx.compose.koinViewModel

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    viewModel: OnboardingViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (state.step) {
        OnboardingStep.COMPLETED -> {
            onComplete()
        }

        else -> {
            OnboardingContent(
                step = state.step,
                onSkip = {
                    viewModel.updateStep(OnboardingStep.COMPLETED)
                    onComplete()
                },
                onBack = {
                    viewModel.updateStep(state.step.previous())
                },
                onNext = {
                    val next = state.step.next()
                    if (next == OnboardingStep.COMPLETED) {
                        viewModel.updateStep(OnboardingStep.COMPLETED)
                        onComplete()
                    } else {
                        viewModel.updateStep(next)
                    }
                }
            )
        }
    }
}

@Composable
private fun OnboardingContent(
    step: OnboardingStep,
    onSkip: () -> Unit,
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    Scaffold { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
        ) {
            DesignKitTextButton(
                onClick = onSkip,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(DesignKitTheme.space.dp16)
            ) {
                Text(
                    text = stringResource(R.string.onboarding_skip)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(DesignKitTheme.space.dp24),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Spacer(modifier = Modifier.height(DesignKitTheme.space.dp32))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = step.drawable()),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp24))

                    ProgressIndicator(stepIndex = step.index())

                    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp24))

                    Text(
                        text = stringResource(step.title()),
                        style = DesignKitTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp16))

                    Text(
                        text = stringResource(step.description()),
                        style = DesignKitTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }

                ButtonSection(
                    step = step,
                    onBack = onBack,
                    onNext = onNext
                )
            }
        }
    }
}

@Composable
private fun ButtonSection(
    step: OnboardingStep,
    onBack: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (step != OnboardingStep.LOAN_SELECTION) {
            DesignKitOutlineButton(
                modifier = Modifier.width(128.dp),
                onClick = onBack,
                content = {
                    Text(
                        text = stringResource(R.string.onboarding_back)
                    )
                }
            )
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        DesignKitButton(
            modifier = Modifier.width(128.dp),
            onClick = onNext,
            content = {
                Text(
                    text = if (step == OnboardingStep.MY_LOANS) {
                        stringResource(R.string.onboarding_start)
                    } else {
                        stringResource(R.string.onboarding_next)
                    }
                )
            }
        )
    }
}

@Composable
private fun ProgressIndicator(
    stepIndex: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(6.dp),
        horizontalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp8)
    ) {
        repeat(3) { index ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(6.dp)
                    .background(
                        color = if (index < stepIndex) {
                            DesignKitTheme.color.primary
                        } else {
                            DesignKitTheme.color.outline.copy(alpha = 0.5f)
                        }
                    )
            )
        }
    }
}
