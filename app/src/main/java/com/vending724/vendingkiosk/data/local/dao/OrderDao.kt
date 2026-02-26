package com.vending724.vendingkiosk.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.vending724.vendingkiosk.data.local.entity.OrderEntity
import com.vending724.vendingkiosk.data.local.entity.OrderItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    // ثبت سربرگ فاکتور و برگرداندن ID خودکار آن
    @Insert
    suspend fun insertOrder(order: OrderEntity): Long

    // ثبت لیست اقلام فاکتور
    @Insert
    suspend fun insertOrderItems(items: List<OrderItemEntity>)

    // دریافت تاریخچه فروش برای پنل مدیریت
    @Query("SELECT * FROM orders_table ORDER BY timestamp DESC")
    fun getAllOrders(): Flow<List<OrderEntity>>

    // پیدا کردن جزئیات یک فاکتور خاص
    @Query("SELECT * FROM order_items_table WHERE parentOrderId = :orderId")
    suspend fun getItemsForOrder(orderId: Int): List<OrderItemEntity>
}