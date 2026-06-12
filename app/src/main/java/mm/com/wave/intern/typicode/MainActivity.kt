package mm.com.wave.intern.typicode

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dagger.hilt.android.AndroidEntryPoint
import mm.com.wave.intern.typicode.navigation.AppNavHost
import mm.com.wave.intern.typicode.ui.theme.TypicodeTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TypicodeTheme {
                AppNavHost()

            }
        }
    }
}

@Composable
fun FirstScreen() {
Column(
    modifier = Modifier.fillMaxSize(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally,

){
    Text("Text One")
}

}







@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TypicodeTheme {
        FirstScreen()
    }
}

