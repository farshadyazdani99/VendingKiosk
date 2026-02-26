package com.vending724.vendingkiosk

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// این تگ بسیار مهم است و به Hilt می‌گوید که موتور خود را از اینجا استارت بزند
@HiltAndroidApp
class VendingApplication : Application() {
    // فعلا نیازی نیست داخل این کلاس کدی بنویسیم، خود Hilt کارها را در پس‌زمینه انجام می‌دهد
}