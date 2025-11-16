package com.example.models

import kotlinx.serialization.Serializable

@Serializable // Анотація для автоматичної JSON-серіалізації
data class Message(val id: Int, val text: String)