package com.imzontik.data.repositories

import com.imzontik.data.local.dao.LoanDao
import com.imzontik.data.mappers.toDomain
import com.imzontik.data.mappers.toEntity
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.repositories.LoanRepository
import kotlinx.coroutines.flow.first

class LoanRepositoryImpl(
    private val dao: LoanDao
) : LoanRepository {
    private val cachedLoans: MutableList<Loan> = mutableListOf()

    override suspend fun getLoans(): List<Loan> {
        if (cachedLoans.isEmpty()) {
            val loans = dao.getLoans().first()
            cachedLoans += loans.map { it.toDomain() }
        }

        return cachedLoans.toList()
    }

    override suspend fun createLoan(loan: Loan) {
        val id = upsert(loan)
        cachedLoans.add(loan.copy(id = id))
    }

    override suspend fun updateLoan(loan: Loan) {
        val id = upsert(loan)
        val index = cachedLoans.indexOfFirst { it.id == id }

        if (index == -1) {
            cachedLoans.add(loan)
        } else {
            cachedLoans[index] = loan
        }
    }

    private suspend fun upsert(loan: Loan): Long {
        val id = dao.insertLoan(loan.toEntity())

        dao.deleteMortgageDetails(id)
        dao.deleteConsumerDetails(id)
        dao.deleteAutoDetails(id)
        dao.deleteLeasingDetails(id)

        loan.mortgageDetails?.let {
            dao.insertMortgageDetails(it.toEntity(id))
        }

        loan.consumerDetails?.let {
            dao.insertConsumerDetails(it.toEntity(id))
        }

        loan.autoDetails?.let { dao.insertAutoDetails(it.toEntity(id))
        }

        loan.leasingDetails?.let {
            dao.insertLeasingDetails(it.toEntity(id))
        }

        return id
    }

    override suspend fun deleteLoanById(id: Long) {
        dao.deleteLoan(id)
        cachedLoans.removeIf {
            it.id == id
        }
    }
}
