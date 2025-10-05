import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import database.sql.MyDatabase


lateinit var appContext: Context

actual fun createDriver(): SqlDriver {
    return AndroidSqliteDriver(MyDatabase.Schema, appContext, "mydb.db")
}