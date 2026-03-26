package com.imzontik.data.readers

import com.imzontik.data.parsers.readers.LoanJsonParser
import com.imzontik.domain.result.AppResult
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

// Все JSON переменные сгенерированы с помощью AI
class LoanJsonParserTest {
    private lateinit var parser: LoanJsonParser

    @Before
    fun setUp() {
        val json = Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }

        parser = LoanJsonParser(json)
    }

    @Test
    fun `parse returns Failure when empty string`() {
        val result = parser.parse("")

        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `parse returns Failure when invalid JSON`() {
        val result = parser.parse("{ prod }")

        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `parse returns Success for valid CONSUMER JSON`() {
        val json = """
            {"type":"CONSUMER","consumerDetails":{"desiredAmount":"100000","term":"12"}}
        """.trimIndent()
        val result = parser.parse(json)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("CONSUMER", dto.type)
        assertEquals("100000", dto.consumerDetails?.desiredAmount)
        assertEquals("12", dto.consumerDetails?.term)
    }

    @Test
    fun `parse returns Success for valid MORTGAGE JSON`() {
        val json = """
            {"type":"MORTGAGE","mortgageDetails":{"address":"Moscow","desiredAmount":"200000","term":"24"}}
        """.trimIndent()
        val result = parser.parse(json)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("MORTGAGE", dto.type)
        assertEquals("Moscow", dto.mortgageDetails?.address)
        assertEquals("200000", dto.mortgageDetails?.desiredAmount)
        assertEquals("24", dto.mortgageDetails?.term)
    }

    @Test
    fun `parse returns Success for valid AUTO JSON`() {
        val json = """
            {"type":"AUTO","autoDetails":{"carBrand":"Toyota","desiredAmount":"150000","term":"36"}}
        """.trimIndent()
        val result = parser.parse(json)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("AUTO", dto.type)
        assertEquals("Toyota", dto.autoDetails?.carBrand)
        assertEquals("150000", dto.autoDetails?.desiredAmount)
        assertEquals("36", dto.autoDetails?.term)
    }

    @Test
    fun `parse returns Success for valid LEASING JSON`() {
        val json = """
            {"type":"LEASING","leasingDetails":{"objectType":"AUTO","objectDescription":"Toyota Camry","cost":"1000000","advancePercent":"30","term":"36"}}
        """.trimIndent()
        val result = parser.parse(json)

        assertTrue(result is AppResult.Success)
        val dto = (result as AppResult.Success).data

        assertEquals("LEASING", dto.type)
        assertEquals("AUTO", dto.leasingDetails?.objectType)
        assertEquals("Toyota Camry", dto.leasingDetails?.objectDescription)
        assertEquals("1000000", dto.leasingDetails?.cost)
        assertEquals("30", dto.leasingDetails?.advancePercent)
        assertEquals("36", dto.leasingDetails?.term)
    }
}
