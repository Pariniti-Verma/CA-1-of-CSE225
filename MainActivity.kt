import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Dashboard() }
    }
}

@Composable
fun Dashboard() {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }

    Column {

        TopAppBar(
            title = { Text("Dashboard") },
            actions = {
                IconButton(onClick = { expanded = true }) {
                    Text("Menu")
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(onClick = {
                        Toast.makeText(context,"Profile",Toast.LENGTH_SHORT).show()
                        expanded = false
                    }) { Text("Profile") }

                    DropdownMenuItem(onClick = {
                        Toast.makeText(context,"Settings",Toast.LENGTH_SHORT).show()
                        expanded = false
                    }) { Text("Settings") }

                    DropdownMenuItem(onClick = {
                        Toast.makeText(context,"Logout",Toast.LENGTH_SHORT).show()
                        expanded = false
                    }) { Text("Logout") }
                }
            }
        )

        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {

            Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                for (i in 1..5) {
                    Text("Topic $i ", modifier = Modifier.padding(8.dp))
                }
            }

            for (i in 1..5) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text("Course $i")
                    Text("Description here")
                    LinearProgressIndicator(progress = i * 0.2f)
                    Text("Status: In Progress")
                }
            }
        }
    }
}
