package com.vending724.vendingkiosk.data.repository

import com.vending724.vendingkiosk.data.local.dao.ProductDao
import com.vending724.vendingkiosk.data.local.dao.SlotDao
import com.vending724.vendingkiosk.data.local.entity.ProductEntity
import com.vending724.vendingkiosk.data.local.entity.SlotEntity
import kotlinx.coroutines.flow.Flow
import com.vending724.vendingkiosk.data.local.dao.SettingsDao
import com.vending724.vendingkiosk.data.local.entity.SettingsEntity
import androidx.room.withTransaction
import com.vending724.vendingkiosk.data.local.AppDatabase

// این کلاس هر دو انباردار ما را به عنوان ورودی دریافت می‌کند
class VendingRepository(
    private val productDao: ProductDao,
    private val slotDao: SlotDao,
    private val settingsDao: SettingsDao, // اضافه شد
    private val database: AppDatabase     // برای مدیریت تراکنش‌ها اضافه شد
) {
    // دریافت تنظیمات به صورت زنده
    fun getSettings(): Flow<SettingsEntity?> = settingsDao.getSettings()

    // آپدیت تنظیمات
    suspend fun updateSettings(settings: SettingsEntity) {
        settingsDao.updateSettings(settings)
    }

    suspend fun rebuildSlotsFromMap(layout: List<Int>) {
        // استفاده از Transaction برای اینکه یا همه رک‌ها ساخته شوند یا هیچکدام
        database.withTransaction {
            // ۱. پاک کردن رک‌های قدیمی
            slotDao.deleteAllSlots()

            var globalDisplayNumber = 1

            // ۲. پیمایش طبقات (layout شامل تعداد رک در هر طبقه است)
            layout.forEachIndexed { rowIndex, slotCountInRow ->
                val floorNumber = rowIndex + 1 // طبقه ۱، ۲، ۳...

                // ۳. پیمایش رک‌های هر طبقه
                for (colIndex in 1..slotCountInRow) {
                    // محاسبه آدرس فیزیکی طبق فرمول شما: (Row * 100) + Column
                    val pa = (floorNumber * 100) + colIndex

                    val newSlot = SlotEntity(
                        displayNumber = globalDisplayNumber.toString(),
                        physicalAddress = pa,
                        productId = null, // در ابتدا خالی است
                        quantity = 0,    // موجودی اولیه صفر
                        capacity = 10    // ظرفیت پیش‌فرض (قابل تغییر توسط اپراتور)
                    )

                    slotDao.insertSlot(newSlot)
                    globalDisplayNumber++
                }
            }
        }
    }
    // ==========================================
    // بخش محصولات (کاتالوگ)
    // ==========================================

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    suspend fun insertProduct(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    // ==========================================
    // بخش رک‌های فیزیکی (Slots)
    // ==========================================

    fun getAllSlots(): Flow<List<SlotEntity>> {
        return slotDao.getAllSlots()
    }

    // بررسی موجودی و اطلاعات رکی که کاربر روی کیپد وارد کرده است
    suspend fun getSlotByDisplayNumber(displayNum: String): SlotEntity? {
        return slotDao.getSlotByDisplayNumber(displayNum)
    }

    // عملیات کسر موجودی پس از دریافت تاییدیه از برد الکترونیکی
    suspend fun confirmProductDispensed(physicalAddress: Int) {
        slotDao.decreaseSlotQuantity(physicalAddress)
    }
}