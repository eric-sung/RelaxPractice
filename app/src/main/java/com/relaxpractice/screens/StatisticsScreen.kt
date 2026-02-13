package com.relaxpractice.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.relaxpractice.data.database.AnxietyEpisode
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(navController: NavController) {
    // Mock data for demonstration - replace with actual data from repository
    val mockEpisodes = listOf(
        AnxietyEpisode(
            id = 1,
            timestamp = LocalDateTime.now().minusDays(1),
            intensity = 7,
            duration = 15,
            symptoms = listOf("心悸", "手抖", "呼吸困难"),
            triggers = listOf("工作压力"),
            notes = "会议期间发作"
        ),
        AnxietyEpisode(
            id = 2,
            timestamp = LocalDateTime.now().minusDays(3),
            intensity = 5,
            duration = 10,
            symptoms = listOf("胸闷", "头晕"),
            triggers = listOf("睡眠不足"),
            notes = "早上起床后"
        ),
        AnxietyEpisode(
            id = 3,
            timestamp = LocalDateTime.now().minusDays(5),
            intensity = 8,
            duration = 30,
            symptoms = listOf("心悸", "出汗", "恐慌感", "失控感"),
            triggers = listOf("社交场合", "人群拥挤"),
            notes = "商场购物时"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("统计分析") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Overview Stats
            item {
                OverviewStatsCard(episodes = mockEpisodes)
            }

            // Intensity Trend
            item {
                IntensityTrendCard(episodes = mockEpisodes)
            }

            // Symptom Frequency
            item {
                SymptomFrequencyCard(episodes = mockEpisodes)
            }

            // Trigger Analysis
            item {
                TriggerAnalysisCard(episodes = mockEpisodes)
            }

            // Recent Episodes
            item {
                RecentEpisodesCard(episodes = mockEpisodes)
            }
        }
    }
}

@Composable
fun OverviewStatsCard(episodes: List<AnxietyEpisode>) {
    val totalEpisodes = episodes.size
    val avgIntensity = if (episodes.isNotEmpty()) episodes.map { it.intensity }.average() else 0.0
    val avgDuration = if (episodes.isNotEmpty()) episodes.map { it.duration }.average() else 0.0
    val thisWeek = episodes.count { it.timestamp.isAfter(LocalDateTime.now().minusWeeks(1)) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "总体统计",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    label = "总发作次数",
                    value = totalEpisodes.toString(),
                    icon = Icons.Default.BarChart
                )
                StatItem(
                    label = "平均严重程度",
                    value = String.format("%.1f", avgIntensity),
                    icon = Icons.Default.TrendingUp
                )
                StatItem(
                    label = "本周发作",
                    value = thisWeek.toString(),
                    icon = Icons.Default.PieChart
                )
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun IntensityTrendCard(episodes: List<AnxietyEpisode>) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "严重程度趋势",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            // Simple bar chart representation
            val sortedEpisodes = episodes.sortedBy { it.timestamp }
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                sortedEpisodes.takeLast(7).forEach { episode ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = episode.timestamp.format(DateTimeFormatter.ofPattern("MM/dd")),
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.width(40.dp)
                        )
                        
                        LinearProgressIndicator(
                            progress = episode.intensity / 10f,
                            modifier = Modifier
                                .weight(1f)
                                .height(8.dp),
                            color = when {
                                episode.intensity <= 3 -> Color.Green
                                episode.intensity <= 6 -> Color.Orange
                                else -> Color.Red
                            }
                        )
                        
                        Text(
                            text = episode.intensity.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.width(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SymptomFrequencyCard(episodes: List<AnxietyEpisode>) {
    val symptomFrequency = episodes
        .flatMap { it.symptoms }
        .groupingBy { it }
        .eachCount()
        .toList()
        .sortedByDescending { it.second }
        .take(5)

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "常见症状排行",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            symptomFrequency.forEach { (symptom, count) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = symptom,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LinearProgressIndicator(
                            progress = count.toFloat() / episodes.size,
                            modifier = Modifier
                                .width(60.dp)
                                .height(6.dp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "$count次",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TriggerAnalysisCard(episodes: List<AnxietyEpisode>) {
    val triggerFrequency = episodes
        .flatMap { it.triggers }
        .groupingBy { it }
        .eachCount()
        .toList()
        .sortedByDescending { it.second }
        .take(5)

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "触发因素分析",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            triggerFrequency.forEach { (trigger, count) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = trigger,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    
                    Text(
                        text = "$count次",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun RecentEpisodesCard(episodes: List<AnxietyEpisode>) {
    val recentEpisodes = episodes.sortedByDescending { it.timestamp }.take(3)

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "最近发作记录",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            recentEpisodes.forEach { episode ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = episode.timestamp.format(DateTimeFormatter.ofPattern("MM/dd HH:mm")),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "严重程度: ${episode.intensity}/10",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                episode.intensity <= 3 -> Color.Green
                                episode.intensity <= 6 -> Color.Orange
                                else -> Color.Red
                            }
                        )
                    }
                    
                    Text(
                        text = "症状: ${episode.symptoms.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                    
                    if (episode.notes.isNotBlank()) {
                        Text(
                            text = "备注: ${episode.notes}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                    
                    if (episode != recentEpisodes.last()) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
