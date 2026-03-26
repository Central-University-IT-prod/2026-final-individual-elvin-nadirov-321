package com.imzontik.loanhub.onboarding.utils

import com.imzontik.domain.models.enums.OnboardingStep
import com.imzontik.loanhub.R

fun OnboardingStep.drawable(): Int = when (this) {
    OnboardingStep.LOAN_SELECTION -> R.drawable.onboarding_1
    OnboardingStep.FORM_FILL -> R.drawable.onboarding_2
    OnboardingStep.MY_LOANS -> R.drawable.onboarding_3
    OnboardingStep.COMPLETED -> R.drawable.onboarding_1
}

fun OnboardingStep.title(): Int = when (this) {
    OnboardingStep.LOAN_SELECTION -> R.string.onboarding_step_1_title
    OnboardingStep.FORM_FILL -> R.string.onboarding_step_2_title
    OnboardingStep.MY_LOANS -> R.string.onboarding_step_3_title
    OnboardingStep.COMPLETED -> R.string.onboarding_step_1_title
}

fun OnboardingStep.description(): Int = when (this) {
    OnboardingStep.LOAN_SELECTION -> R.string.onboarding_step_1_description
    OnboardingStep.FORM_FILL -> R.string.onboarding_step_2_description
    OnboardingStep.MY_LOANS -> R.string.onboarding_step_3_description
    OnboardingStep.COMPLETED -> R.string.onboarding_step_1_description
}

fun OnboardingStep.index(): Int = when (this) {
    OnboardingStep.LOAN_SELECTION -> 1
    OnboardingStep.FORM_FILL -> 2
    OnboardingStep.MY_LOANS -> 3
    OnboardingStep.COMPLETED -> 3
}

fun OnboardingStep.previous(): OnboardingStep = when (this) {
    OnboardingStep.LOAN_SELECTION -> OnboardingStep.LOAN_SELECTION
    OnboardingStep.FORM_FILL -> OnboardingStep.LOAN_SELECTION
    OnboardingStep.MY_LOANS -> OnboardingStep.FORM_FILL
    OnboardingStep.COMPLETED -> OnboardingStep.MY_LOANS
}

fun OnboardingStep.next(): OnboardingStep = when (this) {
    OnboardingStep.LOAN_SELECTION -> OnboardingStep.FORM_FILL
    OnboardingStep.FORM_FILL -> OnboardingStep.MY_LOANS
    OnboardingStep.MY_LOANS -> OnboardingStep.COMPLETED
    OnboardingStep.COMPLETED -> OnboardingStep.COMPLETED
}
