package com.kreggscode.finnishalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.finnishalphabets.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {
    
    private val _scannedObject = MutableStateFlow("")
    val scannedObject: StateFlow<String> = _scannedObject.asStateFlow()
    
    private val _finnishTranslation = MutableStateFlow("")
    val finnishTranslation: StateFlow<String> = _finnishTranslation.asStateFlow()
    
    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()
    
    fun scanObject(objectName: String) {
        viewModelScope.launch {
            _isScanning.value = true
            _scannedObject.value = objectName
            
            // Get Finnish translation from AI
            val translation = chatRepository.analyzeScannedObject(objectName)
            _finnishTranslation.value = extractFinnishWord(translation)
            
            _isScanning.value = false
        }
    }
    
    private fun extractFinnishWord(response: String): String {
        // Simple extraction - in production, parse AI response properly
        val lines = response.split("\n")
        for (line in lines) {
            if (line.contains("Finnish", ignoreCase = true) && line.contains(":")) {
                return line.substringAfter(":").trim()
            }
        }
        return response.split("\n").firstOrNull() ?: response
    }
}
