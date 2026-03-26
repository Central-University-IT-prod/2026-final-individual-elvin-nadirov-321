package com.imzontik.data.mappers

import com.imzontik.data.dto.AutoDetailsImportDto
import com.imzontik.data.dto.ConsumerDetailsImportDto
import com.imzontik.data.dto.LoanImportDto
import com.imzontik.data.dto.LeasingDetailsImportDto
import com.imzontik.data.dto.MortgageDetailsImportDto
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.result.AppResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class LoanImportMapperTest {
    @Test
    fun `toDraft returns Failure when type is null`() {
        val dto = createDto(
            type = null,
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `toDraft returns Failure when type is empty`() {
        val dto = createDto(
            type = "",
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `toDraft returns Failure when type is invalid`() {
        val dto = createDto(
            type = "PROD",
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `toDraft returns Success for CONSUMER with consumerDetails`() {
        val dto = createDto(
            type = "CONSUMER",
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LoanType.CONSUMER, draft.type)
        assertEquals("100000", draft.consumerDetails?.desiredAmount)
        assertEquals("12", draft.consumerDetails?.term)
    }

    @Test
    fun `toDraft returns Success for MORTGAGE with mortgageDetails`() {
        val dto = createDto(
            type = "MORTGAGE",
            mortgageDetails = MortgageDetailsImportDto(
                address = "Moscow",
                desiredAmount = "200000",
                term = "24"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LoanType.MORTGAGE, draft.type)
        assertEquals("Moscow", draft.mortgageDetails?.address)
        assertEquals("200000", draft.mortgageDetails?.desiredAmount)
        assertEquals("24", draft.mortgageDetails?.term)
    }

    @Test
    fun `toDraft returns Success for AUTO with autoDetails`() {
        val dto = createDto(
            type = "AUTO",
            autoDetails = AutoDetailsImportDto(
                carBrand = "Toyota",
                desiredAmount = "150000",
                term = "36"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LoanType.AUTO, draft.type)
        assertEquals("Toyota", draft.autoDetails?.carBrand)
        assertEquals("150000", draft.autoDetails?.desiredAmount)
        assertEquals("36", draft.autoDetails?.term)
    }

    @Test
    fun `toDraft returns Success for LEASING with leasingDetails`() {
        val dto = createDto(
            type = "LEASING",
            leasingDetails = LeasingDetailsImportDto(
                objectType = "AUTO",
                objectDescription = "Toyota Camry",
                cost = "1000000",
                advancePercent = "30",
                term = "36"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LoanType.LEASING, draft.type)
        assertEquals("AUTO", draft.leasingDetails?.objectType)
        assertEquals("Toyota Camry", draft.leasingDetails?.objectDescription)
        assertEquals("1000000", draft.leasingDetails?.cost)
        assertEquals("30", draft.leasingDetails?.advancePercent)
        assertEquals("36", draft.leasingDetails?.term)
    }

    @Test
    fun `toDraft parses passportIssuedDate in dd dot MM dot yyyy format`() {
        val dto = createDto(
            type = "CONSUMER",
            passportIssuedDate = "15.03.2020",
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LocalDate.of(2020, 3, 15), draft.passportIssuedDate)
    }

    @Test
    fun `toDraft returns null passportIssuedDate for invalid date`() {
        val dto = createDto(
            type = "CONSUMER",
            passportIssuedDate = "invalid-date",
            consumerDetails = ConsumerDetailsImportDto("100000", "12")
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertNull(draft.passportIssuedDate)
    }

    @Test
    fun `toDraft maps lowercase type to CONSUMER`() {
        val dto = createDto(
            type = "consumer",
            consumerDetails = ConsumerDetailsImportDto(
                desiredAmount = "100000",
                term = "12"
            )
        )

        val result = dto.toDraft()
        assertTrue(result is AppResult.Success)

        val draft = (result as AppResult.Success).data
        assertEquals(LoanType.CONSUMER, draft.type)
    }

    private fun createDto(
        type: String?,
        firstName: String? = null,
        lastName: String? = null,
        passportIssuedDate: String? = null,
        consumerDetails: ConsumerDetailsImportDto? = null,
        mortgageDetails: MortgageDetailsImportDto? = null,
        autoDetails: AutoDetailsImportDto? = null,
        leasingDetails: LeasingDetailsImportDto? = null
    ) = LoanImportDto(
        id = null,
        type = type,
        firstName = firstName,
        lastName = lastName,
        middleName = null,
        passportSeriesNumber = null,
        passportIssuedBy = null,
        passportIssuedDate = passportIssuedDate,
        passportDeptCode = null,
        inn = null,
        snils = null,
        address = null,
        email = null,
        phone = null,
        postalCode = null,
        employeerInn = null,
        organization = null,
        income = null,
        autoDetails = autoDetails,
        consumerDetails = consumerDetails,
        mortgageDetails = mortgageDetails,
        leasingDetails = leasingDetails
    )
}
