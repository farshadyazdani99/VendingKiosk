package com.vending724.vendingkiosk.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "order_items_table")
data class OrderItemEntity(
    @PrimaryKey(autoGenerate = true) val itemId: Int = 0,
    val parentOrderId: Int,    // همان Foreign Key که فرمودید (اتصال به OrderEntity)
    val productName: String,   // نام محصول در لحظه خرید
    val physicalAddress: Int,  // PA رکی که کالا از آن خارج شده
    val soldPrice: Double,     // قیمتی که در آن لحظه فروخته شد
    val hotWaterAmount: Int = 0 // پارامتر آب‌جوش (اگر محصول نوشیدنی باشد)
)