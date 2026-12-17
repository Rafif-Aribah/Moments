package com.example.moments.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.exp

@Composable
fun CustomCard(
    leadingIcon: ImageVector,
    iconColor: Color = MaterialTheme.colorScheme.onPrimary,
    leadingColor: Color = MaterialTheme.colorScheme.primary,
    label: String,
    meta: String,
    border: Boolean = false,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    trailingIcon: ImageVector? = null,
    onClick: () -> Unit = {},
    enable: Boolean = false,
    trailing: (@Composable () -> Unit)? = null,
    expand: (@Composable () -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .border(
                if (border) 1.dp else 0.dp,
                if (border) borderColor else Color.Transparent,
                RoundedCornerShape(18.dp)
            )
            .clickable(onClick = onClick, enabled = enable)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = leadingColor,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(11.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Icon(
                        leadingIcon, contentDescription = null,
                        modifier = Modifier.size(22.dp),
                        tint = iconColor
                    )

                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        label, fontSize = 15.sp, fontWeight = FontWeight.SemiBold,
                        letterSpacing = (-0.15).sp, lineHeight = 20.sp,
                    )
                    Text(
                        meta, fontWeight = FontWeight.Normal, fontSize = 13.sp,
                        letterSpacing = 0.sp, lineHeight = 18.sp, maxLines = 1,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.horizontalScroll(state = rememberScrollState())
                    )
                }
            }

            when {
                trailing != null -> trailing()
                trailingIcon != null -> {
                    Icon(
                        imageVector = trailingIcon,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
        if (expand != null) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            expand()
        }
    }
}