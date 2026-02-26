package com.vending724.vendingkiosk.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products_table")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,        // نام کالا (مثلاً کوکاکولا)
    val price: Long,         // قیمت کالا
    val imageUri: String?    // آدرس عکس کالا
)