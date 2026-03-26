package com.imzontik.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "leasing_details",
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
data class LeasingDetailsEntity(
    val loanId: Long,
    val objectType: String,
    val objectDescription: String,
    val cost: Long,
    val advancePercent: Int,
    val term: Int
)
