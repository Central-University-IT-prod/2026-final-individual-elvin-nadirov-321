package com.imzontik.loans.form.states

sealed interface PreviewState {
    data object Initial : PreviewState

    data object Loading : PreviewState

    data class Ready(
        val incomeRub: Long,
        val desiredAmountRub: Long?,
        val costRub: Long? = null
    ) : PreviewState
}

