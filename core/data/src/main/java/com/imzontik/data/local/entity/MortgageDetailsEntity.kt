package com.imzontik.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "mortgage_details",
    primaryKeys = ["loanId"],
    foreignKeys = [
        ForeignKey(
            entity = LoanEntity::class,
            parentColumns = ["id"],
            childColumns = ["loanId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(
            value = ["loanId"]
        )
    ]
)
data class MortgageDetailsEntity(
    val loanId: Long,
    val address: String,
    val desiredAmount: Long,
    val term: Int
)
