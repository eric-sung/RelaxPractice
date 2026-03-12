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
import com.relaxpractice.constants.AppConstants
import com.relaxpractice.screens.BreathingPhase
import com.relaxpractice.viewmodel.BreathingViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Breathing426Screen(navController: NavController) {
    val breathingViewModel: BreathingViewModel = viewModel()
    
    val isRunning by breathingViewModel.isRunning.collectAsState()
    val currentPhase by breathingViewModel.currentPhase.collectAsState()
    val countdown by breathingViewModel.countdown.collectAsState()
    val cycles by breathingViewModel.cycles.collectAsState()
    
    val scale by animateFloatAsState(
        targetValue = when (currentPhase) {
            BreathingPhase.INHALE -> 1.5f
            BreathingPhase.HOLD -> 1.5f
            BreathingPhase.EXHALE -> 0.8f
        },
        animationSpec = tween(
            durationMillis = when (currentPhase) {
                BreathingPhase.INHALE -> AppConstants.INHALE_DURATION
                BreathingPhase.HOLD -> AppConstants.HOLD_DURATION
                BreathingPhase.EXHALE -> AppConstants.EXHALE_DURATION
            },
            easing = LinearEasing
        ),
        label = "breathing_scale"
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("4-2-6 呼吸法") },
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
                    text = getPhaseText(currentPhase),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = getPhaseInstruction(currentPhase),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(200.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .size(200.dp)
                        .scale(scale)
                ) {
                    drawCircle(
                        color = MaterialTheme.colorScheme.primary,
                        radius = size.minDimension / 2,
                        style = Stroke(width = 8.dp.toPx())
                    )
                }
                
                Text(
                    text = countdown.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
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
                        onClick = { 
                            if (isRunning) {
                                breathingViewModel.stopBreathing()
                            } else {
                                breathingViewModel.startBreathing()
                            }
                        },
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
                            onClick = { breathingViewModel.resetBreathing() },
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
                        text = "• 用鼻子缓慢吸气4秒，感受腹部鼓起\n• 屏息2秒\n• 用嘴巴缓慢呼气6秒\n• 重复5-10分钟",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

enum class BreathingPhase {
    INHALE, HOLD, EXHALE
}

@Composable
private fun getPhaseText(phase: BreathingPhase): String {
    return when (phase) {
        BreathingPhase.INHALE -> "吸气"
        BreathingPhase.HOLD -> "屏息"
        BreathingPhase.EXHALE -> "呼气"
    }
}

@Composable
private fun getPhaseInstruction(phase: BreathingPhase): String {
    return when (phase) {
        BreathingPhase.INHALE -> "用鼻子缓慢吸气，感受腹部鼓起"
        BreathingPhase.HOLD -> "保持呼吸，放松身体"
        BreathingPhase.EXHALE -> "用嘴巴缓慢呼气，释放压力"
    }
}
