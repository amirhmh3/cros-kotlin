package com.example.db

import app.cash.sqldelight.driver.native.NativeSqliteDriver
import app.cash.sqldelight.db.SqlDriver

actual fun getPlatformName(): String = "iOS Arm64"

actual fun createDriver(): SqlDriver =
    NativeSqliteDriver(MyDatabase.Schema, "my.db")
