package com.example.moments.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomSection(
    leadingText: String,
    trailingText: String? = null,
    trailing: (@Composable () -> Unit)? = null,
    content: @Composable (ColumnScope.() -> Unit)
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(leadingText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold,
                lineHeight = 24.sp, letterSpacing = (-0.45).sp)

            if (trailing != null) {
                trailing()
            } else if (trailingText != null) {
                Text(
                    text = trailingText, fontSize = 12.sp, lineHeight = 16.sp,
                    letterSpacing = 0.12.sp, fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
        content()
    }
}