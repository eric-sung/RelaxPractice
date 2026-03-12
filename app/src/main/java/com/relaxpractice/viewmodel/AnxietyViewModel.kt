package com.relaxpractice.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.relaxpractice.data.database.AnxietyEpisode
import com.relaxpractice.data.repository.AnxietyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class AnxietyViewModel(
    private val repository: AnxietyRepository
) : ViewModel() {

    private val _episodes = MutableStateFlow<List<AnxietyEpisode>>(emptyList())
    val episodes: StateFlow<List<AnxietyEpisode>> = _episodes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        loadEpisodes()
    }

    private fun loadEpisodes() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                repository.getAllEpisodes().collect { episodes ->
                    _episodes.value = episodes
                }
            } catch (e: Exception) {
                _errorMessage.value = "加载数据失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun saveEpisode(episode: AnxietyEpisode) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                repository.insertEpisode(episode)
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "保存失败: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteEpisode(episode: AnxietyEpisode) {
        viewModelScope.launch {
            try {
                repository.deleteEpisode(episode)
            } catch (e: Exception) {
                _errorMessage.value = "删除失败: ${e.message}"
            }
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }
}

class AnxietyViewModelFactory(
    private val repository: AnxietyRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnxietyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AnxietyViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
