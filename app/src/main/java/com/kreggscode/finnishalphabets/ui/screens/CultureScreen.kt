package com.kreggscode.finnishalphabets.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.kreggscode.finnishalphabets.data.CultureItem
import com.kreggscode.finnishalphabets.data.FinnishAlphabetData
import com.kreggscode.finnishalphabets.data.FinnishWord
import com.kreggscode.finnishalphabets.ui.components.GlassmorphicCard
import com.kreggscode.finnishalphabets.ui.theme.*
import java.util.*

@Composable
fun CultureScreen() {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(0) }
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    
    DisposableEffect(Unit) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("fi", "FI")
            }
        }
        onDispose {
            tts?.shutdown()
        }
    }
    
    val tabs = listOf("Words", "Culture", "History", "Cuisine", "Grammar")
    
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
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(top = 60.dp)
            ) {
                Text(
                    text = "Finnish Culture",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Explore language, history & traditions",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(20.dp))
                
                // Tabs
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = Color.Transparent,
                    edgePadding = 0.dp,
                    indicator = { },
                    divider = { }
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (selectedTab == index) {
                                        Brush.linearGradient(listOf(GradientStart, GradientMid))
                                    } else {
                                        Brush.linearGradient(
                                            listOf(
                                                MaterialTheme.colorScheme.surface,
                                                MaterialTheme.colorScheme.surface
                                            )
                                        )
                                    }
                                )
                        ) {
                            Text(
                                text = title,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                color = if (selectedTab == index) Color.White else MaterialTheme.colorScheme.onSurface,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Content
            when (selectedTab) {
                0 -> WordsContent(tts)
                1 -> CultureContent("Traditions")
                2 -> CultureContent("History")
                3 -> CultureContent("Cuisine")
                4 -> CultureContent("Grammar")
            }
        }
    }
}

@Composable
fun WordsContent(tts: TextToSpeech?) {
    val categories = FinnishAlphabetData.commonWords.groupBy { it.category }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        categories.forEach { (category, words) ->
            item {
                Text(
                    text = category,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = GradientMid,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            items(words) { word ->
                WordCard(word = word, onSpeak = {
                    tts?.speak(word.finnish, TextToSpeech.QUEUE_FLUSH, null, null)
                })
            }
        }
    }
}

@Composable
fun WordCard(word: FinnishWord, onSpeak: () -> Unit) {
    GlassmorphicCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = word.finnish,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = GradientMid
                )
                Text(
                    text = word.english,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Text(
                    text = word.pronunciation,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                )
            }
            
            IconButton(
                onClick = onSpeak,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = Brush.linearGradient(
                            listOf(NordicTeal, AuroraGreen)
                        )
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Speak",
                    tint = Color.White
                )
            }
        }
    }
}

@Composable
fun CultureContent(category: String) {
    val items = FinnishAlphabetData.cultureItems.filter { it.category == category }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items) { item ->
            CultureCard(item = item)
        }
    }
}

@Composable
fun CultureCard(item: CultureItem) {
    val icon = when (item.category) {
        "History" -> Icons.Default.History
        "Cuisine" -> Icons.Default.Restaurant
        "Grammar" -> Icons.Default.MenuBook
        "Traditions" -> Icons.Default.Celebration
        else -> Icons.Default.Info
    }
    
    val gradient = when (item.category) {
        "History" -> Brush.linearGradient(listOf(IceBlue, GradientMid))
        "Cuisine" -> Brush.linearGradient(listOf(AccentAmber, AccentPink))
        "Grammar" -> Brush.linearGradient(listOf(AccentPurple, AccentPink))
        "Traditions" -> Brush.linearGradient(listOf(NordicTeal, AuroraGreen))
        else -> Brush.linearGradient(listOf(GradientStart, GradientMid))
    }
    
    GlassmorphicCard {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(gradient, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
            )
        }
    }
}
