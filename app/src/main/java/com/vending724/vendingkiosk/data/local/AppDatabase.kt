package com.vending724.vendingkiosk.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.vending724.vendingkiosk.data.local.dao.*
import com.vending724.vendingkiosk.data.local.entity.*

@Database(
    entities = [
        ProductEntity::class,
        SlotEntity::class,
        SettingsEntity::class,
        OrderEntity::class,
        OrderItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun slotDao(): SlotDao
    abstract fun settingsDao(): SettingsDao
    abstract fun orderDao(): OrderDao

}