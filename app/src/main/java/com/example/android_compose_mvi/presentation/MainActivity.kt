package com.example.android_compose_mvi.presentation

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.android_compose_mvi.presentation.theme.AndroidcomposemviTheme
import com.example.android_compose_mvi.presentation.ui.features.RootScaffold
import com.example.android_compose_mvi.presentation.ui.features.user.UsersViewModel

class MainActivity : BaseActivity() {

    private val usersViewModel by viewModels<UsersViewModel>(factoryProducer = { viewModelFactory })

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as? App)?.appComponent?.injectMainActivity(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidcomposemviTheme {
                val navHostController = rememberNavController()
                RootScaffold(navHostController, viewModelFactory)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidcomposemviTheme {
        Greeting("Android")
    }
}