package com.vending724.vendingkiosk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.vending724.vendingkiosk.ui.screens.shop.CustomerScreen
import com.vending724.vendingkiosk.ui.theme.VendingKioskTheme

// @AndroidEntryPoint // نکته مهندسی: وقتی در فازهای بعدی ViewModel و دیتابیس را وصل کردیم، این کامنت را برمیداریم تا Hilt فعال شود
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // این دستور برنامه شما را تمام‌صفحه (Edge-to-Edge) می‌کند که برای کیوسک‌ها عالی است
        enableEdgeToEdge()

        setContent {
            VendingKioskTheme {
                // Scaffold یک قاب امن می‌سازد تا رابط کاربری زیر نوار وضعیت (باتری) یا دکمه‌های ناوبری تبلت نرود
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    // استفاده از Box برای اعمال پدینگ‌های امن (innerPadding) به صفحه مشتری
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        // جادوی UI ما اینجاست!
                        CustomerScreen()
                    }

                }
            }
        }
    }
}