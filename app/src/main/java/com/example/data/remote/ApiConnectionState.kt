package com.example.data.remote

enum class ApiConnectionState {
    CONNECTED,
    CONNECTING,
    DISCONNECTED,
    ERROR;

    fun getStatusLabel(languageCode: String = "en"): String {
        return when (this) {
            CONNECTED -> "API Connected • Phase-I"
            CONNECTING -> "Connecting • Phase-I REST"
            DISCONNECTED -> "API Offline • Local Data"
            ERROR -> "API Offline • Local Data"
        }
    }
}
