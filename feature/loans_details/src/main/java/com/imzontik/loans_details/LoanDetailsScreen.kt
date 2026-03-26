package com.imzontik.loans_details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.imzontik.designkit.components.buttons.DesignKitOutlineButton
import com.imzontik.designkit.theme.DesignKitTheme
import com.imzontik.designkit.transformations.DepartmentCodeVisualTransformation
import com.imzontik.designkit.transformations.PassportVisualTransformation
import com.imzontik.designkit.transformations.PhoneVisualTransformation
import com.imzontik.designkit.transformations.SnilsVisualTransformation
import com.imzontik.domain.models.enums.ApprovalProbability
import com.imzontik.domain.models.enums.LoanType
import com.imzontik.domain.models.loans.Loan
import com.imzontik.domain.models.loans.extensions.desiredAmount
import com.imzontik.domain.models.loans.extensions.fullName
import com.imzontik.domain.models.loans.extensions.term
import com.imzontik.loans_details.components.ComparisonCard
import com.imzontik.loans_details.components.LoanDetailsCard
import com.imzontik.loans_details.components.ShimmerCard
import com.imzontik.ui.loans.mappers.toUi
import java.time.format.DateTimeFormatter

private val ProbabilityHighColor = Color(0xFF22C55E)
private val ProbabilityMediumColor = Color(0xFFEAB308)
private val ProbabilityLowColor = Color(0xFFEA3D08)

private val DefaultDateFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd.MM.yyyy")

@Composable
fun LoanDetailsScreen(
    viewModel: LoanDetailsViewModel,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    when (val state = state) {
        is LoanDetailsScreenState.Loading -> {
            Loading(
                modifier = modifier,
                onBackClicked = onBackClicked
            )
        }

        is LoanDetailsScreenState.Content -> {
            Content(
                modifier = modifier,
                loan = state.loan,
                probability = state.probability,
                sameLoans = state.sameLoans,
                onBackClicked = onBackClicked
            )
        }
    }
}

@Composable
private fun Content(
    loan: Loan,
    probability: ConfirmationProbability,
    sameLoans: List<Loan>,
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val emptyValue = stringResource(R.string.loan_details_empty_value)
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(DesignKitTheme.paddings.screen),
        verticalArrangement = Arrangement.spacedBy(DesignKitTheme.space.dp12)
    ) {
        Header()

        if (loan.type != LoanType.CREDIT) {
            ProbabilitySection(
                probability = probability
            )
        }

        LoanDetailsCard(
            title = stringResource(R.string.loan_details_section_application),
            rows = buildApplicationRows(
                loanTypeName = stringResource(loan.type.toUi().nameResId)
            )
        )

        LoanDetailsCard(
            title = stringResource(R.string.loan_details_section_personal),
            rows = buildPersonalRows(loan)
        )

        LoanDetailsCard(
            title = stringResource(R.string.loan_details_section_contacts),
            rows = buildContactsRows(loan)
        )

        LoanDetailsCard(
            title = stringResource(R.string.loan_details_section_work),
            rows = buildWorkRows(loan)
        )

        LoanDetailsCard(
            title = stringResource(R.string.loan_details_section_params),
            rows = buildParamsRows(
                loan = loan,
                emptyValue = emptyValue,
                getString = context::getString
            )
        )

        ComparisonSection(
            loan = loan,
            sameLoans = sameLoans,
            emptyValue = emptyValue
        )

        BackButton(onClick = onBackClicked)

        Spacer(modifier = Modifier.height(DesignKitTheme.paddings.screenBottom))
    }
}

@Composable
private fun ProbabilitySection(
    probability: ConfirmationProbability
) {
    val (valueResId, color) = when (probability) {
        ApprovalProbability.HIGH -> {
            R.string.loan_details_probability_high to ProbabilityHighColor
        }

        ApprovalProbability.MEDIUM -> {
            R.string.loan_details_probability_medium to ProbabilityMediumColor
        }

        ApprovalProbability.LOW -> {
            R.string.loan_details_probability_low to ProbabilityLowColor
        }

        ApprovalProbability.NONE -> return
    }

    LoanDetailsCard(
        title = stringResource(R.string.loan_details_field_probability),
        rows = listOf(
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_level,
                value = stringResource(valueResId),
                valueColor = color
            )
        )
    )
}

