package com.example.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

// کانتکست رو قبل از استفاده مقداردهی کن
lateinit var appContext: Context

actual fun getPlatformName(): String = "Android"

actual fun createDriver(): SqlDriver {
    return AndroidSqliteDriver(
        MyDatabase.Schema,
        appContext,
        "mydb.db"
    )
}
