package com.vending724.vendingkiosk.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vending724.vendingkiosk.data.local.entity.ProductEntity
import com.vending724.vendingkiosk.data.local.entity.SlotEntity
import com.vending724.vendingkiosk.data.repository.VendingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// این تگ به Hilt می‌گوید که این کلاس یک ویومدل است و خودش باید آن را بسازد
@HiltViewModel
class KioskViewModel @Inject constructor(
    private val repository: VendingRepository // تزریق خودکار مدیر انبار
) : ViewModel() {

    // ۱. دریافت لیست زنده کالاها برای نمایش در کاتالوگ
    // StateFlow باعث می‌شود هر تغییری در دیتابیس، فوراً در صفحه نمایشگر آپدیت شود
    val allProducts: StateFlow<List<ProductEntity>> = repository.getAllProducts()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // ۲. دریافت لیست زنده رک‌ها
    val allSlots: StateFlow<List<SlotEntity>> = repository.getAllSlots()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // ۳. تابعی برای ذخیره یک کالای جدید (که بعداً در پنل مدیریت از آن استفاده می‌کنیم)
    fun addProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.insertProduct(product)
        }
    }

    // ۴. تابعی برای جستجوی رک وقتی کاربر روی کیپد شماره‌ای (مثل 12) را می‌زند
    suspend fun findSlot(displayNumber: String): SlotEntity? {
        return repository.getSlotByDisplayNumber(displayNumber)
    }
}