package com.kreggscode.finnishalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.finnishalphabets.data.api.ChatMessage
import com.kreggscode.finnishalphabets.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {
    
    val messages: StateFlow<List<ChatMessage>> = chatRepository.messages
    val isLoading: StateFlow<Boolean> = chatRepository.isLoading
    
    fun sendMessage(message: String) {
        viewModelScope.launch {
            chatRepository.sendMessage(message)
        }
    }
    
    fun clearMessages() {
        chatRepository.clearMessages()
    }
}
