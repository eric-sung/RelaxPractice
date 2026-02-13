package com.relaxpractice.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "anxiety_episodes")
data class AnxietyEpisode(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: LocalDateTime,
    val intensity: Int, // 1-10 scale
    val duration: Int, // in minutes
    val symptoms: List<String>, // JSON string of symptom tags
    val triggers: List<String>, // JSON string of trigger tags
    val notes: String = "",
    val location: String = "",
    val weather: String = "",
    val sleepHours: Float = 0f,
    val caffeineIntake: Int = 0, // in cups
    val stressLevel: Int = 0 // 1-10 scale before episode
)
