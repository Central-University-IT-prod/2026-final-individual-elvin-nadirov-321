package com.imzontik.my_loans

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.imzontik.analytics.api.Analytics
import androidx.lifecycle.viewModelScope
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.usecases.loans.DeleteLoanUseCase
import com.imzontik.domain.usecases.loans.ExportLoanUseCase
import com.imzontik.domain.usecases.loans.FilterAndSortLoansUseCase
import com.imzontik.domain.usecases.loans.GetLoansUseCase
import com.imzontik.domain.usecases.loans.ImportLoanUseCase
import com.imzontik.domain.result.AppResult
import com.imzontik.my_loans.states.ExportState
import com.imzontik.my_loans.states.ImportState
import com.imzontik.my_loans.states.MyLoansScreenState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MyLoansViewModel(
    private val analytics: Analytics,
    private val getLoansUseCase: GetLoansUseCase,
    private val deleteLoanUseCase: DeleteLoanUseCase,
    private val filterAndSortLoansUseCase: FilterAndSortLoansUseCase,
    private val exportLoanUseCase: ExportLoanUseCase,
    private val importLoanUseCase: ImportLoanUseCase,
    private val applicationScope: CoroutineScope
) : ViewModel() {
    private val _state = MutableStateFlow<MyLoansScreenState>(MyLoansScreenState.Loading)
    val state: StateFlow<MyLoansScreenState> = _state.asStateFlow()

    private var pendingDeleteJob: Job? = null

    init {
        viewModelScope.launch {
            loadLoans()
        }
    }

    suspend fun loadLoans() {
        val query = (_state.value as? MyLoansScreenState.Content)?.query
            ?: MyLoansQuery()

        _state.value = MyLoansScreenState.Loading
        val allLoans = getLoansUseCase()

        analytics.screen(
            name = "my_loans",
            params = mapOf("loans_count" to allLoans.size)
        )

        _state.value = buildContent(allLoans, query)
    }

    fun undoDelete() {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content
        val loan = content.pendingDeleteLoanForUndo ?: return

        pendingDeleteJob?.cancel()
        pendingDeleteJob = null

        _state.value = content.copy(
            allLoans = content.allLoans + loan,
            loans = filterAndSortLoansUseCase(
                loans = content.allLoans + loan,
                isNewestFirst = content.query.sortType == MyLoansSortType.NEWEST,
                selectedTypes = content.query.types
            ),
            pendingDeleteLoanForUndo = null
        )
    }

    fun deleteLoan(loan: Loan) {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content

        analytics.event(
            name = "loan_deleted",
            params = mapOf("loan_id" to loan.id)
        )

        pendingDeleteJob?.cancel()
        content.pendingDeleteLoanForUndo?.let { previous ->
            viewModelScope.launch {
                deleteLoanUseCase(previous.id)
            }
        }

        val newAllLoans = content.allLoans.filter {
            it.id != loan.id
        }

        val newLoans = content.loans.filter {
            it.id != loan.id
        }

        _state.value = content.copy(
            allLoans = newAllLoans,
            loans = newLoans,
            pendingDeleteLoanForUndo = loan
        )

        pendingDeleteJob = viewModelScope.launch {
            delay(UNDO_DELAY_MS)

            deleteLoanUseCase(loan.id)

            if (_state.value !is MyLoansScreenState.Content)
                return@launch

            val current = _state.value as MyLoansScreenState.Content

            if (current.pendingDeleteLoanForUndo?.id == loan.id) {
                _state.value = current.copy(pendingDeleteLoanForUndo = null)
            }
        }
    }

    fun updateSort(sortType: MyLoansSortType) {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content

        if (content.query.sortType == sortType)
            return

        analytics.event(
            name = "sort_changed",
            params = mapOf("sort_type" to sortType.name)
        )

        _state.value = content.copy(query = content.query.copy(sortType = sortType))
        applyQuery()
    }

    fun toggleType(type: LoanType) {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content

        analytics.event(
            name = "filter_type_toggled",
            params = mapOf(
                "loan_type" to type.name,
                "added" to !content.query.types.contains(type)
            )
        )

        val updatedTypes = content.query.types
            .toMutableSet()
            .apply {
                if (contains(type)) {
                    remove(type)
                } else {
                    add(type)
                }
            }

        _state.value = content.copy(query = content.query
            .copy(types = updatedTypes)
        )

        applyQuery()
    }

    fun resetQuery() {
        val content = _state.value as? MyLoansScreenState.Content ?: return

        analytics.event(name = "filter_reset")

        _state.value = content.copy(query = MyLoansQuery())
        applyQuery()
    }

    fun exportLoan(
        loan: Loan,
        uri: Uri,
        format: FileType
    ) {
        if (_state.value !is MyLoansScreenState.Content)
            return

        analytics.event(
            name = "loan_export_started",
            params = mapOf(
                "loan_id" to loan.id,
                "format" to format.name
            )
        )

        val content = _state.value as MyLoansScreenState.Content

        viewModelScope.launch {
            _state.value = content.copy(
                isLoading = true
            )

            val result = exportLoanUseCase(
                loan = loan,
                uri = uri,
                format = format
            )

            _state.value = when (result) {
                is AppResult.Success -> {
                    analytics.event(
                        name = "loan_export_success",
                        params = mapOf("loan_id" to loan.id, "format" to format.name)
                    )

                    content.copy(
                        exportState = ExportState.Success,
                        isLoading = false
                    )
                }
                is AppResult.Failure -> {
                    analytics.event(
                        name = "loan_export_error",
                        params = mapOf("loan_id" to loan.id, "format" to format.name)
                    )

                    content.copy(
                        exportState = ExportState.Error,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun importLoan(uri: Uri) {
        if (_state.value !is MyLoansScreenState.Content)
            return

        analytics.event(name = "loan_import_started")

        val content = _state.value as MyLoansScreenState.Content

        viewModelScope.launch {
            _state.value = content.copy(
                isLoading = true
            )

            val result = importLoanUseCase(uri)

            _state.value = when (result) {
                is AppResult.Success -> {
                    analytics.event(name = "loan_import_success")

                    content.copy(
                        importState = ImportState.Success(result.data),
                        isLoading = false
                    )
                }

                AppResult.Failure -> {
                    analytics.event(name = "loan_import_error")

                    content.copy(
                        importState = ImportState.Error,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun resetStates() {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content
        _state.value = content.copy(
            importState = ImportState.Idle,
            exportState = ExportState.Idle
        )
    }

    private fun applyQuery() {
        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content

        val loans = filterAndSortLoansUseCase(
            loans = content.allLoans,
            isNewestFirst = content.query.sortType == MyLoansSortType.NEWEST,
            selectedTypes = content.query.types
        )

        _state.value = content.copy(loans = loans)
    }

    private fun buildContent(
        allLoans: List<Loan>,
        query: MyLoansQuery
    ): MyLoansScreenState.Content {
        val loans = filterAndSortLoansUseCase(
            loans = allLoans,
            isNewestFirst = query.sortType == MyLoansSortType.NEWEST,
            selectedTypes = query.types
        )

        return MyLoansScreenState.Content(
            allLoans = allLoans,
            loans = loans,
            query = query
        )
    }

    override fun onCleared() {
        super.onCleared()
        pendingDeleteJob?.cancel()

        if (_state.value !is MyLoansScreenState.Content)
            return

        val content = _state.value as MyLoansScreenState.Content

        content.pendingDeleteLoanForUndo?.let { loan ->
            applicationScope.launch {
                deleteLoanUseCase(loan.id)
            }
        }
    }

    private companion object {
        const val UNDO_DELAY_MS = 5000L
    }
}
