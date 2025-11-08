package com.kreggscode.frenchalphabets.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreggscode.frenchalphabets.data.repository.AIRepository
import com.kreggscode.frenchalphabets.data.repository.FrenchDataRepository
import com.kreggscode.frenchalphabets.ui.screens.HomeScreen
import com.kreggscode.frenchalphabets.ui.viewmodel.ThemeViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Alphabet : Screen("alphabet")
    object Accents : Screen("accents")
    object Words : Screen("words")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
}

@Composable
fun AppNavigation(
    frenchDataRepository: FrenchDataRepository,
    aiRepository: AIRepository,
    themeViewModel: ThemeViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                navController = navController,
                themeViewModel = themeViewModel
            )
        }
        composable(Screen.Alphabet.route) {
            // AlphabetScreen will be implemented
        }
        composable(Screen.Accents.route) {
            // AccentsScreen will be implemented
        }
        composable(Screen.Words.route) {
            // WordsScreen will be implemented
        }
        composable(Screen.Scanner.route) {
            // ScannerScreen will be implemented
        }
        composable(Screen.Chat.route) {
            // ChatScreen will be implemented
        }
    }
}
