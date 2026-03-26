package com.imzontik.data.repositories

import android.content.ContentResolver
import android.net.Uri
import com.imzontik.data.mappers.toExportDto
import com.imzontik.data.mappers.toDraft
import com.imzontik.data.parsers.readers.LoanCsvParser
import com.imzontik.data.parsers.readers.LoanJsonParser
import com.imzontik.data.parsers.writers.LoanCsvWriter
import com.imzontik.data.parsers.writers.LoanJsonWriter
import com.imzontik.domain.models.enums.FileType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.drafts.LoanDraft
import com.imzontik.domain.repositories.LoanFileRepository
import com.imzontik.domain.result.AppResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStreamWriter

class LoanFileRepositoryImpl(
    private val contentResolver: ContentResolver,
    private val csvParser: LoanCsvParser,
    private val jsonParser: LoanJsonParser,
    private val csvWriter: LoanCsvWriter,
    private val jsonWriter: LoanJsonWriter
) : LoanFileRepository {
    // Сгенерировано с помощью AI
    override suspend fun exportLoan(
        loan: Loan,
        uri: Uri,
        format: FileType
    ): AppResult<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val dto = loan.toExportDto()

            contentResolver.openOutputStream(uri)?.use { stream ->
                OutputStreamWriter(stream, Charsets.UTF_8).use { writer ->
                    when (format) {
                        FileType.CSV -> {
                            csvWriter.write(
                                loan = dto,
                                out = writer
                            )
                        }

                        FileType.JSON -> {
                            jsonWriter.write(
                                loan = dto,
                                out = writer
                            )
                        }
                    }
                }
            }
        }.fold(
            onSuccess = {
                AppResult.Success(Unit)
            },
            onFailure = {
                AppResult.Failure
            }
        )
    }

    override suspend fun importLoan(
        uri: Uri
    ): AppResult<LoanDraft> = withContext(Dispatchers.IO) {
        runCatching {
            val fileContent = contentResolver.openInputStream(uri)
                ?.bufferedReader(Charsets.UTF_8)
                ?.use { reader ->
                    reader.readText()
                }?.takeIf { content ->
                    content.isNotBlank()
                } ?: return@runCatching AppResult.Failure

            val format = detectFileTypeByMime(
                mime = contentResolver.getType(uri)
            ) ?: detectFileTypeByExtension(uri.lastPathSegment)
                ?: return@runCatching AppResult.Failure

            val parseResult = when (format) {
                FileType.CSV -> csvParser.parse(fileContent)
                FileType.JSON -> jsonParser.parse(fileContent)
            }

            when (parseResult) {
                is AppResult.Success -> parseResult.data.toDraft()
                is AppResult.Failure -> AppResult.Failure
            }
        }.getOrElse {
            AppResult.Failure
        }
    }

    private fun detectFileTypeByMime(mime: String?): FileType? {
        val normalized = detectByMime(mime) ?: return null

        if (
            normalized == "application/json" ||
            normalized.endsWith("+json")
        ) {
            return FileType.JSON
        }

        if (
            normalized == "text/csv" ||
            normalized == "application/csv" ||
            normalized == "text/comma-separated-values"
        ) {
            return FileType.CSV
        }

        return null
    }

    private fun detectFileTypeByExtension(pathSegment: String?): FileType? {
        val ext = pathSegment?.substringAfterLast('.', "")?.lowercase() ?: return null
        return when (ext) {
            "json" -> FileType.JSON
            "csv" -> FileType.CSV
            else -> null
        }
    }

    private fun detectByMime(
        mime: String?
    ): String? = mime
        ?.lowercase()
        ?.trim()
        ?.takeIf {
            it.isNotBlank()
        }
}