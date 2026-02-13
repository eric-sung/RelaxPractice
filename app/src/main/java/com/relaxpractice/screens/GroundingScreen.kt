package com.relaxpractice.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroundingScreen(navController: NavController) {
    var seeItems by remember { mutableStateOf(mutableListOf<String>()) }
    var hearItems by remember { mutableStateOf(mutableListOf<String>()) }
    var feelItems by remember { mutableStateOf(mutableListOf<String>()) }
    var smellItems by remember { mutableStateOf(mutableListOf<String>()) }
    var tasteItems by remember { mutableStateOf(mutableListOf<String>()) }
    
    var currentSeeInput by remember { mutableStateOf("") }
    var currentHearInput by remember { mutableStateOf("") }
    var currentFeelInput by remember { mutableStateOf("") }
    var currentSmellInput by remember { mutableStateOf("") }
    var currentTasteInput by remember { mutableStateOf("") }
    
    val focusManager = LocalFocusManager.current
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("5-4-3-2-1 感官锚定") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            seeItems.clear()
                            hearItems.clear()
                            feelItems.clear()
                            smellItems.clear()
                            tasteItems.clear()
                            currentSeeInput = ""
                            currentHearInput = ""
                            currentFeelInput = ""
                            currentSmellInput = ""
                            currentTasteInput = ""
                        }
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "重置")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "焦虑发作时，依次识别周围环境中的事物，将注意力从内部焦虑转移到外部环境。",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    GroundingSection(
                        title = "5种你看到的物体",
                        targetCount = 5,
                        items = seeItems,
                        currentInput = currentSeeInput,
                        onInputChange = { currentSeeInput = it },
                        onAddItem = { 
                            if (currentSeeInput.isNotBlank()) {
                                seeItems.add(currentSeeInput.trim())
                                currentSeeInput = ""
                            }
                        },
                        focusManager = focusManager,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                item {
                    GroundingSection(
                        title = "4种你听到的声音",
                        targetCount = 4,
                        items = hearItems,
                        currentInput = currentHearInput,
                        onInputChange = { currentHearInput = it },
                        onAddItem = { 
                            if (currentHearInput.isNotBlank()) {
                                hearItems.add(currentHearInput.trim())
                                currentHearInput = ""
                            }
                        },
                        focusManager = focusManager,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                
                item {
                    GroundingSection(
                        title = "3种你感觉到的触感",
                        targetCount = 3,
                        items = feelItems,
                        currentInput = currentFeelInput,
                        onInputChange = { currentFeelInput = it },
                        onAddItem = { 
                            if (currentFeelInput.isNotBlank()) {
                                feelItems.add(currentFeelInput.trim())
                                currentFeelInput = ""
                            }
                        },
                        focusManager = focusManager,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                
                item {
                    GroundingSection(
                        title = "2种你闻到的气味",
                        targetCount = 2,
                        items = smellItems,
                        currentInput = currentSmellInput,
                        onInputChange = { currentSmellInput = it },
                        onAddItem = { 
                            if (currentSmellInput.isNotBlank()) {
                                smellItems.add(currentSmellInput.trim())
                                currentSmellInput = ""
                            }
                        },
                        focusManager = focusManager,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                item {
                    GroundingSection(
                        title = "1种你尝到的味道",
                        targetCount = 1,
                        items = tasteItems,
                        currentInput = currentTasteInput,
                        onInputChange = { currentTasteInput = it },
                        onAddItem = { 
                            if (currentTasteInput.isNotBlank()) {
                                tasteItems.add(currentTasteInput.trim())
                                currentTasteInput = ""
                            }
                        },
                        focusManager = focusManager,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                
                item {
                    val allComplete = seeItems.size >= 5 && 
                                   hearItems.size >= 4 && 
                                   feelItems.size >= 3 && 
                                   smellItems.size >= 2 && 
                                   tasteItems.size >= 1
                    
                    if (allComplete) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "完成！",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "你已经成功完成了5-4-3-2-1感官锚定练习。现在感觉如何？",
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroundingSection(
    title: String,
    targetCount: Int,
    items: List<String>,
    currentInput: String,
    onInputChange: (String) -> Unit,
    onAddItem: () -> Unit,
    focusManager: FocusManager,
    color: Color
) {
    val isComplete = items.size >= targetCount
    val containerColor by animateColorAsState(
        targetValue = if (isComplete) 
            color.copy(alpha = 0.1f) 
        else 
            MaterialTheme.colorScheme.surfaceVariant,
        label = "container_color"
    )
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isComplete) color else MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Text(
                    text = "${items.size}/$targetCount",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isComplete) color else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            if (items.isNotEmpty()) {
                items.forEachIndexed { index, item ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 2.dp)
                    ) {
                        Text(
                            text = "${index + 1}.",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = color,
                            modifier = Modifier.width(20.dp)
                        )
                        Text(
                            text = item,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            if (!isComplete) {
                OutlinedTextField(
                    value = currentInput,
                    onValueChange = onInputChange,
                    placeholder = {
                        Text(
                            text = "输入你${title.split("你").last()}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            onAddItem()
                            focusManager.clearFocus()
                        }
                    ),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = color,
                        unfocusedBorderColor = color.copy(alpha = 0.5f)
                    )
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Button(
                    onClick = {
                        onAddItem()
                        focusManager.clearFocus()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = currentInput.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = color
                    )
                ) {
                    Text("添加")
                }
            }
        }
    }
}
