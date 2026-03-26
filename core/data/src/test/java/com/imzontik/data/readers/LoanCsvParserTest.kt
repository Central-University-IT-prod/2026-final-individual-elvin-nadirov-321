package com.imzontik.data.readers

import com.imzontik.data.parsers.readers.LoanCsvParser
import com.imzontik.data.parsers.writers.LoanCsvWriter
import com.imzontik.data.dto.LoanExportDto
import com.imzontik.data.dto.LeasingDetailsExportDto
import com.imzontik.domain.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoanCsvParserTest {
    private lateinit var parser: LoanCsvParser
    private lateinit var writer: LoanCsvWriter

    @Before
    fun setUp() {
        parser = LoanCsvParser()
        writer = LoanCsvWriter()
    }

    @Test
    fun `parse returns Failure when empty string`() {
        val csv = ""
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `parse returns Failure when single line`() {
        val csv = "TYPE;desired_amount;term"
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `parse returns Failure when type is blank`() {
        val csv = """
            type;desired_amount;term
            ;100000;12
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `parse returns Success for valid CONSUMER CSV`() {
        val csv = """
            type;desired_amount;term
            CONSUMER;100000;12
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("CONSUMER", dto.type)
        assertEquals("100000", dto.consumerDetails?.desiredAmount)
        assertEquals("12", dto.consumerDetails?.term)
    }

    @Test
    fun `parse returns Success for valid MORTGAGE CSV`() {
        val csv = """
            type;object_address;desired_amount;term
            MORTGAGE;Moscow;200000;24
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("MORTGAGE", dto.type)
        assertEquals("Moscow", dto.mortgageDetails?.address)
        assertEquals("200000", dto.mortgageDetails?.desiredAmount)
        assertEquals("24", dto.mortgageDetails?.term)
    }

    @Test
    fun `parse returns Success for valid AUTO CSV`() {
        val csv = """
            type;car_brand;desired_amount;term
            AUTO;Toyota;150000;36
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("AUTO", dto.type)
        assertEquals("Toyota", dto.autoDetails?.carBrand)
        assertEquals("150000", dto.autoDetails?.desiredAmount)
        assertEquals("36", dto.autoDetails?.term)
    }

    @Test
    fun `parse returns Success for valid LEASING CSV`() {
        val csv = """
            type;object_type;object_description;cost;advance_percent;term
            LEASING;AUTO;Toyota Camry;1000000;30;36
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("LEASING", dto.type)
        assertEquals("AUTO", dto.leasingDetails?.objectType)
        assertEquals("Toyota Camry", dto.leasingDetails?.objectDescription)
        assertEquals("1000000", dto.leasingDetails?.cost)
        assertEquals("30", dto.leasingDetails?.advancePercent)
        assertEquals("36", dto.leasingDetails?.term)
    }

    @Test
    fun `parse maps lowercase type to CONSUMER`() {
        val csv = """
            type;desired_amount;term
            consumer;50000;12
        """.trimIndent()
        val result = parser.parse(csv)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("CONSUMER", dto.type)
        assertEquals("50000", dto.consumerDetails?.desiredAmount)
        assertEquals("12", dto.consumerDetails?.term)
    }

    @Test
    fun `write then parse preserves base fields for LEASING`() {
        val dto = LoanExportDto(
            id = "1",
            type = "LEASING",
            firstName = "John",
            lastName = "Doe",
            middleName = "Smith",
            passportSeriesNumber = "1234567890",
            passportIssuedBy = "OVD",
            passportIssuedDate = "15.01.2023",
            passportDeptCode = "123456",
            inn = "123456789012",
            snils = "12345678901",
            address = "Moscow",
            email = "john@example.com",
            phone = "12345678901",
            postalCode = null,
            employeerInn = "1234567890",
            organization = "Org",
            income = "5000",
            leasingDetails = LeasingDetailsExportDto(
                objectType = "AUTO",
                objectDescription = "Toyota Camry",
                cost = "1000000",
                advancePercent = "30",
                term = "36"
            )
        )

        val out = StringBuilder()
        writer.write(dto, out)

        val result = parser.parse(out.toString())
        assertTrue(result is AppResult.Success)

        val parsed = (result as AppResult.Success).data
        assertEquals("LEASING", parsed.type)
        assertEquals("Moscow", parsed.address)
        assertEquals("john@example.com", parsed.email)
        assertEquals("12345678901", parsed.phone)
        assertEquals("5000", parsed.income)

        assertEquals("AUTO", parsed.leasingDetails?.objectType)
        assertEquals("Toyota Camry", parsed.leasingDetails?.objectDescription)
        assertEquals("1000000", parsed.leasingDetails?.cost)
        assertEquals("30", parsed.leasingDetails?.advancePercent)
        assertEquals("36", parsed.leasingDetails?.term)
    }
}
