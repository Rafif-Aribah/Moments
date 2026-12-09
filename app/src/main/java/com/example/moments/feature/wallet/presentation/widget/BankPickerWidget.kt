package com.example.moments.feature.wallet.presentation.widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moments.feature.wallet.models.Bank

@Composable
fun BankPickerWidget(
    banks: List<Bank>,
    query: String,
    selectedBank: Bank?,
    onSelectBank: (Bank) -> Unit
) {
    val filtered = remember(selectedBank, query) {
        val q = query.trim()
        if (q.isEmpty()) banks
        else banks.filter { it.bankName.contains(q, ignoreCase = true) }
    }

    if (filtered.isEmpty()) {
        Text("Bank tidak ditemukan", color = MaterialTheme.colorScheme.secondary)
        return
    }

    LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 300.dp)) {
        itemsIndexed(items = filtered) { index, bank ->
            val isSelected = bank == selectedBank
            ListItem(
                headlineContent = {
                    Text(
                        text = bank.bankName,
                        fontSize = 15.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold
                            else FontWeight.Normal
                    )
                },
                leadingContent = {
                    Icon(
                        imageVector =  Icons.Outlined.AccountBalance,
                        contentDescription = null,
                        tint = if (isSelected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondary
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
                    containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerLowest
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