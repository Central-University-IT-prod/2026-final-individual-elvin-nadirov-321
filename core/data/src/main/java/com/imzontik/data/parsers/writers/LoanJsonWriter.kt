package com.imzontik.data.parsers.writers

import com.imzontik.data.dto.LoanExportDto
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class LoanJsonWriter(
    private val json: Json
) {
    fun write(
        loan: LoanExportDto,
        out: Appendable
    ) {
        out.append(json.encodeToString(loan))
    }
}