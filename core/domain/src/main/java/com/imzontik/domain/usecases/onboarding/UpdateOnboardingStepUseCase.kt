package com.imzontik.domain.usecases.onboarding

import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.domain.repositories.OnboardingRepository

class UpdateOnboardingStepUseCase(
    private val repository: OnboardingRepository
) {
    operator fun invoke(
        step: OnboardingStep
    ) = repository.updateStep(step)
}