package com.imzontik.my_loans.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.imzontik.designkit.components.buttons.DesignKitIconButton
import com.imzontik.my_loans.R

@Composable
fun ImportLoanFab(
    onImport: (Uri) -> Unit,
    modifier: Modifier = Modifier
) {
    val openDocumentLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let(onImport)
    }

    val onClick = {
        openDocumentLauncher.launch(arrayOf("*/*"))
    }

    DesignKitIconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = Icons.Outlined.Add,
            contentDescription = stringResource(R.string.my_loans_import_action)
        )
    }
}
