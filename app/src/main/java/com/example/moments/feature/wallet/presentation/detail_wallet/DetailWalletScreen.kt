package com.example.moments.feature.wallet.presentation.detail_wallet

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.moments.core.components.CustomCard
import com.example.moments.core.extension.toRupiah
import com.example.moments.core.state.CustomState
import com.example.moments.feature.wallet.models.WalletModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailWalletScreen(
    walletId: Long,
    content: @Composable (ColumnScope.(WalletModel) -> Unit),
    vm: DetailWalletVM = koinViewModel()
) {
    val state by vm.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        vm.getWallet(walletId)
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            Icons.Outlined.ArrowBack,
                            contentDescription = null
                        )
                    }
                },
                title = { Row(horizontalArrangement = Arrangement.Center) {
                    Text("Detail Wallet")
                } }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            when(val s = state) {
                is CustomState.Success -> {
                    CustomCard(
                        leadingIcon = Icons.Outlined.AccountBalance,
                        iconColor = MaterialTheme.colorScheme.primary,
                        leadingColor = MaterialTheme.colorScheme.secondaryContainer,
                        label = s.result.accountName,
                        meta = s.result.bankName,
                        border = true,
                        trailing = {
                            AssistChip(
                                onClick = {},
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant
                                ),
                                shape = CircleShape,
                                label = {
                                    Text(
                                        "•••• ${s.result.last4}",
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    disabledContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                enabled = false,
                            )
                        },
                        expand = {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    "Saldo Saat Ini",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    s.result.balance.toRupiah(),
                                    style = MaterialTheme.typography.headlineMedium
                                )
                            }
                        }
                    )
                    content(s.result);
                }
                is CustomState.Loading -> CircularProgressIndicator()
                is CustomState.Error -> Text(stringResource(s.message))
                else -> {}
            }
        }
    }
}