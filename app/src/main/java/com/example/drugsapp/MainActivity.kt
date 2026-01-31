package com.example.drugsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.drugsapp.core.di.AppContainer
import com.example.drugsapp.core.ui.theme.DrugsAppTheme
import com.example.drugsapp.features.searchdrug.di.DrugModule
import com.example.drugsapp.features.searchdrug.presentation.screens.SearchDrugScreen


class MainActivity : ComponentActivity() {
    lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContainer = AppContainer()
        val drugModule = DrugModule(appContainer)
        enableEdgeToEdge()
        setContent {
            DrugsAppTheme {
                SearchDrugScreen(drugModule.provideDrugViewModelFactory())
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
    DrugsAppTheme {
        Greeting("Android")
    }
}