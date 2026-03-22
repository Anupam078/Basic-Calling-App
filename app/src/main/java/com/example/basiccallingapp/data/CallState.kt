package com.example.basiccallingapp.data

sealed class CallState {
    object Idle : CallState()
    data class Calling(val number: String) : CallState()
    data class Ringing(val callerName: String) : CallState()
    data class Active(val startTimeMs: Long) : CallState()
    object Ended : CallState()
}
