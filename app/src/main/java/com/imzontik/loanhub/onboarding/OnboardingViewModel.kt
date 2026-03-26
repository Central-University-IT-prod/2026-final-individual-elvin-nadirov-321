package com.imzontik.loanhub.onboarding

import androidx.lifecycle.ViewModel
import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.domain.usecases.onboarding.GetOnboardingStepUseCase
import com.imzontik.domain.usecases.onboarding.UpdateOnboardingStepUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class OnboardingViewModel(
    private val updateOnboardingStepUseCase: UpdateOnboardingStepUseCase,
    getOnboardingStepUseCase: GetOnboardingStepUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(OnboardingScreenState(
        step = getOnboardingStepUseCase()
    ))

    val state: StateFlow<OnboardingScreenState> = _state.asStateFlow()

    fun updateStep(step: OnboardingStep) {
        updateOnboardingStepUseCase(step)
        _state.value = OnboardingScreenState(step = step)
    }
}