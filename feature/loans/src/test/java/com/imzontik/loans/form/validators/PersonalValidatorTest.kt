package com.imzontik.loans.form.validators

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.form.states.PersonalState
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class PersonalValidatorTest {

    @Test
    fun `isValidFio returns true for 3 words`() {
        assertTrue(PersonalValidator.isValidFio("Иванов Иван Иванович"))
    }

    @Test
    fun `isValidFio returns false for less than 3 words`() {
        assertFalse(PersonalValidator.isValidFio("Иванов Иван"))
    }

    @Test
    fun `isValidFio returns false for empty`() {
        assertFalse(PersonalValidator.isValidFio(""))
        assertFalse(PersonalValidator.isValidFio("   "))
    }

    @Test
    fun `isValidFio returns false when over 100 ch ars`() {
        assertFalse(PersonalValidator.isValidFio("a".repeat(101)))
    }

    @Test
    fun `isValidFirstName returns true for non-empty up to 100 chars`() {
        assertTrue(PersonalValidator.isValidFirstName("Иван"))
        assertTrue(PersonalValidator.isValidFirstName("a".repeat(100)))
    }

    @Test
    fun `isValidFirstName returns false for empty`() {
        assertFalse(PersonalValidator.isValidFirstName(""))
    }

    @Test
    fun `isValidFirstName returns false when over 100 chars`() {
        assertFalse(PersonalValidator.isValidFirstName("a".repeat(101)))
    }

    @Test
    fun `isValidPassportSeriesNumber returns true for 10 digits`() {
        assertTrue(PersonalValidator.isValidPassportSeriesNumber("1234567890"))
    }

    @Test
    fun `isValidPassportSeriesNumber returns false for wrong length`() {
        assertFalse(PersonalValidator.isValidPassportSeriesNumber("123456789"))
        assertFalse(PersonalValidator.isValidPassportSeriesNumber("12345678901"))
        assertFalse(PersonalValidator.isValidPassportSeriesNumber(""))
    }

    @Test
    fun `isValidPassportIssuedBy returns true for non-empty`() {
        assertTrue(PersonalValidator.isValidPassportIssuedBy("ОВД"))
    }

    @Test
    fun `isValidPassportIssuedBy returns false for empty`() {
        assertFalse(PersonalValidator.isValidPassportIssuedBy(""))
    }

    @Test
    fun `isValidPassportIssuedDate returns true when not null`() {
        assertTrue(PersonalValidator.isValidPassportIssuedDate(LocalDate.of(2020, 1, 15)))
    }

    @Test
    fun `isValidPassportIssuedDate returns false when null`() {
        assertFalse(PersonalValidator.isValidPassportIssuedDate(null))
    }

    @Test
    fun `isValidPassportDeptCode returns true for 6 chars`() {
        assertTrue(PersonalValidator.isValidPassportDeptCode("123456"))
    }

    @Test
    fun `isValidPassportDeptCode returns false for wrong length`() {
        assertFalse(PersonalValidator.isValidPassportDeptCode("12345"))
        assertFalse(PersonalValidator.isValidPassportDeptCode("1234567"))
        assertFalse(PersonalValidator.isValidPassportDeptCode(""))
    }

    @Test
    fun `isValidInn returns true for 12 digits`() {
        assertTrue(PersonalValidator.isValidInn("123456789012"))
    }

    @Test
    fun `isValidInn returns false for wrong length`() {
        assertFalse(PersonalValidator.isValidInn("12345678901"))
        assertFalse(PersonalValidator.isValidInn("1234567890123"))
        assertFalse(PersonalValidator.isValidInn(""))
    }

    @Test
    fun `isValidSnils returns true for 11 chars`() {
        assertTrue(PersonalValidator.isValidSnils("12345678901"))
    }

    @Test
    fun `isValidSnils returns false for wrong length`() {
        assertFalse(PersonalValidator.isValidSnils("1234567890"))
        assertFalse(PersonalValidator.isValidSnils("123456789012"))
        assertFalse(PersonalValidator.isValidSnils(""))
    }

    @Test
    fun `isValidForNext returns true when all fields valid for CONSUMER`() {
        val state = PersonalState(
            lastName = "Иванов",
            firstName = "Иван",
            middleName = "Иванович",
            passportSeriesNumber = "1234567890",
            passportIssuedBy = "ОВД",
            passportIssuedDate = LocalDate.of(2020, 1, 15),
            passportDeptCode = "123456",
            inn = "123456789012",
            snils = "12345678901"
        )

        assertTrue(PersonalValidator.isValidForNext(state, LoanType.CONSUMER))
    }

    @Test
    fun `isValidForNext returns false when passport invalid`() {
        val state = PersonalState(
            lastName = "Иванов",
            firstName = "Иван",
            middleName = "Иванович",
            passportSeriesNumber = "123",
            passportIssuedBy = "ОВД",
            passportIssuedDate = LocalDate.of(2020, 1, 15),
            passportDeptCode = "123456",
            inn = "123456789012",
            snils = "12345678901"
        )

        assertFalse(PersonalValidator.isValidForNext(state, LoanType.CONSUMER))
    }

    @Test
    fun `isValidForNext returns true for AUTO when firstName lastName middleName valid`() {
        val state = PersonalState(
            lastName = "Иванов",
            firstName = "Иван",
            middleName = "Иванович",
            passportSeriesNumber = "1234567890",
            passportIssuedBy = "ОВД",
            passportIssuedDate = LocalDate.of(2020, 1, 15),
            passportDeptCode = "123456",
            inn = "123456789012",
            snils = "12345678901"
        )

        assertTrue(PersonalValidator.isValidForNext(state, LoanType.AUTO))
    }
}
