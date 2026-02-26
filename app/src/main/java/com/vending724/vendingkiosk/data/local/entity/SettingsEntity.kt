package com.vending724.vendingkiosk.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings_table")
data class SettingsEntity(
    @PrimaryKey val id: Int = 1, // همیشه فقط یک سطر داریم

    // ۱. مپینگ و سخت‌افزار
    val rackLayoutMap: String = "[10,10,10]", // ذخیره به صورت JSON یا متن
    val boardIp: String = "192.168.1.100",
    val boardPort: Int = 8080,

    // ۲. پرداخت و پوز
    val posIp: String = "192.168.1.101",
    val posPort: Int = 7000,
    val terminalId: String = "",

    // ۳. برندینگ و ظاهر
    val shopName: String = "Vending 724",
    val logoPath: String = "",
    val primaryColor: String = "#FF5722", // نارنجی پیش‌فرض
    val backgroundColor: String = "#F5F5F5",

    // ۴. تجربه کاربری و تبلیغات
    val idleTimeoutSeconds: Int = 60,
    val screenSaverDelaySeconds: Int = 180,
    val adsFolderPath: String = "",

    // ۵. امنیت و سرور ابری
    val adminPin: String = "1234",
    val machineId: String = "Kiosk_01",
    val cloudServerUrl: String = "https://api.vending724.com",
    val cloudToken: String = "",
    val syncIntervalMinutes: Int = 5,

    // ۶. وضعیت سیستم
    val isMaintenanceMode: Boolean = false,
    val healthCheckIntervalSeconds: Int = 30
)