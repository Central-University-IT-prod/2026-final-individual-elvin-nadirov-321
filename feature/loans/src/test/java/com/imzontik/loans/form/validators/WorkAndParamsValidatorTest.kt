package com.imzontik.loans.form.validators

import com.imzontik.domain.models.enums.LoanType
import com.imzontik.loans.R
import com.imzontik.loans.form.TextFieldType
import com.imzontik.loans.form.states.MoneyInputState
import com.imzontik.loans.form.states.ParamsState
import com.imzontik.loans.form.states.WorkState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WorkAndParamsValidatorTest {

    @Test
    fun `isValidMoneyAmount returns true for min and max`() {
        assertTrue(WorkAndParamsValidator.isValidMoneyAmount("1"))
        assertTrue(WorkAndParamsValidator.isValidMoneyAmount("100000000"))
    }

    @Test
    fun `isValidMoneyAmount returns false for values out of range`() {
        assertFalse(WorkAndParamsValidator.isValidMoneyAmount("0.99"))
        assertFalse(WorkAndParamsValidator.isValidMoneyAmount("100000000.01"))
    }

    @Test
    fun `isValidMoneyAmount handles comma and leading comma normalization`() {
        assertTrue(WorkAndParamsValidator.isValidMoneyAmount("1,5"))
        assertFalse(WorkAndParamsValidator.isValidMoneyAmount(",5"))
    }

    @Test
    fun `isValidMoneyAmount returns false for non-numeric and blank`() {
        assertFalse(WorkAndParamsValidator.isValidMoneyAmount("abc"))
        assertFalse(WorkAndParamsValidator.isValidMoneyAmount(""))
    }

    @Test
    fun `isValidTerm returns true for boundaries`() {
        assertTrue(WorkAndParamsValidator.isValidTerm("1"))
        assertTrue(WorkAndParamsValidator.isValidTerm("360"))
    }

    @Test
    fun `isValidTerm returns false for out of range and non-numeric`() {
        assertFalse(WorkAndParamsValidator.isValidTerm("0"))
        assertFalse(WorkAndParamsValidator.isValidTerm("361"))
        assertFalse(WorkAndParamsValidator.isValidTerm("abc"))
        assertFalse(WorkAndParamsValidator.isValidTerm(""))
    }

    @Test
    fun `isValidAdvancePercent returns true for 0 100 and typical value`() {
        assertTrue(WorkAndParamsValidator.isValidAdvancePercent("0"))
        assertTrue(WorkAndParamsValidator.isValidAdvancePercent("30"))
        assertTrue(WorkAndParamsValidator.isValidAdvancePercent("100"))
    }

    @Test
    fun `isValidAdvancePercent returns false for out of range and non-numeric`() {
        assertFalse(WorkAndParamsValidator.isValidAdvancePercent("-1"))
        assertFalse(WorkAndParamsValidator.isValidAdvancePercent("101"))
        assertFalse(WorkAndParamsValidator.isValidAdvancePercent("abc"))
        assertFalse(WorkAndParamsValidator.isValidAdvancePercent(""))
    }

    @Test
    fun `isValidObjectType returns true for enum name and false for blank or unknown`() {
        assertTrue(WorkAndParamsValidator.isValidObjectType("AUTO"))
        assertFalse(WorkAndParamsValidator.isValidObjectType(""))
        assertFalse(WorkAndParamsValidator.isValidObjectType("UNKNOWN"))
    }

    @Test
    fun `isValidForNext returns false when work is invalid`() {
        val invalidWork = WorkState(
            organization = "",
            employerInn = "1234567890",
            income = MoneyInputState(amount = "1000")
        )

        assertFalse(
            WorkAndParamsValidator.isValidForNext(
                workState = invalidWork,
                paramsState = ParamsState.Credit,
                loanType = LoanType.CREDIT
            )
        )
    }

    @Test
    fun `isValidForNext returns true for CREDIT when work valid`() {
        assertTrue(
            WorkAndParamsValidator.isValidForNext(
                workState = validWorkState(),
                paramsState = ParamsState.Credit,
                loanType = LoanType.CREDIT
            )
        )
    }

    @Test
    fun `isValidForNext returns true for CONSUMER when params valid and false for wrong state type`() {
        val validConsumer = ParamsState.Consumer(
            desiredAmount = MoneyInputState(amount = "1000"),
            term = "12"
        )

        assertTrue(
            WorkAndParamsValidator.isValidForNext(
                workState = validWorkState(),
                paramsState = validConsumer,
                loanType = LoanType.CONSUMER
            )
        )

        assertFalse(
            WorkAndParamsValidator.isValidForNext(
                workState = validWorkState(),
                paramsState = ParamsState.Auto(
                    desiredAmount = MoneyInputState(amount = "1000"),
                    term = "12"
                ),
                loanType = LoanType.CONSUMER
            )
        )
    }

    @Test
    fun `isValidForNext returns false for MORTGAGE and AUTO when wrong params state type`() {
        val work = validWorkState()
        val wrongState = ParamsState.Consumer(
            desiredAmount = MoneyInputState(amount = "1000"),
            term = "12"
        )

        assertFalse(
            WorkAndParamsValidator.isValidForNext(
                workState = work,
                paramsState = wrongState,
                loanType = LoanType.MORTGAGE
            )
        )

        assertFalse(
            WorkAndParamsValidator.isValidForNext(
                workState = work,
                paramsState = wrongState,
                loanType = LoanType.AUTO
            )
        )
    }

    @Test
    fun `isValidForNext returns true for LEASING when params valid and false when leasing-specific invalid`() {
        val validLeasing = ParamsState.Leasing(
            objectType = "AUTO",
            objectDescription = "Some description",
            cost = MoneyInputState(amount = "1000"),
            advancePercent = "10",
            term = "12"
        )

        assertTrue(
            WorkAndParamsValidator.isValidForNext(
                workState = validWorkState(),
                paramsState = validLeasing,
                loanType = LoanType.LEASING
            )
        )

        val invalidLeasing = validLeasing.copy(objectType = "UNKNOWN")
        assertFalse(
            WorkAndParamsValidator.isValidForNext(
                workState = validWorkState(),
                paramsState = invalidLeasing,
                loanType = LoanType.LEASING
            )
        )
    }

    @Test
    fun `validateForUi for CREDIT returns only work errors`() {
        val work = WorkState(
            organization = "a".repeat(101),
            employerInn = "123",
            income = MoneyInputState(amount = "0")
        )

        val errors = WorkAndParamsValidator.validateForUi(
            workState = work,
            paramsState = ParamsState.Credit,
            loanType = LoanType.CREDIT
        )

        assertEquals(
            mapOf(
                TextFieldType.ORGANIZATION to R.string.loan_work_and_params_organization_max_length_error,
                TextFieldType.EMPLOYER_INN to R.string.loan_work_and_params_employeer_inn_error,
                TextFieldType.INCOME to R.string.loan_work_and_params_income_range_error
            ),
            errors
        )
    }

    @Test
    fun `validateForUi for CONSUMER includes desiredAmount and term errors`() {
        val work = WorkState(
            organization = "a".repeat(101),
            employerInn = "123",
            income = MoneyInputState(amount = "0")
        )
        val params = ParamsState.Consumer(
            desiredAmount = MoneyInputState(amount = "0"),
            term = "0"
        )

        val errors = WorkAndParamsValidator.validateForUi(
            workState = work,
            paramsState = params,
            loanType = LoanType.CONSUMER
        )

        assertEquals(
            mapOf(
                TextFieldType.ORGANIZATION to R.string.loan_work_and_params_organization_max_length_error,
                TextFieldType.EMPLOYER_INN to R.string.loan_work_and_params_employeer_inn_error,
                TextFieldType.INCOME to R.string.loan_work_and_params_income_range_error,
                TextFieldType.DESIRED_AMOUNT to R.string.loan_work_and_params_desired_amount_range_error,
                TextFieldType.TERM to R.string.loan_work_and_params_term_range_error
            ),
            errors
        )
    }

    @Test
    fun `validateForUi for LEASING includes leasing-specific errors`() {
        val work = validWorkState()
        val params = ParamsState.Leasing(
            objectType = "UNKNOWN",
            objectDescription = "a".repeat(201),
            cost = MoneyInputState(amount = "0"),
            advancePercent = "101",
            term = "361"
        )

        val errors = WorkAndParamsValidator.validateForUi(
            workState = work,
            paramsState = params,
            loanType = LoanType.LEASING
        )

        assertEquals(
            mapOf(
                TextFieldType.OBJECT_DESCRIPTION to R.string.loan_work_and_params_object_description_max_length_error,
                TextFieldType.COST to R.string.loan_work_and_params_cost_range_error,
                TextFieldType.ADVANCE_PERCENT to R.string.loan_work_and_params_advance_percent_error,
                TextFieldType.TERM to R.string.loan_work_and_params_term_range_error
            ),
            errors
        )
    }

    private fun validWorkState(): WorkState =
        WorkState(
            organization = "Org",
            employerInn = "1234567890",
            income = MoneyInputState(amount = "1000")
        )
}

