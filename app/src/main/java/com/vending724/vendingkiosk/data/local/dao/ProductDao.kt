package com.vending724.vendingkiosk.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.vending724.vendingkiosk.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    // ۱. افزودن یا ویرایش یک کالا (اگر شناسه‌اش تکراری بود، جایگزین قبلی می‌شود)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    // ۲. حذف یک کالا از کاتالوگ
    @Delete
    suspend fun deleteProduct(product: ProductEntity)

    // ۳. گرفتن لیست تمام کالاها (استفاده از Flow برای اینکه اگر دیتابیس تغییر کرد، رابط کاربری خودکار آپدیت شود)
    @Query("SELECT * FROM products_table")
    fun getAllProducts(): Flow<List<ProductEntity>>

    // ۴. گرفتن یک کالای خاص بر اساس آیدی (برای زمانی که می‌خواهیم کالا را داخل یک رک قرار دهیم)
    @Query("SELECT * FROM products_table WHERE id = :productId LIMIT 1")
    suspend fun getProductById(productId: Int): ProductEntity?
}
