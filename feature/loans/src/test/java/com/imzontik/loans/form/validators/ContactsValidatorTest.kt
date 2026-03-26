package com.imzontik.loans.form.validators

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContactsValidatorTest {

    @Test
    fun `isValidPhoneNumber returns true for 10 digits`() {
        assertTrue(ContactsValidator.isValidPhoneNumber("1234567890"))
    }

    @Test
    fun `isValidPhoneNumber returns false for wrong length`() {
        assertFalse(ContactsValidator.isValidPhoneNumber("123456789"))
        assertFalse(ContactsValidator.isValidPhoneNumber(""))
    }

    @Test
    fun `isValidPostalCode returns true for 6 digits`() {
        assertTrue(ContactsValidator.isValidPostalCode("123456"))
    }

    @Test
    fun `isValidPostalCode returns false for null`() {
        assertFalse(ContactsValidator.isValidPostalCode(null))
    }

    @Test
    fun `isValidPostalCode returns false for wrong length`() {
        assertFalse(ContactsValidator.isValidPostalCode(""))
        assertFalse(ContactsValidator.isValidPostalCode("12345"))
    }
}
