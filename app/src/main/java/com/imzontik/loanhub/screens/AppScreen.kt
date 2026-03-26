package com.imzontik.loanhub.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.domain.usecases.onboarding.GetOnboardingStepUseCase
import com.imzontik.loanhub.onboarding.OnboardingScreen
import org.koin.compose.koinInject

@Composable
fun AppScreen(
    getOnboardingStepUseCase: GetOnboardingStepUseCase = koinInject()
) {
    var showOnboarding by remember {
        mutableStateOf(getOnboardingStepUseCase() != OnboardingStep.COMPLETED)
    }

    if (showOnboarding) {
        OnboardingScreen(
            onComplete = {
                showOnboarding = false
            }
        )
    } else {
        RootScreen()
    }
}
