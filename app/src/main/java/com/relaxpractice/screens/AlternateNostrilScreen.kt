package com.relaxpractice.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlternateNostrilScreen(navController: NavController) {
    var isRunning by remember { mutableStateOf(false) }
    var currentPhase by remember { mutableStateOf(NostrilPhase.LEFT_INHALE) }
    var countdown by remember { mutableStateOf(4) }
    var cycles by remember { mutableStateOf(0) }
    
    val leftScale by animateFloatAsState(
        targetValue = when {
            currentPhase == NostrilPhase.LEFT_INHALE -> 1.3f
            currentPhase == NostrilPhase.LEFT_EXHALE -> 0.7f
            else -> 1.0f
        },
        animationSpec = tween(
            durationMillis = when (currentPhase) {
                NostrilPhase.LEFT_INHALE -> 4000
                NostrilPhase.RIGHT_INHALE -> 4000
                NostrilPhase.LEFT_EXHALE -> 6000
                NostrilPhase.RIGHT_EXHALE -> 6000
            },
            easing = LinearEasing
        ),
        label = "left_scale"
    )
    
    val rightScale by animateFloatAsState(
        targetValue = when {
            currentPhase == NostrilPhase.RIGHT_INHALE -> 1.3f
            currentPhase == NostrilPhase.RIGHT_EXHALE -> 0.7f
            else -> 1.0f
        },
        animationSpec = tween(
            durationMillis = when (currentPhase) {
                NostrilPhase.LEFT_INHALE -> 4000
                NostrilPhase.RIGHT_INHALE -> 4000
                NostrilPhase.LEFT_EXHALE -> 6000
                NostrilPhase.RIGHT_EXHALE -> 6000
            },
            easing = LinearEasing
        ),
        label = "right_scale"
    )
    
    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (isRunning && cycles < 30) { // Approximately 5-6 minutes
                when (currentPhase) {
                    NostrilPhase.LEFT_INHALE -> {
                        countdown = 4
                        for (i in 4 downTo 1) {
                            countdown = i
                            delay(1000)
                        }
                        currentPhase = NostrilPhase.RIGHT_EXHALE
                    }
                    NostrilPhase.RIGHT_EXHALE -> {
                        countdown = 6
                        for (i in 6 downTo 1) {
                            countdown = i
                            delay(1000)
                        }
                        currentPhase = NostrilPhase.RIGHT_INHALE
                    }
                    NostrilPhase.RIGHT_INHALE -> {
                        countdown = 4
                        for (i in 4 downTo 1) {
                            countdown = i
                            delay(1000)
                        }
                        currentPhase = NostrilPhase.LEFT_EXHALE
                    }
                    NostrilPhase.LEFT_EXHALE -> {
                        countdown = 6
                        for (i in 6 downTo 1) {
                            countdown = i
                            delay(1000)
                        }
                        currentPhase = NostrilPhase.LEFT_INHALE
                        cycles++
                    }
                }
            }
            if (cycles >= 30) {
                isRunning = false
            }
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("交替鼻孔呼吸") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = getNostrilPhaseText(currentPhase),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = getNostrilPhaseInstruction(currentPhase),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Nostril
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Canvas(
                        modifier = Modifier
                            .size(80.dp)
                            .scale(leftScale)
                    ) {
                        drawCircle(
                            color = if (currentPhase == NostrilPhase.LEFT_INHALE) 
                                MaterialTheme.colorScheme.primary 
                            else 
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            radius = size.minDimension / 2,
                            style = Stroke(width = 6.dp.toPx())
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "左鼻孔",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (currentPhase == NostrilPhase.LEFT_INHALE || currentPhase == NostrilPhase.LEFT_EXHALE)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Center Timer
                Text(
                    text = countdown.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                
                // Right Nostril
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Canvas(
                        modifier = Modifier
                            .size(80.dp)
                            .scale(rightScale)
                    ) {
                        drawCircle(
                            color = if (currentPhase == NostrilPhase.RIGHT_INHALE) 
                                MaterialTheme.colorScheme.primary 
                            else 
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            radius = size.minDimension / 2,
                            style = Stroke(width = 6.dp.toPx())
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "右鼻孔",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (currentPhase == NostrilPhase.RIGHT_INHALE || currentPhase == NostrilPhase.RIGHT_EXHALE)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "已完成 ${cycles} 个循环",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    FloatingActionButton(
                        onClick = { isRunning = !isRunning },
                        containerColor = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(
                            imageVector = if (isRunning) Icons.Default.Stop else Icons.Default.PlayArrow,
                            contentDescription = if (isRunning) "停止" else "开始",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    
                    if (isRunning) {
                        FloatingActionButton(
                            onClick = {
                                isRunning = false
                                currentPhase = NostrilPhase.LEFT_INHALE
                                countdown = 4
                                cycles = 0
                            },
                            containerColor = MaterialTheme.colorScheme.secondary
                        ) {
                            Text(
                                text = "重置",
                                color = MaterialTheme.colorScheme.onSecondary,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }
            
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
                        text = "呼吸指导",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "• 用拇指按住右鼻孔，左鼻孔吸气4秒\n• 松开右鼻孔，按住左鼻孔呼气6秒\n• 用拇指按住左鼻孔，右鼻孔吸气4秒\n• 松开左鼻孔，按住右鼻孔呼气6秒\n• 交替进行5-6分钟",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

enum class NostrilPhase {
    LEFT_INHALE, RIGHT_EXHALE, RIGHT_INHALE, LEFT_EXHALE
}

@Composable
private fun getNostrilPhaseText(phase: NostrilPhase): String {
    return when (phase) {
        NostrilPhase.LEFT_INHALE -> "左鼻孔吸气"
        NostrilPhase.RIGHT_EXHALE -> "右鼻孔呼气"
        NostrilPhase.RIGHT_INHALE -> "右鼻孔吸气"
        NostrilPhase.LEFT_EXHALE -> "左鼻孔呼气"
    }
}

@Composable
private fun getNostrilPhaseInstruction(phase: NostrilPhase): String {
    return when (phase) {
        NostrilPhase.LEFT_INHALE -> "用拇指按住右鼻孔，左鼻孔缓慢吸气"
        NostrilPhase.RIGHT_EXHALE -> "松开右鼻孔，按住左鼻孔，缓慢呼气"
        NostrilPhase.RIGHT_INHALE -> "用拇指按住左鼻孔，右鼻孔缓慢吸气"
        NostrilPhase.LEFT_EXHALE -> "松开左鼻孔，按住右鼻孔，缓慢呼气"
    }
}
