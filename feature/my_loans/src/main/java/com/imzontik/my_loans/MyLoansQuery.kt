package com.imzontik.my_loans

import com.imzontik.domain.models.enums.LoanType

data class MyLoansQuery(
    val sortType: MyLoansSortType = MyLoansSortType.NEWEST,
    val types: Set<LoanType> = emptySet()
)

enum class MyLoansSortType {
    NEWEST,
    OLDEST
}
