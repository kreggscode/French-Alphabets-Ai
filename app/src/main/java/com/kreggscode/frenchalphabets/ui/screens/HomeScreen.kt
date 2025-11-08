package com.kreggscode.frenchalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kreggscode.frenchalphabets.data.model.HomeCard
import com.kreggscode.frenchalphabets.ui.navigation.Screen
import com.kreggscode.frenchalphabets.ui.theme.FrenchBlue
import com.kreggscode.frenchalphabets.ui.theme.FrenchRed
import com.kreggscode.frenchalphabets.ui.viewmodel.ThemeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    themeViewModel: ThemeViewModel
) {
    val homeCards = listOf(
        HomeCard(1, "L'Alphabet Français", "French Alphabet", "Learn all 26 letters with pronunciation", "alphabet", Screen.Alphabet.route),
        HomeCard(2, "Les Accents Français", "French Accents", "Master the 5 accent marks (é, è, à, ç, ê)", "accents", Screen.Accents.route),
        HomeCard(3, "Guide de Prononciation", "Pronunciation Guide", "Master French pronunciation with IPA", "pronunciation", Screen.Alphabet.route),
        HomeCard(4, "Mots de Base", "Basic Words", "Essential French vocabulary by category", "words", Screen.Words.route),
        HomeCard(5, "Phrases Courantes", "Common Phrases", "Everyday French expressions", "phrases", Screen.Words.route),
        HomeCard(6, "Nombres et Comptage", "Numbers & Counting", "French number system", "numbers", Screen.Words.route),
        HomeCard(7, "Salutations", "Greetings", "How to greet in French", "greetings", Screen.Words.route),
        HomeCard(8, "Sons Nasaux", "Nasal Sounds", "Master unique French nasal vowels", "nasal", Screen.Alphabet.route),
        HomeCard(9, "Culture Française", "French Culture", "Cultural context and customs", "culture", Screen.Words.route),
        HomeCard(10, "Quiz de Pratique", "Practice Quiz", "Interactive practice", "quiz", Screen.Words.route)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Top Bar
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "French Alphabets AI",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "L'Alphabet Français AI",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Scanner.route) }) {
                        Icon(
                            imageVector = Icons.Default.CameraAlt,
                            contentDescription = "Scanner",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = { themeViewModel.toggleTheme() }) {
                        Icon(
                            imageVector = Icons.Default.DarkMode,
                            contentDescription = "Toggle Theme",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )

            // Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(homeCards) { card ->
                    GlassmorphismCard(
                        card = card,
                        onClick = { navController.navigate(card.route) }
                    )
                }
            }
        }

        // Floating Navigation Bar
        FloatingNavigationBar(
            navController = navController,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .navigationBarsPadding()
        )
    }
}

@Composable
fun GlassmorphismCard(
    card: HomeCard,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = card.titleFrench,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = FrenchBlue
                )
                Text(
                    text = card.titleEnglish,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = card.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            
            IconButton(
                onClick = { /* Ask AI */ },
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(FrenchRed.copy(alpha = 0.1f))
            ) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = "Ask AI",
                    tint = FrenchRed
                )
            }
        }
    }
}

@Composable
fun FloatingNavigationBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(70.dp),
        shape = RoundedCornerShape(35.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationItem(Icons.Default.Home, "Home", true) {
                navController.navigate(Screen.Home.route)
            }
            NavigationItem(Icons.Default.Abc, "Alphabet", false) {
                navController.navigate(Screen.Alphabet.route)
            }
            NavigationItem(Icons.Default.FormatQuote, "Accents", false) {
                navController.navigate(Screen.Accents.route)
            }
            NavigationItem(Icons.Default.Book, "Words", false) {
                navController.navigate(Screen.Words.route)
            }
            NavigationItem(Icons.Default.CameraAlt, "Scanner", false) {
                navController.navigate(Screen.Scanner.route)
            }
            NavigationItem(Icons.Default.Chat, "Chat", false) {
                navController.navigate(Screen.Chat.route)
            }
        }
    }
}

@Composable
fun NavigationItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) FrenchBlue else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) FrenchBlue else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}
