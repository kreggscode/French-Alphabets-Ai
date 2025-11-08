package com.kreggscode.frenchalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.kreggscode.frenchalphabets.ui.navigation.AppNavigation
import com.kreggscode.frenchalphabets.ui.theme.FrenchAlphabetsAITheme
import com.kreggscode.frenchalphabets.ui.viewmodel.ThemeViewModel
import com.kreggscode.frenchalphabets.ui.viewmodel.ThemeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            val app = application as FrenchAlphabetsApp
            val themeViewModel: ThemeViewModel = viewModel(
                factory = ThemeViewModelFactory(applicationContext)
            )
            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()

            FrenchAlphabetsAITheme(darkTheme = isDarkTheme) {
                SetupSystemUI(isDarkTheme)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        frenchDataRepository = app.frenchDataRepository,
                        aiRepository = app.aiRepository,
                        themeViewModel = themeViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun SetupSystemUI(isDarkTheme: Boolean) {
    val systemUiController = rememberSystemUiController()
    systemUiController.setSystemBarsColor(
        color = androidx.compose.ui.graphics.Color.Transparent,
        darkIcons = !isDarkTheme
    )
}
