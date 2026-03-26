package com.imzontik.data.parsers.writers

import com.imzontik.data.dto.LoanExportDto
import com.imzontik.data.parsers.LoanCsvConstants

class LoanCsvWriter {
    fun write(
        loan: LoanExportDto,
        out: Appendable
    ) {
        val values = mutableListOf(
            LoanCsvConstants.ID,
            LoanCsvConstants.TYPE,
            LoanCsvConstants.FIRST_NAME,
            LoanCsvConstants.LAST_NAME,
            LoanCsvConstants.MIDDLE_NAME,
            LoanCsvConstants.PASSPORT_SERIES_NUMBER,
            LoanCsvConstants.PASSPORT_ISSUED_BY,
            LoanCsvConstants.PASSPORT_ISSUED_DATE,
            LoanCsvConstants.PASSPORT_DEPT_CODE,
            LoanCsvConstants.INN,
            LoanCsvConstants.SNILS,
            LoanCsvConstants.ADDRESS,
            LoanCsvConstants.EMAIL,
            LoanCsvConstants.PHONE,
            LoanCsvConstants.EMPLOYEER_INN,
            LoanCsvConstants.ORGANIZATION,
            LoanCsvConstants.INCOME
        )

        val row = mutableListOf(
            loan.id,
            loan.type,
            loan.firstName,
            loan.lastName,
            loan.middleName,
            loan.passportSeriesNumber,
            loan.passportIssuedBy,
            loan.passportIssuedDate,
            loan.passportDeptCode,
            loan.inn,
            loan.snils,
            loan.address,
            loan.email,
            loan.phone,
            loan.employeerInn,
            loan.organization,
            loan.income
        )

        loan.postalCode?.let {
            values += LoanCsvConstants.POSTAL_CODE
            row += it
        }

        loan.autoDetails?.let { details ->
            values += listOf(
                LoanCsvConstants.Auto.CAR_BRAND,
                LoanCsvConstants.Auto.DESIRED_AMOUNT,
                LoanCsvConstants.Auto.TERM
            )

            row += listOf(
                details.carBrand,
                details.desiredAmount,
                details.term
            )
        }

        loan.mortgageDetails?.let { details ->
            values += listOf(
                LoanCsvConstants.Mortgage.ADDRESS,
                LoanCsvConstants.Mortgage.DESIRED_AMOUNT,
                LoanCsvConstants.Mortgage.TERM
            )

            row += listOf(
                details.address,
                details.desiredAmount,
                details.term
            )
        }

        loan.consumerDetails?.let { details ->
            values += listOf(
                LoanCsvConstants.Consumer.DESIRED_AMOUNT,
                LoanCsvConstants.Consumer.TERM
            )

            row += listOf(
                details.desiredAmount,
                details.term
            )
        }

        loan.leasingDetails?.let { details ->
            values += listOf(
                LoanCsvConstants.Leasing.OBJECT_TYPE,
                LoanCsvConstants.Leasing.OBJECT_DESCRIPTION,
                LoanCsvConstants.Leasing.COST,
                LoanCsvConstants.Leasing.ADVANCE_PERCENT,
                LoanCsvConstants.Leasing.TERM
            )

            row += listOf(
                details.objectType,
                details.objectDescription,
                details.cost,
                details.advancePercent,
                details.term
            )
        }

        out.append(values.joinToString(DELIMITER))
            .append("\n")
            .append(row.joinToString(DELIMITER))
            .append("\n")
    }

    private companion object {
        const val DELIMITER = ";"
    }
}