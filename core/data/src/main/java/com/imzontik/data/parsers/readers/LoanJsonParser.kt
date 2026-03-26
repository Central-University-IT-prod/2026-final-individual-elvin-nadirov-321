package com.imzontik.data.parsers.readers

import com.imzontik.data.dto.LoanImportDto
import com.imzontik.domain.result.AppResult
import kotlinx.serialization.json.Json

class LoanJsonParser(
    private val json: Json
) {
    fun parse(jsonString: String): AppResult<LoanImportDto> {
        return runCatching {
            AppResult.Success(json.decodeFromString<LoanImportDto>(jsonString))
        }.getOrElse {
            AppResult.Failure
        }
    }
}
