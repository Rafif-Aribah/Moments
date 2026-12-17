package com.example.moments.feature.wallet.presentation.widget

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.moments.core.components.CustomButton
import com.example.moments.core.components.CustomField
import com.example.moments.core.state.CustomState
import com.example.moments.feature.wallet.models.Bank
import com.example.moments.feature.wallet.presentation.wallet.WalletViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalWalletWidget(
    onDismiss: () -> Unit,
    vm: WalletViewModel = koinViewModel()
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val state by vm.state.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    var accountName by remember { mutableStateOf("") }
    var initialBalance by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    var selectedBank by remember { mutableStateOf<Bank?>(null) }

    val balanceValue = initialBalance.toLongOrNull()
    val canSave = selectedBank != null && accountName.isNotBlank() && code.length == 4 && balanceValue != null

    fun closeWithAnimation(afterClose: () -> Unit = {}) {
        scope.launch { sheetState.hide() }.invokeOnCompletion {
            if (!sheetState.isVisible) {
                onDismiss()
                afterClose()
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    ) {
        val focusManager = LocalFocusManager.current
        val keyboard = LocalSoftwareKeyboardController.current

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .pointerInput(Unit) {
                    detectTapGestures {
                        focusManager.clearFocus()
                        keyboard?.hide()
                    }
                }
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        )
        {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Add Bank Account",
                        fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.3).sp, lineHeight = 24.sp
                    )
                    Text(
                        "Link your bank account to add new wallet",
                        fontSize = 13.sp, fontWeight = FontWeight.Normal,
                        lineHeight = 18.sp, color = MaterialTheme.colorScheme.secondary
                    )
                }
                IconButton(
                    onClick = { closeWithAnimation() },
                    modifier = Modifier.padding(6.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Icon(Icons.Outlined.Close, null)
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "Select Bank", fontSize = 12.sp, fontWeight = FontWeight.Medium,
                     lineHeight = 16.sp, modifier = Modifier.align(Alignment.Start))
                when(val s = state) {
                    is CustomState.Success -> {
                        CustomField(
                            value = query,
                            onValueChange = { query = it },
                            modifier = Modifier.fillMaxWidth(),
                            hint = "Search Bank",
                        )
                        BankPickerWidget(s.result.banks, query, selectedBank) {
                            selectedBank = it
                            focusManager.clearFocus(); keyboard?.hide()
                        }
                    }
                    is CustomState.Loading -> CircularProgressIndicator()
                    is CustomState.Error -> Text(stringResource(s.message))
                    else -> {}
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CustomField(
                    modifier = Modifier.weight(2f),
                    label = "Account Nickname",
                    value = accountName,
                    hint = "e.g Everyday Checking",
                    onValueChange = { accountName = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    )
                CustomField(
                    modifier = Modifier.weight(1f),
                    label = "Last 4",
                    value = code,
                    hint = "e.g 4888",
                    onValueChange = { code = it.filter(Char::isDigit).take(4) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                )
            }

            CustomField(
                modifier = Modifier.fillMaxWidth(),
                label = "Initial balance",
                value = initialBalance,
                hint = "1000",
                onValueChange = { initialBalance = it.filter(Char::isDigit) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = TextStyle(
                    fontSize = 24.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold
                ),
                prefix = {
                    Text("Rp", fontSize = 24.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold,)
                },
            )
            Box(modifier = Modifier.height(12.dp))
            CustomButton(
                text = "Save",
                enabled = canSave,
                color = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                onClick = {
                    val bank = selectedBank ?: return@CustomButton
                    val amount = balanceValue ?: return@CustomButton
                    closeWithAnimation { vm.addWallet(accountName.trim(), amount, code, bank) }
                }
            )
        }
    }
}