@Composable
private fun ComparisonSection(
    loan: Loan,
    sameLoans: List<Loan>,
    emptyValue: String
) {
    val title = stringResource(R.string.loan_details_comparison_title)

    if (sameLoans.isEmpty()) {
        LoanDetailsCard(
            title = title,
            rows = listOf(
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_comparison_info,
                    value = stringResource(R.string.loan_details_comparison_empty)
                )
            )
        )
    } else {
        val context = LocalContext.current
        val rows = buildComparisonRows(
            loan = loan,
            sameLoans = sameLoans,
            emptyValue = emptyValue,
            getTermFormatted = {
                context.getString(R.string.term_months_format, it)
            }
        )
        ComparisonCard(
            title = title,
            rows = rows
        )
    }
}

private fun buildComparisonRows(
    loan: Loan,
    sameLoans: List<Loan>,
    emptyValue: String,
    getTermFormatted: (Int) -> String
): List<ComparisonRow> {
    val rows = mutableListOf<ComparisonRow>()

    val income = "${loan.income} RUB"
    val incomeValues = sameLoans
        .map {
            it.income
        }.filter {
            it > 0
        }

    val incomeAvg = if (incomeValues.isEmpty()) {
        emptyValue
    } else {
        "${incomeValues.average().toLong()} RUB"
    }

    rows += ComparisonRow(
        labelResId = R.string.loan_details_field_income,
        yourValue = income,
        averageValue = incomeAvg
    )

    if (loan.type != LoanType.CREDIT) {
        val desiredAmout = loan.desiredAmount().let { amount ->
            if (amount > 0) {
                "$amount RUB"
            } else {
                emptyValue
            }
        }

        val desiredAmountValues = sameLoans
            .map {
                it.desiredAmount()
            }.filter {
                it > 0
            }

        val desiredAmountAvg = if (desiredAmountValues.isEmpty()) {
            emptyValue
        } else {
            "${desiredAmountValues.average().toLong()} RUB"
        }

        rows += ComparisonRow(
            labelResId = R.string.loan_details_field_desired_amount,
            yourValue = desiredAmout,
            averageValue = desiredAmountAvg
        )

        val term = loan.term()
            ?.let {
                if (it > 0) getTermFormatted(it) else emptyValue
            } ?: emptyValue

        val termValues = sameLoans
            .mapNotNull {
                it.term()
            }.filter {
                it > 0
            }

        val termAvg = if (termValues.isEmpty()) {
            emptyValue
        } else {
            getTermFormatted(termValues.average().toLong().toInt())
        }

        rows += ComparisonRow(
            labelResId = R.string.loan_details_field_term,
            yourValue = term,
            averageValue = termAvg
        )
    }

    return rows
}

@Composable
private fun Loading(
    modifier: Modifier,
    onBackClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(DesignKitTheme.paddings.screen)
    ) {
        Header()

        repeat(4) {
            ShimmerCard()
            Spacer(modifier = Modifier.height(DesignKitTheme.space.dp16))
        }

        BackButton(onClick = onBackClicked)
    }
}

@Composable
private fun BackButton(onClick: () -> Unit) {
    DesignKitOutlineButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Text(
            text = stringResource(R.string.loan_details_back)
        )
    }
}

@Composable
private fun Header() {
    Text(
        text = stringResource(R.string.loan_details_title),
        style = DesignKitTheme.typography.displayMedium
    )

    Spacer(modifier = Modifier.height(DesignKitTheme.space.dp24))
}

private fun buildApplicationRows(loanTypeName: String): List<LoanDetailsRowItem> {
    return listOf(
        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_loan_type,
            value = loanTypeName
        )
    )
}

