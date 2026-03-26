package com.imzontik.domain.repositories

import com.imzontik.domain.models.enums.OnboardingStep

interface OnboardingRepository {
    fun getStep(): OnboardingStep
    fun updateStep(step: OnboardingStep)
}