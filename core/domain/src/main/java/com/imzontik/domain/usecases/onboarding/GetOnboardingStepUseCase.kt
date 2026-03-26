package com.imzontik.domain.usecases.onboarding

import com.imzontik.domain.repositories.OnboardingRepository

class GetOnboardingStepUseCase(
    private val repository: OnboardingRepository
) {
    operator fun invoke() = repository.getStep()
}