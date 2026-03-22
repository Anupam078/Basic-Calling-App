package com.example.basiccallingapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.basiccallingapp.data.CallSessionManager
import com.example.basiccallingapp.data.CallState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val sessionManager = CallSessionManager.getInstance()
    
    val callState: StateFlow<CallState> = sessionManager.callState

    private val _dialedNumber = MutableStateFlow("")
    val dialedNumber: StateFlow<String> = _dialedNumber.asStateFlow()

    private val _timerDisplay = MutableStateFlow("00:00")
    val timerDisplay: StateFlow<String> = _timerDisplay.asStateFlow()

    private var timerJob: Job? = null
    private var simulationJob: Job? = null

    init {
        // Observe state changes to manage the timer
        viewModelScope.launch {
            callState.collect { state ->
                when (state) {
                    is CallState.Active -> startTimer(state.startTimeMs)
                    is CallState.Ended, CallState.Idle -> stopTimer()
                    else -> {} // Do nothing
                }
            }
        }
    }

    fun onKeypadPress(key: String) {
        if (_dialedNumber.value.length < 15) {
            _dialedNumber.value += key
        }
    }

    fun onBackspace() {
        val current = _dialedNumber.value
        if (current.isNotEmpty()) {
            _dialedNumber.value = current.dropLast(1)
        }
    }

    fun initiateCall() {
        if (_dialedNumber.value.isNotBlank()) {
            sessionManager.initiateCall(_dialedNumber.value)
            
            // Mock simulation: transition to active after 2 seconds
            simulationJob?.cancel()
            simulationJob = viewModelScope.launch {
                delay(2500) // Mocking network/recipient picking up
                if (callState.value is CallState.Calling) {
                    sessionManager.acceptCall()
                }
            }
        }
    }

    fun simulateIncomingCall() {
        sessionManager.simulateIncomingCall("Incoming: +123456789")
    }

    fun acceptCall() {
        sessionManager.acceptCall()
    }

    fun endCall() {
        simulationJob?.cancel()
        sessionManager.endCall()
        viewModelScope.launch {
            delay(1500) // Show Ended state briefly
            sessionManager.resetToIdle()
        }
    }

    private fun startTimer(startTime: Long) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                val elapsed = System.currentTimeMillis() - startTime
                val seconds = (elapsed / 1000) % 60
                val minutes = (elapsed / 1000) / 60
                _timerDisplay.value = String.format("%02d:%02d", minutes, seconds)
                delay(1000)
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        _timerDisplay.value = "00:00"
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        simulationJob?.cancel()
    }
}
