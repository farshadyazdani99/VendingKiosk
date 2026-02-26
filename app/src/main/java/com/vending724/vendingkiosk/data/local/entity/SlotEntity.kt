package com.vending724.vendingkiosk.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "slots_table")
data class SlotEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val displayNumber: String,   // شماره‌ای که مشتری روی کیپد می‌زند (مثلاً "12")
    val physicalAddress: Int,    // همان PA (مثلاً 202) که برای برد ارسال می‌شود
    val productId: Int?,         // آی‌دی محصولی که در این رک چیده شده
    val quantity: Int,           // موجودی فعلی رک
    val capacity: Int,           // ظرفیت کل رک
    val priceOverride: Double? = null // قیمت اختصاصی این رک (اگر null باشد، قیمت کاتالوگ اعمال می‌شود)
)