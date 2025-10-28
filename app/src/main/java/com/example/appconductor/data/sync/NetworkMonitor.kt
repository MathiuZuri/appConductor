package com.example.appconductor.data.sync

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Singleton
class NetworkMonitor @Inject constructor() {
    private val _connected = MutableStateFlow(true)
    val connected: StateFlow<Boolean> = _connected

    fun setConnected(value: Boolean) { _connected.value = value }
}