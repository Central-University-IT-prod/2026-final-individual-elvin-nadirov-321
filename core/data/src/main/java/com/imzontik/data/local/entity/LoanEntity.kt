package com.imzontik.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "loans")
data class LoanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,

    val firstName: String,
    val lastName: String,
    val middleName: String,
    val passportSeriesNumber: String,
    val passportIssuedBy: String,
    val passportIssuedDate: LocalDate,
    val passportDeptCode: String,
    val inn: String,
    val snils: String,

    val address: String,
    val email: String,
    val phone: String,
    val postalCode: String? = null,

    val employeerInn: String,
    val organization: String,
    val income: Long,

    val createdAt: LocalDate = LocalDate.now()
)
