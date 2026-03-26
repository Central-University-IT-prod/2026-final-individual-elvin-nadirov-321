package com.imzontik.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LoanDetailsEntity
import com.imzontik.data.local.entity.LoanEntity
import com.imzontik.data.local.entity.LeasingDetailsEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoan(loan: LoanEntity): Long

    @Insert
    suspend fun insertMortgageDetails(details: MortgageDetailsEntity)

    @Insert
    suspend fun insertConsumerDetails(details: ConsumerDetailsEntity)

    @Insert
    suspend fun insertAutoDetails(details: AutoDetailsEntity)

    @Insert
    suspend fun insertLeasingDetails(details: LeasingDetailsEntity)

    @Query("DELETE FROM mortgage_details WHERE loanId = :loanId")
    suspend fun deleteMortgageDetails(loanId: Long)

    @Query("DELETE FROM consumers_details WHERE loanId = :loanId")
    suspend fun deleteConsumerDetails(loanId: Long)

    @Query("DELETE FROM auto_details WHERE loanId = :loanId")
    suspend fun deleteAutoDetails(loanId: Long)

    @Query("DELETE FROM leasing_details WHERE loanId = :loanId")
    suspend fun deleteLeasingDetails(loanId: Long)

    @Transaction
    @Query("SELECT * FROM loans")
    fun getLoans(): Flow<List<LoanDetailsEntity>>

    @Query("DELETE FROM loans WHERE id = :id")
    suspend fun deleteLoan(id: Long)
}