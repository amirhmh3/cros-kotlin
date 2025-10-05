package com.example.db

import app.cash.sqldelight.db.SqlDriver

expect fun getPlatformName(): String
expect fun createDriver(): SqlDriver