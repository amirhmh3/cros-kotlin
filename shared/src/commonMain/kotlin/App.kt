import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import app.cash.sqldelight.db.SqlDriver
import com.example.db.User
import com.example.db.getDatabase
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
@Composable
fun App() {
//    val db = getDatabase()
    val db = remember { getDatabase() }

    val singleUser: User? = db.userQueries
        .selectAll()
        .executeAsOneOrNull()

    MaterialTheme {
        var greetingText by remember { mutableStateOf(singleUser?.name?:"") }
        var showImage by remember { mutableStateOf(false) }
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            TextField(greetingText,{greetingText=it})
            Button(onClick = {
                 // دیتابیس مشترک

//                greetingText =
                db.userQueries.insertUser(name = greetingText, age = 25)
//                showImage = !showImage
            }) {
                Text("ثبت رکورد")

            }
            AnimatedVisibility(showImage) {
                Image(
                    painterResource("compose-multiplatform.xml"),
                    contentDescription = "Compose Multiplatform icon"
                )
            }
        }
    }
}

//expect fun getPlatformName(): String


//expect fun createDriver(): SqlDriver

//fun getDatabase(): MyDatabase {
//    val driver = createDriver()
//    return MyDatabase(driver) // دیتابیس مشترک
//}