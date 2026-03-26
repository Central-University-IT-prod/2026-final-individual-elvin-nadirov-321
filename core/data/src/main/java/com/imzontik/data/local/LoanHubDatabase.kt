package com.imzontik.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.imzontik.data.local.converters.LocalDateConverter
import com.imzontik.data.local.dao.LoanDao
import com.imzontik.data.local.entity.AutoDetailsEntity
import com.imzontik.data.local.entity.ConsumerDetailsEntity
import com.imzontik.data.local.entity.LeasingDetailsEntity
import com.imzontik.data.local.entity.LoanEntity
import com.imzontik.data.local.entity.MortgageDetailsEntity

@Database(
    entities = [
        LoanEntity::class,
        MortgageDetailsEntity::class,
        AutoDetailsEntity::class,
        ConsumerDetailsEntity::class,
        LeasingDetailsEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(LocalDateConverter::class)
abstract class LoanHubDatabase : RoomDatabase() {
    abstract fun loanDao(): LoanDao

    companion object {
        private const val DATABASE_NAME = "loan_hub_db"

        @Volatile
        private var INSTANCE: LoanHubDatabase? = null

        fun getInstance(context: Context): LoanHubDatabase {
            INSTANCE?.let {
                return it
            }

            synchronized(this) {
                INSTANCE?.let {
                    return it
                }

                val database = Room.databaseBuilder(
                    context = context.applicationContext,
                    klass = LoanHubDatabase::class.java,
                    name = DATABASE_NAME
                ).build()

                INSTANCE = database
                return database
            }
        }
    }
}