private fun buildPersonalRows(loan: Loan): List<LoanDetailsRowItem> {
    val issuedDate = loan.passportIssuedDate.format(DefaultDateFormatter)
    val rows = mutableListOf<LoanDetailsRowItem>()

    val snils = SnilsVisualTransformation().filter(
        AnnotatedString(loan.snils)
    ).text.text

    val deptCode = DepartmentCodeVisualTransformation().filter(
        AnnotatedString(loan.passportDeptCode)
    ).text.text

    val passportSeriesNumber = PassportVisualTransformation().filter(
        AnnotatedString(loan.passportSeriesNumber)
    ).text.text

    if (loan.type == LoanType.AUTO) {
        rows += LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_last_name,
            value = loan.lastName
        )

        rows += LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_first_name,
            value = loan.firstName
        )

        rows += LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_middle_name,
            value = loan.middleName
        )
    } else {
        rows += LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_full_name,
            value = loan.fullName()
        )
    }

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_passport_series_number,
        value = passportSeriesNumber
    )

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_passport_issued_by,
        value = loan.passportIssuedBy
    )

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_passport_issued_date,
        value = issuedDate
    )

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_passport_dept_code,
        value = deptCode
    )

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_inn,
        value = loan.inn
    )

    rows += LoanDetailsRowItem(
        labelResId = R.string.loan_details_field_snils,
        value = snils
    )

    return rows
}

private fun buildContactsRows(loan: Loan): List<LoanDetailsRowItem> {
    val phone = PhoneVisualTransformation().filter(
        AnnotatedString(loan.phone)
    ).text.text

    return listOf(
        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_address,
            value = loan.address
        ),

        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_email,
            value = loan.email
        ),

        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_phone,
            value = phone
        ),

        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_postal_code,
            value = loan.postalCode
        )
    )
}

private fun buildWorkRows(loan: Loan): List<LoanDetailsRowItem> {
    val income = "${loan.income} RUB"

    return listOf(
        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_organization,
            value = loan.organization
        ),
        LoanDetailsRowItem(
            labelResId = R.string.loan_details_field_income,
            value = income
        )
    )
}

private fun buildParamsRows(
    loan: Loan,
    emptyValue: String,
    getString: (Int) -> String
): List<LoanDetailsRowItem> {
    val desiredAmount = "${loan.desiredAmount()} RUB"
    val term = loan.term()

    return when (loan.type) {
        LoanType.CONSUMER -> listOf(
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_desired_amount,
                value = desiredAmount
            ),
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_term,
                value = term?.toString()
            )
        )

        LoanType.MORTGAGE -> listOf(
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_object_address,
                value = loan.mortgageDetails?.address
            ),
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_mortgage_desired_amount,
                value = desiredAmount
            ),
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_term,
                value = term?.toString()
            )
        )

        LoanType.AUTO -> listOf(
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_car_brand,
                value = loan.autoDetails?.carBrand
            ),
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_desired_amount,
                value = desiredAmount
            ),
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_term,
                value = term?.toString()
            )
        )

        LoanType.LEASING -> {
            val details = loan.leasingDetails ?: return emptyList()

            listOf(
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_object_type,
                    value = getString(details.objectType.toUi().nameResId)
                ),
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_object_description,
                    value = details.objectDescription.ifEmpty {
                        emptyValue
                    }
                ),
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_cost,
                    value = "${details.cost} RUB"
                ),
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_advance_percent,
                    value = "${details.advancePercent}%"
                ),
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_financing_amount,
                    value = desiredAmount
                ),
                LoanDetailsRowItem(
                    labelResId = R.string.loan_details_field_term,
                    value = term?.toString()
                )
            )
        }

        LoanType.CREDIT -> listOf(
            LoanDetailsRowItem(
                labelResId = R.string.loan_details_field_no_extra_params,
                value = emptyValue
            )
        )
    }
}
