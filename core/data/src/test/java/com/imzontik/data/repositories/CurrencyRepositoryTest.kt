package com.imzontik.data.repositories

import com.imzontik.data.remote.api.services.CurrencyApiService
import com.imzontik.data.remote.dto.responses.RatesResponse
import com.imzontik.domain.models.Currency
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.result.AppResult
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CurrencyRepositoryTest {
    private lateinit var service: CurrencyApiService
    private lateinit var repository: CurrencyRepositoryImpl

    @Before
    fun setUp() {
        service = mockk<CurrencyApiService>()
        repository = CurrencyRepositoryImpl(service)
    }

    @Test
    fun `getCurrencies returns Success with mapped currencies`() = runBlocking {
        val rates = createRatesResponse(
            "RUB" to 100.0,
            "USD" to 1.0
        )

        coEvery {
            service.getRates()
        } returns rates

        val result = repository.getCurrencies()
        assertTrue(result is AppResult.Success)

        val currencies = (result as AppResult.Success).data
        assertEquals(2, currencies.size)
        assertEquals(
            Currency(
                type = CurrencyType.RUB,
                value = 100.0
            ),
            currencies[0]
        )
        assertEquals(
            Currency(
                type = CurrencyType.USD,
                value = 1.0
            ),
            currencies[1]
        )
    }

    @Test
    fun `getCurrencies filters out unknown currency types`() = runBlocking {
        val rates = createRatesResponse(
            "RUB" to 100.0,
            "PROD_COIN" to 1256789.0
        )

        coEvery {
            service.getRates()
        } returns rates

        val result = repository.getCurrencies()
        assertTrue(result is AppResult.Success)

        val currencies = (result as AppResult.Success).data
        assertEquals(1, currencies.size)
        assertEquals(
            Currency(
                type = CurrencyType.RUB,
                value = 100.0
            ),
            currencies[0]
        )
    }

    @Test
    fun `getCurrencies returns Failure when service throws`() = runBlocking {
        coEvery {
            service.getRates()
        } throws RuntimeException()

        val result = repository.getCurrencies()
        assertTrue(result is AppResult.Failure)
    }

    @Test
    fun `getCurrencies uses cache on second call`() = runBlocking {
        val rates = createRatesResponse(
            "RUB" to 100.0,
            "USD" to 1.0
        )

        coEvery {
            service.getRates()
        } returns rates

        repository.getCurrencies()
        repository.getCurrencies()

        coVerify(exactly = 1) {
            service.getRates()
        }
    }

    private fun createRatesResponse(vararg pairs: Pair<String, Double>) =
        RatesResponse(mapOf(*pairs))

}
