package com.example.moments.feature.wallet.presentation.widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moments.feature.wallet.models.Bank

@Composable
fun BankPickerWidget(
    banks: List<Bank>,
    onSelectBank: (Bank) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth().heightIn(max = 200.dp)
    ) {
        itemsIndexed(items = banks,) { index, bank ->
            ListItem(
                headlineContent = {
                    Text(
                        text = bank.bankName,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Normal
                    )
                },
                leadingContent = {
                    Icon(
                        imageVector = Icons.Outlined.AccountBalance,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                },
                trailingContent = {
                    Text(
                        text = bank.bankCode,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                },
                colors = ListItemDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectBank(bank) }
            )

            if (index < banks.lastIndex) {
                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                )
            }
        }
    }
}