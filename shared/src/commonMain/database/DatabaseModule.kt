package database

import app.cash.sqldelight.db.SqlDriver

expect fun createDriver(): SqlDriver

fun getDatabase(): MyDatabase {
    val driver = createDriver()
    return MyDatabase(driver)
}