package com.vending724.vendingkiosk.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable // <-- این ایمپورت حیاتی است
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class NumpadMode {
    CUSTOMER, OPERATOR, NETWORK
}

@Composable
fun KioskNumpad(
    mode: NumpadMode,
    isEnabled: Boolean = true,
    onNumberClick: (Int) -> Unit,
    onBackspaceClick: () -> Unit,
    onBackspaceLongClick: () -> Unit = {},
    onResetClick: () -> Unit = {},
    onEnterClick: () -> Unit = {},
    onDotClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val buttonColor = Color(0xFFE0E0E0)
    val actionColor = Color(0xFFFF9800)
    val dangerColor = Color(0xFFF44336)
    val successColor = Color(0xFF4CAF50)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val numbers = listOf(
            listOf(1, 2, 3),
            listOf(4, 5, 6),
            listOf(7, 8, 9)
        )

        for (row in numbers) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (number in row) {
                    NumpadButton(
                        text = number.toString(),
                        backgroundColor = buttonColor,
                        isEnabled = isEnabled,
                        onClick = { onNumberClick(number) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (mode) {
                NumpadMode.NETWORK -> {
                    NumpadButton(
                        text = ".", backgroundColor = buttonColor, isEnabled = isEnabled,
                        onClick = onDotClick, modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
                else -> {
                    NumpadIconButton(
                        icon = Icons.AutoMirrored.Filled.Backspace, backgroundColor = actionColor,
                        isEnabled = isEnabled, onClick = onBackspaceClick, onLongClick = onBackspaceLongClick,
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
            }

            NumpadButton(
                text = "0", backgroundColor = buttonColor, isEnabled = isEnabled,
                onClick = { onNumberClick(0) }, modifier = Modifier.weight(1f).fillMaxHeight()
            )

            when (mode) {
                NumpadMode.CUSTOMER -> {
                    NumpadIconButton(
                        icon = Icons.Filled.Clear, backgroundColor = dangerColor,
                        isEnabled = isEnabled, onClick = onResetClick, modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
                NumpadMode.OPERATOR -> {
                    NumpadIconButton(
                        icon = Icons.Filled.Check, backgroundColor = successColor,
                        isEnabled = isEnabled, onClick = onEnterClick, modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
                NumpadMode.NETWORK -> {
                    NumpadIconButton(
                        icon = Icons.AutoMirrored.Filled.Backspace, backgroundColor = actionColor,
                        isEnabled = isEnabled, onClick = onBackspaceClick, onLongClick = onBackspaceLongClick,
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
            }
        }
    }
}

// 🛠 کاملاً بازنویسی شد با Modifier.clickable استاندارد
@Composable
private fun NumpadButton(
    text: String, backgroundColor: Color, isEnabled: Boolean,
    onClick: () -> Unit, modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isEnabled) backgroundColor else Color.LightGray)
            // استفاده از کلیک استاندارد که ۱۰۰٪ روی همه دستگاه‌ها کار می‌کند
            .clickable(enabled = isEnabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = if (isEnabled) Color.Black else Color.DarkGray
        )
    }
}

// دکمه‌های آیکون‌دار که نیاز به نگه داشتن (Long Click) دارند
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun NumpadIconButton(
    icon: ImageVector, backgroundColor: Color, isEnabled: Boolean,
    onClick: () -> Unit, onLongClick: () -> Unit = {}, modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isEnabled) backgroundColor else Color.LightGray)
            .combinedClickable(
                enabled = isEnabled,
                onClick = onClick,
                onLongClick = onLongClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(36.dp)
        )
    }
}