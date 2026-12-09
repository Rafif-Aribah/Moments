package com.example.moments.feature.wallet.presentation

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
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.RemoveRedEye
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material.icons.outlined.SyncAlt
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moments.core.components.CustomButton
import com.example.moments.core.components.CustomCard
import com.example.moments.core.components.CustomSection
import com.example.moments.feature.wallet.presentation.widget.ModalWalletWidget
import com.example.priv_starter.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen() {
    var showAddBank by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { Box(){} },
                title = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            stringResource(R.string.wallet_title),
                            fontSize = 26.sp, fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.6).sp
                        )
                        Text(
                            "Manage your money in one place.",
                            fontSize = 14.sp, fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {showAddBank = true},
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                        ) { Icon(Icons.Outlined.Add, null) }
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
            TotalBalanceCard()
            CustomSection(
                leadingText = "Active Wallets",
                trailingText = "Sorted by Amount",
            ) {
                CustomCard(
                    Icons.Outlined.AccountBalance,
                    MaterialTheme.colorScheme.primary,
                    label = "Main Account",
                    meta = "Your primary bank account",
                    trailingIcon = Icons.Outlined.MoreVert,
                )
                CustomCard(
                    Icons.Outlined.Payments,
                    MaterialTheme.colorScheme.secondary,
                    label = "Cash Wallet",
                    meta = "Your physical money",
                    trailingIcon = Icons.Outlined.MoreVert,
                )
                CustomCard(
                    Icons.Outlined.Savings,
                    MaterialTheme.colorScheme.primary,
                    label = "Saving Wallet",
                    meta = "Your savings money",
                    trailingIcon = Icons.Outlined.MoreVert,
                )
                CustomButton(
                    text = "Add New Wallet",
                    icon = Icons.Outlined.AddCircleOutline,
                    color = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    onClick = {}
                )
            }

            CustomSection(
                leadingText = "Recent Transfers",
                trailingText = "See all",
            ) {
                CustomCard(
                    Icons.Outlined.SyncAlt,
                    MaterialTheme.colorScheme.primary,
                    label = "Transfer to Saving",
                    meta = "From Main Account",
                    trailing = {
                        Text("-Rp0", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    },
                )
                CustomCard(
                    Icons.Outlined.SyncAlt,
                    MaterialTheme.colorScheme.primary,
                    label = "Transfer to Cash",
                    meta = "From Main Account",
                    trailing = {
                        Text("+Rp0", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    },
                )
            }
        }
    }

    if (showAddBank) {
        ModalWalletWidget(
            onDismiss = { showAddBank = false },
            onSaveWallet = { name, balance, bank ->
                showAddBank = false
            }
        )
    }
}

@Composable
fun TotalBalanceCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(all = 22.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)
    )
    {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "TOTAL BALANCE", fontSize = 12.sp,
                fontWeight = FontWeight.Medium, letterSpacing = 0.3.sp,
                lineHeight = 16.sp, color = MaterialTheme.colorScheme.onPrimary
                    .copy(0.8f)
            )
            Icon(
                Icons.Outlined.RemoveRedEye, null,
                modifier = Modifier.size(17.dp),
                tint = MaterialTheme.colorScheme.onPrimary.copy(0.8f)
            )
        }

        Text(
            "Rp0", fontSize = 32.sp, fontWeight = FontWeight.Bold,
            lineHeight = 32.sp, letterSpacing = 0.8.sp,
            color = MaterialTheme.colorScheme.onPrimary
        )

        Surface(
            modifier = Modifier.padding(top = 4.dp),
            color = MaterialTheme.colorScheme.onPrimary.copy(0.15f),
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    Icons.Outlined.AccountBalance,
                    modifier = Modifier.size(12.dp),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    contentDescription = null,
                )
                Text(
                    "0 Active Account", fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = 0.12.sp, lineHeight = 16.sp,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}
