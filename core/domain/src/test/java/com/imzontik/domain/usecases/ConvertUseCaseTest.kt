package com.imzontik.domain.usecases

import com.imzontik.domain.models.Currency
import com.imzontik.domain.models.enums.CurrencyType
import com.imzontik.domain.models.enums.RoundingType
import com.imzontik.domain.repositories.CurrencyRepository
import com.imzontik.domain.result.AppResult
import com.imzontik.domain.usecases.currencies.ConvertUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ConvertUseCaseTest {
    private lateinit var repository: CurrencyRepository
    private lateinit var useCase: ConvertUseCase

    @Before
    fun setUp() {
        repository = mockk<CurrencyRepository>()
        useCase = ConvertUseCase(repository)
    }

    @Test
    fun `invoke returns Success with converted value`() = runBlocking {
        val rub = Currency(CurrencyType.RUB, 1.0)
        val usd = Currency(CurrencyType.USD, 0.012)
        val currencies = listOf(rub, usd)

        coEvery {
            repository.getCurrencies()
        } returns AppResult.Success(currencies)

        val result = useCase(
            from = CurrencyType.RUB,
            to = CurrencyType.USD,
            value = 100.0,
            roundingType = RoundingType.NONE
        )

        assertTrue(result is AppResult.Success)
        assertEquals(1.2, (result as AppResult.Success).data, 0.0001)

        coVerify(exactly = 1) {
            repository.getCurrencies()
        }
    }

    @Test
    fun `invoke returns Failure when repository returns Failure`() = runBlocking {
        coEvery {
            repository.getCurrencies()
        } returns AppResult.Failure

        val result = useCase(
            from = CurrencyType.RUB,
            to = CurrencyType.USD,
            value = 100.0
        )

        assertTrue(result is AppResult.Failure)

        coVerify(exactly = 1) {
            repository.getCurrencies()
        }
    }

    @Test
    fun `invoke applies FLOOR rounding correctly`() = runBlocking {
        val rub = Currency(CurrencyType.RUB, 1.0)
        val usd = Currency(CurrencyType.USD, 0.012)

        coEvery {
            repository.getCurrencies()
        } returns AppResult.Success(listOf(rub, usd))

        val result = useCase(
            from = CurrencyType.RUB,
            to = CurrencyType.USD,
            value = 100.0,
            roundingType = RoundingType.FLOOR
        )

        assertTrue(result is AppResult.Success)
        assertEquals(1.0, (result as AppResult.Success).data, 0.0)

        coVerify(exactly = 1) {
            repository.getCurrencies()
        }
    }

    @Test
    fun `invoke applies CEIL rounding correctly`() = runBlocking {
        val rub = Currency(CurrencyType.RUB, 1.0)
        val usd = Currency(CurrencyType.USD, 0.012)

        coEvery {
            repository.getCurrencies()
        } returns AppResult.Success(listOf(rub, usd))

        val result = useCase(
            from = CurrencyType.RUB,
            to = CurrencyType.USD,
            value = 100.0,
            roundingType = RoundingType.CEIL
        )

        assertTrue(result is AppResult.Success)
        assertEquals(2.0, (result as AppResult.Success).data, 0.0)

        coVerify(exactly = 1) {
            repository.getCurrencies()
        }
    }
}
