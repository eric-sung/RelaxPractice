package com.relaxpractice.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.relaxpractice.data.SymptomTags
import com.relaxpractice.data.database.AnxietyEpisode
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodeRecordingScreen(navController: NavController) {
    var selectedSymptoms by remember { mutableStateOf(setOf<String>()) }
    var selectedTriggers by remember { mutableStateOf(setOf<String>()) }
    var selectedIntensity by remember { mutableStateOf(5) }
    var selectedDuration by remember { mutableStateOf("5-15分钟") }
    var selectedLocation by remember { mutableStateOf("家中") }
    var notes by remember { mutableStateOf("") }
    var stressLevel by remember { mutableStateOf(3) }
    var sleepHours by remember { mutableStateOf("7") }
    var caffeineIntake by remember { mutableStateOf("0") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("记录焦虑发作") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // Save episode logic here
                    navController.navigateUp()
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Save, contentDescription = "保存")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Intensity Section
            SectionCard(title = "严重程度 (1-10)") {
                Column {
                    Text(
                        text = "当前选择: $selectedIntensity",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Slider(
                        value = selectedIntensity.toFloat(),
                        onValueChange = { selectedIntensity = it.toInt() },
                        valueRange = 1f..10f,
                        steps = 8,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("1", style = MaterialTheme.typography.bodySmall)
                        Text("10", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            // Duration Section
            SectionCard(title = "持续时间") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SymptomTags.DURATION_OPTIONS) { duration ->
                        FilterChip(
                            onClick = { selectedDuration = duration },
                            label = { Text(duration) },
                            selected = selectedDuration == duration
                        )
                    }
                }
            }

            // Symptoms Section
            SectionCard(title = "症状 (选择所有适用的)") {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SymptomTags.COMMON_SYMPTOMS) { symptom ->
                        FilterChip(
                            onClick = { 
                                selectedSymptoms = if (selectedSymptoms.contains(symptom)) {
                                    selectedSymptoms - symptom
                                } else {
                                    selectedSymptoms + symptom
                                }
                            },
                            label = { Text(symptom) },
                            selected = selectedSymptoms.contains(symptom)
                        )
                    }
                }
            }

            // Triggers Section
            SectionCard(title = "触发因素 (选择所有适用的)") {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SymptomTags.COMMON_TRIGGERS) { trigger ->
                        FilterChip(
                            onClick = { 
                                selectedTriggers = if (selectedTriggers.contains(trigger)) {
                                    selectedTriggers - trigger
                                } else {
                                    selectedTriggers + trigger
                                }
                            },
                            label = { Text(trigger) },
                            selected = selectedTriggers.contains(trigger)
                        )
                    }
                }
            }

            // Location Section
            SectionCard(title = "地点") {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(SymptomTags.LOCATIONS) { location ->
                        FilterChip(
                            onClick = { selectedLocation = location },
                            label = { Text(location) },
                            selected = selectedLocation == location
                        )
                    }
                }
            }

            // Additional Info Section
            SectionCard(title = "附加信息") {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Stress Level Before Episode
                    Column {
                        Text(
                            text = "发作前压力水平: $stressLevel/10",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Slider(
                            value = stressLevel.toFloat(),
                            onValueChange = { stressLevel = it.toInt() },
                            valueRange = 0f..10f,
                            steps = 9,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Sleep Hours
                    OutlinedTextField(
                        value = sleepHours,
                        onValueChange = { sleepHours = it },
                        label = { Text("昨晚睡眠时长 (小时)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Caffeine Intake
                    OutlinedTextField(
                        value = caffeineIntake,
                        onValueChange = { caffeineIntake = it },
                        label = { Text("今日咖啡因摄入 (杯)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    // Notes
                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("备注") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        maxLines = 4
                    )
                }
            }

            // Summary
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
                        text = "记录摘要",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "严重程度: $selectedIntensity/10\n" +
                                "持续时间: $selectedDuration\n" +
                                "地点: $selectedLocation\n" +
                                "症状数量: ${selectedSymptoms.size}\n" +
                                "触发因素数量: ${selectedTriggers.size}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            content()
        }
    }
}
