package com.example.moments.feature.transaction.presentation.transfer

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.moments.core.components.CustomButton
import com.example.moments.core.components.CustomDropdown
import com.example.moments.core.components.CustomField
import com.example.moments.core.extension.toRupiah
import com.example.moments.core.state.CustomState
import com.example.moments.feature.wallet.models.WalletModel
import com.example.moments.feature.wallet.presentation.wallet.WalletViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun TransferScreen(
    wallet: WalletModel,
    onSuccess: (String) -> Unit,
    vm: TransferVM = koinViewModel()
) {
    val wallets by vm.wallets.collectAsStateWithLifecycle()
    val state by vm.state.collectAsStateWithLifecycle()

    var nominal by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var sourceWallet by remember { mutableStateOf<WalletModel?>(null) }
    val sourceOptions = remember(wallets, wallet) {
        wallets.filter { it != wallet }
    }

    val amount = nominal.toLongOrNull()
    val canSave = sourceWallet != null && amount != null && amount > 0 &&
            state !is CustomState.Loading

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CustomDropdown(
                label = "Dari Sumber",
                items = sourceOptions,
                selectedItem = sourceWallet,
                placeHolder = "Pilih Dompet",
                onItemSelected = { sourceWallet = it },
                itemLabel = { "${it.accountName} (•••• ${it.last4})" },
                itemSupport = { it.bankName },
                trailingString = { it.balance.toRupiah() }
            )
            CustomField(
                enable = false,
                label = "Ke Dompet", hint = "",
                modifier = Modifier.fillMaxWidth(),
                value = "${wallet.accountName} (•••• ${wallet.last4})",
                prefix = {
                    Icon(
                        Icons.Outlined.AccountBalanceWallet,
                        contentDescription = null, tint = MaterialTheme.colorScheme.primary
                    )
                },
                onValueChange = {},
            )
            CustomField(
                modifier = Modifier.fillMaxWidth(),
                textStyle = MaterialTheme.typography.headlineMedium,
                hint = "0", value = nominal, label = "Nominal",
                onValueChange = { nominal = it },
                prefix = {
                    Text("Rp", style = MaterialTheme.typography.headlineMedium)
                 },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
            CustomField(
                modifier = Modifier.fillMaxWidth(),
                label = "Catatan", value = note,
                hint = "e.g Gajian",
                singleLine = false, optional = true,
                onValueChange = {note = it},
            )
        }
        CustomButton(
            enabled = canSave,
            loading = state == CustomState.Loading,
            text = "Konfirmasi Transfer",
        ) {
            vm.transfer(
                sourceWallet!!.id,
                wallet.id,
                amount = amount!!,
                notes = note,
            )
        }

        when(val s = state) {
            is CustomState.Success -> onSuccess("Transfer berhasil")
            is CustomState.Error -> Text(
                text = stringResource(s.message),
                color = MaterialTheme.colorScheme.error,
            )
            else -> {}
        }
    }
}