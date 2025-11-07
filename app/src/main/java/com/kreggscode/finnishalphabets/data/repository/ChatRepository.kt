package com.kreggscode.finnishalphabets.data.repository

import com.kreggscode.finnishalphabets.data.api.ChatMessage
import com.kreggscode.finnishalphabets.data.api.PollinationsService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val pollinationsService: PollinationsService
) {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    suspend fun sendMessage(userMessage: String): Result<String> {
        return try {
            _isLoading.value = true
            
            // Add user message
            val newUserMessage = ChatMessage("user", userMessage)
            _messages.value = _messages.value + newUserMessage
            
            // Keep only last 5 messages for context (10 total with responses)
            val recentMessages = _messages.value.takeLast(10)
            
            // Get AI response
            val response = pollinationsService.sendChatMessage(recentMessages)
            
            // Add assistant message
            val assistantMessage = ChatMessage("assistant", response)
            _messages.value = _messages.value + assistantMessage
            
            _isLoading.value = false
            Result.success(response)
        } catch (e: Exception) {
            _isLoading.value = false
            Result.failure(e)
        }
    }
    
    fun clearMessages() {
        _messages.value = emptyList()
    }
    
    suspend fun analyzeScannedObject(objectName: String): String {
        return pollinationsService.analyzeImage(
            "",
            "Translate '$objectName' to Finnish and provide pronunciation."
        )
    }
}
