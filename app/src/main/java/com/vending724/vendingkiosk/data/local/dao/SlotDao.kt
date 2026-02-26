package com.vending724.vendingkiosk.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vending724.vendingkiosk.data.local.entity.SlotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SlotDao {

    // ۱. ذخیره یا بروزرسانی تنظیمات یک رک (توسط اپراتور در پنل مدیریت)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSlot(slot: SlotEntity)

    // ۲. دریافت وضعیت لحظه‌ای تمام رک‌ها
    @Query("SELECT * FROM slots_table")
    fun getAllSlots(): Flow<List<SlotEntity>>

    // ۳. پیدا کردن رک‌هایی که یک محصول خاص را دارند و موجودی آن‌ها صفر نیست (برای زمان خرید)
    @Query("SELECT * FROM slots_table WHERE productId = :productId AND quantity > 0")
    suspend fun getAvailableSlotsForProduct(productId: Int): List<SlotEntity>

    // ۴. پیدا کردن رک بر اساس شماره‌ای که کاربر روی صفحه کلید وارد کرده است (مثلاً "12")
    @Query("SELECT * FROM slots_table WHERE displayNumber = :displayNum LIMIT 1")
    suspend fun getSlotByDisplayNumber(displayNum: String): SlotEntity?

    // ۵. کم کردن یک عدد از موجودی رک (پس از تاییدیه تحویل موفق از سوی برد الکترونیکی)
    @Query("UPDATE slots_table SET quantity = quantity - 1 WHERE physicalAddress = :address AND quantity > 0")
    suspend fun decreaseSlotQuantity(address: Int)

    @Query("DELETE FROM slots_table")
    suspend fun deleteAllSlots()
}