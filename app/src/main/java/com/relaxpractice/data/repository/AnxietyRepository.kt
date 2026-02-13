package com.relaxpractice.data.repository

import com.relaxpractice.data.database.AnxietyDao
import com.relaxpractice.data.database.AnxietyEpisode
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

class AnxietyRepository(private val anxietyDao: AnxietyDao) {

    fun getAllEpisodes(): Flow<List<AnxietyEpisode>> = anxietyDao.getAllEpisodes()

    fun getEpisodesSince(startDate: LocalDateTime): Flow<List<AnxietyEpisode>> = 
        anxietyDao.getEpisodesSince(startDate)

    suspend fun getRecentEpisodes(limit: Int = 10): List<AnxietyEpisode> = 
        anxietyDao.getRecentEpisodes(limit)

    suspend fun insertEpisode(episode: AnxietyEpisode): Long = 
        anxietyDao.insertEpisode(episode)

    suspend fun updateEpisode(episode: AnxietyEpisode) = 
        anxietyDao.updateEpisode(episode)

    suspend fun deleteEpisode(episode: AnxietyEpisode) = 
        anxietyDao.deleteEpisode(episode)

    suspend fun deleteEpisodeById(id: Long) = 
        anxietyDao.deleteEpisodeById(id)

    suspend fun getEpisodeCount(): Int = 
        anxietyDao.getEpisodeCount()

    suspend fun getAverageIntensitySince(startDate: LocalDateTime): Float? = 
        anxietyDao.getAverageIntensitySince(startDate)

    suspend fun getAllSymptoms(): List<String> = 
        anxietyDao.getAllSymptoms()

    suspend fun getAllTriggers(): List<String> = 
        anxietyDao.getAllTriggers()
}
