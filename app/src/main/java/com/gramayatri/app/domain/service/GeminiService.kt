package com.gramayatri.app.domain.service

interface GeminiService {
    suspend fun getChatResponse(prompt: String): String
}
