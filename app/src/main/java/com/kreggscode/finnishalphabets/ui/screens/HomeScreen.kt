package com.kreggscode.finnishalphabets.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.kreggscode.finnishalphabets.navigation.Screen
import com.kreggscode.finnishalphabets.ui.components.*
import com.kreggscode.finnishalphabets.ui.theme.*

data class QuickAction(
    val title: String,
    val icon: ImageVector,
    val route: String,
    val gradient: Brush
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    var isDarkMode by remember { mutableStateOf(false) }
    
    val quickActions = listOf(
        QuickAction(
            "Learn Alphabets",
            Icons.Default.Abc,
            Screen.Alphabets.route,
            Brush.linearGradient(listOf(GradientStart, GradientMid))
        ),
        QuickAction(
            "Scan Objects",
            Icons.Default.CameraAlt,
            Screen.Scanner.route,
            Brush.linearGradient(listOf(NordicTeal, AuroraGreen))
        ),
        QuickAction(
            "AI Chat",
            Icons.Default.Chat,
            Screen.Chat.route,
            Brush.linearGradient(listOf(AccentPurple, AccentPink))
        ),
        QuickAction(
            "Finnish Culture",
            Icons.Default.Public,
            Screen.Culture.route,
            Brush.linearGradient(listOf(IceBlue, GradientMid))
        )
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 60.dp, bottom = 100.dp)
        ) {
            // Header with dark mode toggle
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Tervetuloa!",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Welcome to Finnish",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                    }
                    
                    IconButton(
                        onClick = { isDarkMode = !isDarkMode },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                brush = Brush.linearGradient(
                                    listOf(GradientStart, GradientMid)
                                )
                            )
                    ) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle theme",
                            tint = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
            
            // Stats cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Letters",
                        value = "29",
                        icon = Icons.Default.Abc,
                        modifier = Modifier.weight(1f),
                        gradient = Brush.linearGradient(listOf(GradientStart, GradientMid))
                    )
                    StatCard(
                        title = "Words",
                        value = "30+",
                        icon = Icons.Default.Book,
                        modifier = Modifier.weight(1f),
                        gradient = Brush.linearGradient(listOf(NordicTeal, AuroraGreen))
                    )
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
            
            // Quick Actions
            item {
                Text(
                    text = "Quick Actions",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.height(360.dp),
                    userScrollEnabled = false
                ) {
                    items(quickActions) { action ->
                        QuickActionCard(
                            action = action,
                            onClick = { navController.navigate(action.route) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
            
            // Share button
            item {
                AnimatedGradientButton(
                    text = "Share App",
                    onClick = {
                        val shareIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "Learn Finnish with AI! https://play.google.com/store/apps/details?id=com.kreggscode.finnishalphabets"
                            )
                            type = "text/plain"
                        }
                        context.startActivity(Intent.createChooser(shareIntent, "Share via"))
                    },
                    icon = Icons.Default.Share,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
            
            // App info
            item {
                GlassmorphicCard {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PulsingIcon(
                            icon = Icons.Default.Info,
                            tint = GradientMid,
                            size = 32.dp
                        )
                        Column {
                            Text(
                                text = "Finnish Alphabets AI",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Learn Finnish with AI assistance",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuickActionCard(
    action: QuickAction,
    onClick: () -> Unit
) {
    GlassmorphicCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(action.gradient, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = action.icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            
            Text(
                text = action.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
