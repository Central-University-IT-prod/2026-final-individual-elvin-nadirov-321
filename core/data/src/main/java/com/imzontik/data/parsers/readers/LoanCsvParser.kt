package com.imzontik.data.parsers.readers

import com.imzontik.data.dto.AutoDetailsImportDto
import com.imzontik.data.dto.ConsumerDetailsImportDto
import com.imzontik.data.dto.LoanImportDto
import com.imzontik.data.dto.LeasingDetailsImportDto
import com.imzontik.data.dto.MortgageDetailsImportDto
import com.imzontik.data.parsers.LoanCsvConstants
import com.imzontik.domain.result.AppResult

class LoanCsvParser {
    fun parse(csvString: String): AppResult<LoanImportDto> {
        return runCatching {
            val lines = csvString.lines().filter {
                it.isNotBlank()
            }

            if (lines.size < 2) {
                return@runCatching AppResult.Failure
            }

            val headers = lines[0].split(DELIMITER).map {
                it.trim()
            }

            val values = lines[1].split(DELIMITER).map {
                it.trim()
            }

            val map = headers.mapIndexed { index, header ->
                header to values.getOrNull(index).orEmpty()
            }.toMap()

            val loanType = map[LoanCsvConstants.TYPE]?.takeIf {
                it.isNotBlank()
            }?.uppercase() ?: return@runCatching AppResult.Failure

            val mortgageDetails = if (loanType == LoanCsvConstants.Mortgage.TYPE_NAME) {
                val address = extractValueByKey(
                    LoanCsvConstants.Mortgage.ADDRESS,
                    map
                )
                val desiredAmount = extractValueByKey(
                    LoanCsvConstants.Mortgage.DESIRED_AMOUNT,
                    map
                )
                val term = extractValueByKey(
                    LoanCsvConstants.Mortgage.TERM,
                    map
                )

                MortgageDetailsImportDto(
                    address = address,
                    desiredAmount = desiredAmount,
                    term = term
                )
            } else {
                null
            }

            val autoDetails = if (loanType == LoanCsvConstants.Auto.TYPE_NAME) {
                val carBrand = extractValueByKey(
                    LoanCsvConstants.Auto.CAR_BRAND,
                    map
                )
                val desiredAmount = extractValueByKey(
                    LoanCsvConstants.Auto.DESIRED_AMOUNT,
                    map
                )
                val term = extractValueByKey(
                    LoanCsvConstants.Auto.TERM,
                    map
                )

                AutoDetailsImportDto(
                    carBrand = carBrand,
                    desiredAmount = desiredAmount,
                    term = term
                )
            } else {
                null
            }

            val consumerDetails = if (loanType == LoanCsvConstants.Consumer.TYPE_NAME) {
                val desiredAmount = extractValueByKey(
                    LoanCsvConstants.Consumer.DESIRED_AMOUNT,
                    map
                )
                val term = extractValueByKey(
                    LoanCsvConstants.Consumer.TERM,
                    map
                )

                ConsumerDetailsImportDto(
                    desiredAmount = desiredAmount,
                    term = term
                )
            } else {
                null
            }

            val leasingDetails = if (loanType == LoanCsvConstants.Leasing.TYPE_NAME) {
                val objectType = extractValueByKey(
                    LoanCsvConstants.Leasing.OBJECT_TYPE,
                    map
                )

                val objectDescription = extractValueByKey(
                    LoanCsvConstants.Leasing.OBJECT_DESCRIPTION,
                    map
                )

                val cost = extractValueByKey(
                    LoanCsvConstants.Leasing.COST,
                    map
                )

                val advancePercent = extractValueByKey(
                    LoanCsvConstants.Leasing.ADVANCE_PERCENT,
                    map
                )

                val term = extractValueByKey(
                    LoanCsvConstants.Leasing.TERM,
                    map
                )

                LeasingDetailsImportDto(
                    objectType = objectType,
                    objectDescription = objectDescription,
                    cost = cost,
                    advancePercent = advancePercent,
                    term = term
                )
            } else {
                null
            }

            val id = extractValueByKey(
                LoanCsvConstants.ID,
                map
            )
            val firstName = extractValueByKey(
                LoanCsvConstants.FIRST_NAME,
                map
            )
            val lastName = extractValueByKey(
                LoanCsvConstants.LAST_NAME,
                map
            )
            val middleName = extractValueByKey(
                LoanCsvConstants.MIDDLE_NAME,
                map
            )
            val passportSeriesNumber = extractValueByKey(
                LoanCsvConstants.PASSPORT_SERIES_NUMBER,
                map
            )
            val passportIssuedBy = extractValueByKey(
                LoanCsvConstants.PASSPORT_ISSUED_BY,
                map
            )
            val passportIssuedDate = extractValueByKey(
                LoanCsvConstants.PASSPORT_ISSUED_DATE,
                map
            )
            val passportDeptCode = extractValueByKey(
                LoanCsvConstants.PASSPORT_DEPT_CODE,
                map
            )
            val inn = extractValueByKey(
                LoanCsvConstants.INN,
                map
            )
            val snils = extractValueByKey(
                LoanCsvConstants.SNILS,
                map
            )
            val address = extractValueByKey(
                LoanCsvConstants.ADDRESS,
                map
            )
            val email = extractValueByKey(
                LoanCsvConstants.EMAIL,
                map
            )
            val phone = extractValueByKey(
                LoanCsvConstants.PHONE,
                map
            )
            val postalCode = extractValueByKey(
                LoanCsvConstants.POSTAL_CODE,
                map
            )
            val employeerInn = extractValueByKey(
                LoanCsvConstants.EMPLOYEER_INN,
                map
            )
            val organization = extractValueByKey(
                LoanCsvConstants.ORGANIZATION,
                map
            )
            val income = extractValueByKey(
                LoanCsvConstants.INCOME,
                map
            )

            val loan = LoanImportDto(
                id = id,
                type = loanType,
                firstName = firstName,
                lastName = lastName,
                middleName = middleName,
                passportSeriesNumber = passportSeriesNumber,
                passportIssuedBy = passportIssuedBy,
                passportIssuedDate = passportIssuedDate,
                passportDeptCode = passportDeptCode,
                inn = inn,
                snils = snils,
                address = address,
                email = email,
                phone = phone,
                postalCode = postalCode,
                employeerInn = employeerInn,
                organization = organization,
                income = income,
                autoDetails = autoDetails,
                consumerDetails = consumerDetails,
                mortgageDetails = mortgageDetails,
                leasingDetails = leasingDetails
            )

            AppResult.Success(loan)
        }.getOrElse {
            AppResult.Failure
        }
    }

    private fun extractValueByKey(
        key: String,
        map: Map<String, String?>
    ) = map[key].orEmpty()
        .takeIf {
            it.isNotBlank()
        }

    private companion object {
        const val DELIMITER = ";"
    }
}
