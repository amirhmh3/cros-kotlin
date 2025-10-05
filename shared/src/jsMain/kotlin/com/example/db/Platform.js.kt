package com.example.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.worker.WorkerSqliteDriver


actual fun getPlatformName(): String = "JavaScript"

actual fun createDriver(): SqlDriver =
    WorkerSqliteDriver(MyDatabase.Schema, "my.db")
