package com.vending724.vendingkiosk.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders_table")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val orderId: Int = 0,
    val totalPrice: Double,
    val timestamp: Long = System.currentTimeMillis(),

    // وضعیت پرداخت پوز (در انتظار، موفق، ناموفق)
    val paymentStatus: String,
    val rrn: String? = null,      // شماره پیگیری بانکی
    val cardMask: String? = null, // شماره کارت ماسک شده مشتری

    // وضعیت تحویل کالا توسط برد
    val dispenseStatus: String,   // (Pending, Success, Failed)
    val boardErrorCode: Int? = null,

    val machineId: String         // از تنظیمات خوانده می‌شود
)