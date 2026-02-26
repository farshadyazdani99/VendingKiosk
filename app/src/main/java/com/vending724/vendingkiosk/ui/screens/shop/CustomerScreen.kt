package com.vending724.vendingkiosk.ui.screens.shop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vending724.vendingkiosk.ui.components.KioskNumpad
import com.vending724.vendingkiosk.ui.components.NumpadMode
import com.vending724.vendingkiosk.ui.components.ProductPreviewCard

@Composable
fun CustomerScreen() {
    var enteredSlot by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }
    var productName by remember { mutableStateOf("") }
    var price by remember { mutableDoubleStateOf(0.0) }
    var stockCount by remember { mutableIntStateOf(0) }
    var hasHotWater by remember { mutableStateOf(false) }

    fun updateProductPreview(slot: String) {
        if (slot.isEmpty()) {
            isLoading = true
            return
        }

        isLoading = false
        when (slot) {
            "12" -> {
                productName = "رانی هلو"
                price = 25000.0
                stockCount = 5
                hasHotWater = false
            }
            "15" -> {
                productName = "نسکافه گلد"
                price = 35000.0
                stockCount = 3
                hasHotWater = true
            }
            "99" -> {
                productName = "آب معدنی"
                price = 10000.0
                stockCount = 0
                hasHotWater = false
            }
            else -> {
                productName = "محصول رک $slot"
                price = 15000.0
                stockCount = 10
                hasHotWater = false
            }
        }
    }

    // --- جادوی راست‌چین شدن کل صفحه ---
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF0F2F5)),
            contentAlignment = Alignment.BottomCenter
        ) {
            val isWideScreen = this.maxWidth > 600.dp

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.5f)
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Text(
                        text = if (enteredSlot.isEmpty()) "کیوسک هوشمند Vending" else "رک انتخاب شده: $enteredSlot",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                }

                if (isWideScreen) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(top = 48.dp),
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // ۱. در حالت RTL، آیتم اول می‌رود سمت راست (پس کیپد را اینجا می‌گذاریم)
                        Box(modifier = Modifier.weight(1f)) {
                            // اما خود کیپد را اجباراً LTR می‌کنیم تا اعدادش (1 2 3) برعکس نشود!
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                KioskNumpad(
                                    mode = NumpadMode.CUSTOMER,
                                    onNumberClick = { num -> if (enteredSlot.length < 3) { enteredSlot += num.toString(); updateProductPreview(enteredSlot) } },
                                    onBackspaceClick = { if (enteredSlot.isNotEmpty()) { enteredSlot = enteredSlot.dropLast(1); updateProductPreview(enteredSlot) } },
                                    onBackspaceLongClick = { enteredSlot = ""; updateProductPreview(enteredSlot) },
                                    onResetClick = { enteredSlot = ""; updateProductPreview(enteredSlot) }
                                )
                            }
                        }

                        // ۲. در حالت RTL، آیتم دوم می‌رود سمت چپ (پس کارت محصول را اینجا می‌گذاریم)
                        Box(modifier = Modifier.weight(1f)) {
                            ProductPreviewCard(
                                isLoading = isLoading,
                                productName = productName,
                                price = price,
                                stockCount = stockCount,
                                hasHotWater = hasHotWater,
                                onAddToCartClick = { /* سبد خرید */ }
                            )
                        }
                    }
                } else {
                    // در حالت عمودی (Portrait) جایشان بالا و پایین است
                    Column(
                        modifier = Modifier.fillMaxSize().padding(top = 48.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(modifier = Modifier.weight(1.5f)) {
                            ProductPreviewCard(
                                isLoading = isLoading,
                                productName = productName,
                                price = price,
                                stockCount = stockCount,
                                hasHotWater = hasHotWater,
                                onAddToCartClick = { /* سبد خرید */ }
                            )
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                KioskNumpad(
                                    mode = NumpadMode.CUSTOMER,
                                    onNumberClick = { num -> if (enteredSlot.length < 3) { enteredSlot += num.toString(); updateProductPreview(enteredSlot) } },
                                    onBackspaceClick = { if (enteredSlot.isNotEmpty()) { enteredSlot = enteredSlot.dropLast(1); updateProductPreview(enteredSlot) } },
                                    onBackspaceLongClick = { enteredSlot = ""; updateProductPreview(enteredSlot) },
                                    onResetClick = { enteredSlot = ""; updateProductPreview(enteredSlot) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}