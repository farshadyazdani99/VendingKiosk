package com.vending724.vendingkiosk.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vending724.vendingkiosk.data.local.entity.SettingsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SettingsDao {
    // دریافت لحظه‌ای تنظیمات (هر جا تغییر کند، UI باخبر می‌شود)
    @Query("SELECT * FROM settings_table WHERE id = 1")
    fun getSettings(): Flow<SettingsEntity?>

    // آپدیت کردن تنظیمات توسط اپراتور
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateSettings(settings: SettingsEntity)
}