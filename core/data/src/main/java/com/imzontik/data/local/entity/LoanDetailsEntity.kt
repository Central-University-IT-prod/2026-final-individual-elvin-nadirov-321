package com.imzontik.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class LoanDetailsEntity(
    @Embedded
    val loan: LoanEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "loanId",
        entity = MortgageDetailsEntity::class
    )
    val mortgage: MortgageDetailsEntity?,

    @Relation(
        parentColumn = "id",
        entityColumn = "loanId",
        entity = AutoDetailsEntity::class
    )
    val auto: AutoDetailsEntity?,

    @Relation(
        parentColumn = "id",
        entityColumn = "loanId",
        entity = ConsumerDetailsEntity::class
    )
    val consumer: ConsumerDetailsEntity?,

    @Relation(
        parentColumn = "id",
        entityColumn = "loanId",
        entity = LeasingDetailsEntity::class
    )
    val leasing: LeasingDetailsEntity?
)
