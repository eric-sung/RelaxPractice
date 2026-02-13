package com.relaxpractice.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface AnxietyDao {
    @Query("SELECT * FROM anxiety_episodes ORDER BY timestamp DESC")
    fun getAllEpisodes(): Flow<List<AnxietyEpisode>>

    @Query("SELECT * FROM anxiety_episodes WHERE timestamp >= :startDate ORDER BY timestamp DESC")
    fun getEpisodesSince(startDate: LocalDateTime): Flow<List<AnxietyEpisode>>

    @Query("SELECT * FROM anxiety_episodes ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getRecentEpisodes(limit: Int): List<AnxietyEpisode>

    @Insert
    suspend fun insertEpisode(episode: AnxietyEpisode): Long

    @Update
    suspend fun updateEpisode(episode: AnxietyEpisode)

    @Delete
    suspend fun deleteEpisode(episode: AnxietyEpisode)

    @Query("DELETE FROM anxiety_episodes WHERE id = :id")
    suspend fun deleteEpisodeById(id: Long)

    @Query("SELECT COUNT(*) FROM anxiety_episodes")
    suspend fun getEpisodeCount(): Int

    @Query("SELECT AVG(intensity) FROM anxiety_episodes WHERE timestamp >= :startDate")
    suspend fun getAverageIntensitySince(startDate: LocalDateTime): Float?

    @Query("SELECT symptoms FROM anxiety_episodes")
    suspend fun getAllSymptoms(): List<String>

    @Query("SELECT triggers FROM anxiety_episodes")
    suspend fun getAllTriggers(): List<String>
}
