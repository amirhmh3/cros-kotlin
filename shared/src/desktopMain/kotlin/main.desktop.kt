import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.db.MyDatabase


@Composable fun MainView() = App()

@Preview
@Composable
fun AppPreview() {
    App()
}