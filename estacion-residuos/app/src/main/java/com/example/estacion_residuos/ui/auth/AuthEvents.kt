package com.example.estacion_residuos.ui.auth

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

object AuthEvents {
    private val _events = MutableSharedFlow<Unit>(replay = 0, extraBufferCapacity = 1)
    val logoutEvent = _events.asSharedFlow()

    fun triggerLogout() {
        _events.tryEmit(Unit)
    }
}