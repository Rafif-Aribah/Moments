package com.example.moments.feature.wallet.presentation.wallet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.RemoveRedEye
import androidx.compose.material.icons.outlined.SyncAlt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.moments.core.components.CustomCard
import com.example.moments.core.components.CustomSection
import com.example.moments.core.extension.toRupiah
import com.example.moments.feature.wallet.presentation.widget.ModalWalletWidget
import com.example.priv_starter.R
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.res.pluralStringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(vm: WalletViewModel = koinViewModel()) {
    var showAddBank by remember { mutableStateOf(false) }

    val wallets by vm.wallets.collectAsStateWithLifecycle()
    val total by vm.total.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { Box() {} },
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            stringResource(R.string.wallet_title),
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            stringResource(R.string.wallet_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showAddBank = true },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.size(44.dp).clip(CircleShape)
                    ) { Icon(Icons.Outlined.Add, stringResource(R.string.wallet_add)) }
                    Spacer(Modifier.width(20.dp))
                },
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            TotalBalanceCard(total, wallets.size)

            CustomSection(
                leadingText = stringResource(R.string.wallet_active_wallets),
                trailingText = stringResource(R.string.wallet_sorted_by_amount),
            ) {
                wallets.forEach { w ->
                    CustomCard(
                        Icons.Outlined.AccountBalance,
                        MaterialTheme.colorScheme.primary,
                        meta = "${w.bankName} •••• ${w.last4}",
                        label = w.accountName,
                        trailingIcon = Icons.Outlined.MoreVert,
                        expand = {
                            Text(
                                w.balance.toRupiah(),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    )
                }
            }

            CustomSection(
                leadingText = stringResource(R.string.wallet_recent_transfers),
                trailingText = stringResource(R.string.wallet_see_all),
            ) {
                CustomCard(
                    Icons.Outlined.SyncAlt,
                    MaterialTheme.colorScheme.primary,
                    label = stringResource(R.string.wallet_transfer_to_saving),
                    meta = stringResource(R.string.wallet_from_main_account),
                    trailing = { Text("-Rp0", style = MaterialTheme.typography.labelLarge) },
                )
                CustomCard(
                    Icons.Outlined.SyncAlt,
                    MaterialTheme.colorScheme.primary,
                    label = stringResource(R.string.wallet_transfer_to_cash),
                    meta = stringResource(R.string.wallet_from_main_account),
                    trailing = { Text("+Rp0", style = MaterialTheme.typography.labelLarge) },
                )
            }
        }
    }

    if (showAddBank) {
        ModalWalletWidget(onDismiss = { showAddBank = false })
    }
}

@Composable
fun TotalBalanceCard(total: Long, count: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(24.dp))
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                stringResource(R.string.wallet_total_balance).uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimary.copy(0.8f)
            )
            Icon(
                Icons.Outlined.RemoveRedEye, null,
                modifier = Modifier.size(17.dp),
                tint = MaterialTheme.colorScheme.onPrimary.copy(0.8f)
            )
        }

        Text(
            total.toRupiah(),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onPrimary
        )

        Surface(
            modifier = Modifier.padding(top = 4.dp),
            color = MaterialTheme.colorScheme.onPrimary.copy(0.15f),
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    Icons.Outlined.AccountBalance, null,
                    modifier = Modifier.size(12.dp),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    pluralStringResource(R.plurals.wallet_active_accounts, count, count),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}
