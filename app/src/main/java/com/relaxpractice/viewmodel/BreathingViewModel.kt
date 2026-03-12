package com.relaxpractice.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.relaxpractice.screens.BreathingPhase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BreathingViewModel : ViewModel() {
    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    private val _currentPhase = MutableStateFlow(BreathingPhase.INHALE)
    val currentPhase: StateFlow<BreathingPhase> = _currentPhase.asStateFlow()

    private val _countdown = MutableStateFlow(4)
    val countdown: StateFlow<Int> = _countdown.asStateFlow()

    private val _cycles = MutableStateFlow(0)
    val cycles: StateFlow<Int> = _cycles.asStateFlow()

    private var breathingJob: Job? = null

    fun startBreathing() {
        if (_isRunning.value) return

        _isRunning.value = true
        breathingJob = viewModelScope.launch {
            while (_isRunning.value && _cycles.value < 50) {
                when (_currentPhase.value) {
                    BreathingPhase.INHALE -> {
                        _countdown.value = 4
                        for (i in 4 downTo 1) {
                            if (!_isRunning.value) break
                            _countdown.value = i
                            delay(1000)
                        }
                        if (_isRunning.value) {
                            _currentPhase.value = BreathingPhase.HOLD
                        }
                    }
                    BreathingPhase.HOLD -> {
                        _countdown.value = 2
                        for (i in 2 downTo 1) {
                            if (!_isRunning.value) break
                            _countdown.value = i
                            delay(1000)
                        }
                        if (_isRunning.value) {
                            _currentPhase.value = BreathingPhase.EXHALE
                        }
                    }
                    BreathingPhase.EXHALE -> {
                        _countdown.value = 6
                        for (i in 6 downTo 1) {
                            if (!_isRunning.value) break
                            _countdown.value = i
                            delay(1000)
                        }
                        if (_isRunning.value) {
                            _currentPhase.value = BreathingPhase.INHALE
                            _cycles.value += 1
                        }
                    }
                }
            }
            if (_cycles.value >= 50) {
                _isRunning.value = false
            }
        }
    }

    fun stopBreathing() {
        _isRunning.value = false
        breathingJob?.cancel()
    }

    fun resetBreathing() {
        stopBreathing()
        _currentPhase.value = BreathingPhase.INHALE
        _countdown.value = 4
        _cycles.value = 0
    }

    override fun onCleared() {
        super.onCleared()
        breathingJob?.cancel()
    }
}
