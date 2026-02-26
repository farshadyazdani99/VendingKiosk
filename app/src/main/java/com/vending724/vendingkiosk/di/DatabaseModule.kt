package com.vending724.vendingkiosk.di

import android.content.Context
import androidx.room.Room
import com.vending724.vendingkiosk.data.local.AppDatabase
import com.vending724.vendingkiosk.data.local.dao.OrderDao
import com.vending724.vendingkiosk.data.local.dao.ProductDao
import com.vending724.vendingkiosk.data.local.dao.SettingsDao
import com.vending724.vendingkiosk.data.local.dao.SlotDao
import com.vending724.vendingkiosk.data.repository.VendingRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // یعنی این کلاس‌ها در کل طول عمر اپلیکیشن زنده بمانند
object DatabaseModule {

    // ۱. دستورالعمل ساخت دیتابیس اصلی کیوسک
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "vending_kiosk_database" // نام فایل دیتابیس در حافظه تبلت
        ).build()
    }

    // ۲. دستورالعمل استخراج ProductDao از دیتابیس
    @Provides
    @Singleton
    fun provideProductDao(database: AppDatabase): ProductDao {
        return database.productDao()
    }

    // ۳. دستورالعمل استخراج SlotDao از دیتابیس
    @Provides
    @Singleton
    fun provideSlotDao(database: AppDatabase): SlotDao {
        return database.slotDao()
    }

    // ۴. دستورالعمل ساخت مدیر ارشد (Repository) با استفاده از Daoها
    @Provides
    @Singleton
    fun provideVendingRepository(
        productDao: ProductDao,
        slotDao: SlotDao,
        settingsDao: SettingsDao, // اضافه شد
        database: AppDatabase
    ): VendingRepository {
        return VendingRepository(productDao, slotDao, settingsDao, database)
    }
    @Provides
    @Singleton
    fun provideSettingsDao(database: AppDatabase): SettingsDao {
        return database.settingsDao()
    }

    @Provides
    @Singleton
    fun provideOrderDao(database: AppDatabase): OrderDao {
        return database.orderDao()
    }
}