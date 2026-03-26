package com.imzontik.data.repositories

import android.content.SharedPreferences
import androidx.core.content.edit
import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.domain.repositories.OnboardingRepository

class OnboardingRepositoryImpl(
    private val sharedPreferences: SharedPreferences
) : OnboardingRepository {
    override fun getStep(): OnboardingStep {
        val step = sharedPreferences.getString(ACCESS_KEY, null)
            ?: return OnboardingStep.LOAN_SELECTION

        return OnboardingStep.entries.find {
            it.name == step
        } ?: OnboardingStep.LOAN_SELECTION
    }

    override fun updateStep(step: OnboardingStep) =
        sharedPreferences.edit {
            putString(ACCESS_KEY, step.name)
        }

    private companion object {
        const val ACCESS_KEY = "onboarding"
    }
}