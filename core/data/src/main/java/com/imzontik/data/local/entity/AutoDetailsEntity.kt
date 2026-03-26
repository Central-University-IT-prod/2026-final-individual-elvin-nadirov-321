package com.imzontik.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "auto_details",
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
data class AutoDetailsEntity(
    val loanId: Long,
    val carBrand: String,
    val desiredAmount: Long,
    val term: Int
)
