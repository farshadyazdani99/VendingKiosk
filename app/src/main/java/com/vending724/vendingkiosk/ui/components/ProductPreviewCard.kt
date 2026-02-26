package com.vending724.vendingkiosk.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

// ۱. کامپوننت اصلی کارت محصول
@Composable
fun ProductPreviewCard(
    isLoading: Boolean,           // اگر true باشد، حالت اسکلتون و شیمر نمایش داده می‌شود
    productName: String = "",
    price: Double = 0.0,
    stockCount: Int = 0,          // موجودی کالا
    hasHotWater: Boolean = false, // آیا این رک آب‌جوش دارد؟
    onAddToCartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            if (isLoading) {
                SkeletonShimmerView()
            } else {
                ProductDetailView(
                    productName = productName,
                    price = price,
                    stockCount = stockCount,
                    hasHotWater = hasHotWater,
                    onAddToCartClick = onAddToCartClick
                )
            }
        }
    }
}

// ۲. نمای اسکلتون با افکت نور (حالت خالی و آماده به کار)
@Composable
private fun SkeletonShimmerView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // اسکلتونِ عکس (با آیکون دست وسط آن)
        Box(
            modifier = Modifier
                .weight(1f)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect(), // اعمال افکت نوری
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.TouchApp,
                contentDescription = "راهنما",
                modifier = Modifier.size(64.dp),
                tint = Color.Gray.copy(alpha = 0.5f) // آیکون محو
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // اسکلتونِ نام محصول / پیام راهنما
        Box(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .shimmerEffect(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "شماره رک را وارد کنید...",
                color = Color.DarkGray.copy(alpha = 0.6f),
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // اسکلتونِ دکمه
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect()
        )
    }
}

// ۳. نمای محصول پیدا شده (حالت پر)
@Composable
private fun ProductDetailView(
    productName: String,
    price: Double,
    stockCount: Int,
    hasHotWater: Boolean,
    onAddToCartClick: () -> Unit
) {
    val formattedPrice = NumberFormat.getNumberInstance(Locale.US).format(price)
    // اگر موجودی صفر باشد، دکمه غیرفعال می‌شود
    val isAvailable = stockCount > 0

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxSize()
    ) {
        // بخش عکس کالا + نشانگر آب‌جوش
        Box(
            modifier = Modifier
                .weight(1f)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFF5F5F5)) // رنگ پس‌زمینه موقت عکس
        ) {
            // جایگاه عکس (فعلاً خالی تا در فاز بعد عکس اضافه کنیم)
            Text(
                text = "تصویر محصول",
                color = Color.Gray,
                modifier = Modifier.align(Alignment.Center)
            )

            // بج (Badge) آب‌جوش در گوشه بالا-راست
            if (hasHotWater) {
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFF5722)) // رنگ نارنجی/قرمز داغ
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocalCafe,
                        contentDescription = "Hot Water",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "با آب‌جوش",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ردیف نام محصول و موجودی
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = productName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = if (isAvailable) Color.Black else Color.Gray
            )
            Spacer(modifier = Modifier.width(8.dp))
            // نمایش موجودی با رنگ هوشمند (قرمز برای صفر، نارنجی برای یکی، خاکستری برای بقیه)
            val stockColor = when {
                stockCount == 0 -> Color.Red
                stockCount == 1 -> Color(0xFFFF9800)
                else -> Color.Gray
            }
            Text(
                text = "($stockCount عدد)",
                fontSize = 18.sp,
                color = stockColor,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }

        // قیمت محصول
        Text(
            text = if (isAvailable) "$formattedPrice تومان" else "ناموجود",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = if (isAvailable) Color(0xFF4CAF50) else Color.Red,
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // دکمه افزودن به سبد
        Button(
            onClick = onAddToCartClick,
            enabled = isAvailable, // اگر موجودی صفر باشد دکمه خاکستری و غیرفعال می‌شود
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50),
                disabledContainerColor = Color.LightGray
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.AddShoppingCart,
                contentDescription = "Add to Cart",
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "افزودن به سبد خرید",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ۴. جادوی Compose: نوشتن اکستنشن برای افکت Shimmer (عبور نور)
fun Modifier.shimmerEffect(): Modifier = composed {
    var size by remember { mutableStateOf(IntSize.Zero) }
    val transition = rememberInfiniteTransition(label = "shimmer_transition")
    val startOffsetX by transition.animateFloat(
        initialValue = -2 * size.width.toFloat(),
        targetValue = 2 * size.width.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_animation"
    )

    background(
        brush = Brush.linearGradient(
            colors = listOf(
                Color(0xFFE0E0E0), // خاکستری پایه
                Color(0xFFF5F5F5), // خط نور سفید که رد می‌شود
                Color(0xFFE0E0E0), // خاکستری پایه
            ),
            start = Offset(startOffsetX, 0f),
            end = Offset(startOffsetX + size.width.toFloat(), size.height.toFloat())
        )
    ).onGloballyPositioned {
        size = it.size
    }
}