package com.example.basiccallingapp.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CallSessionManager private constructor() {
    
    private val _callState = MutableStateFlow<CallState>(CallState.Idle)
    val callState: StateFlow<CallState> = _callState.asStateFlow()

    fun initiateCall(number: String) {
        _callState.value = CallState.Calling(number)
    }

    fun simulateIncomingCall(callerName: String) {
        _callState.value = CallState.Ringing(callerName)
    }

    fun acceptCall() {
        if (_callState.value is CallState.Ringing || _callState.value is CallState.Calling) {
            _callState.value = CallState.Active(System.currentTimeMillis())
        }
    }

    fun endCall() {
        _callState.value = CallState.Ended
    }

    fun resetToIdle() {
        _callState.value = CallState.Idle
    }

    companion object {
        @Volatile
        private var instance: CallSessionManager? = null

        fun getInstance(): CallSessionManager {
            return instance ?: synchronized(this) {
                instance ?: CallSessionManager().also { instance = it }
            }
        }
    }
}
