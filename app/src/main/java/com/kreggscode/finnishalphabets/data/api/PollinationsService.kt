package com.kreggscode.finnishalphabets.data.api

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val model: String = "openai",
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 500
)

@Serializable
data class ChatChoice(
    val message: ChatMessage
)

@Serializable
data class ChatResponse(
    val choices: List<ChatChoice>
)

@Singleton
class PollinationsService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val baseUrl = "https://text.pollinations.ai"
    private val json = Json { ignoreUnknownKeys = true }
    
    suspend fun sendChatMessage(
        messages: List<ChatMessage>,
        systemPrompt: String = DEFAULT_SYSTEM_PROMPT
    ): String {
        return try {
            val allMessages = listOf(
                ChatMessage("system", systemPrompt)
            ) + messages
            
            val request = ChatRequest(
                model = "openai",
                messages = allMessages,
                temperature = 1.0, // CRITICAL: Must be 1.0 for balanced responses
                max_tokens = 500
            )
            
            val response: HttpResponse = httpClient.post("$baseUrl/openai") {
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            
            val chatResponse: ChatResponse = json.decodeFromString(response.bodyAsText())
            chatResponse.choices.firstOrNull()?.message?.content 
                ?: "I apologize, but I couldn't generate a response. Please try again."
        } catch (e: Exception) {
            getFallbackResponse()
        }
    }
    
    suspend fun analyzeImage(imageUrl: String, question: String): String {
        return try {
            val messages = listOf(
                ChatMessage("user", question)
            )
            
            // For image analysis, we'll use a simple text response
            // In production, you'd send the image as base64 or URL
            sendChatMessage(messages, SCANNER_SYSTEM_PROMPT)
        } catch (e: Exception) {
            "Unable to analyze image. Please try again."
        }
    }
    
    private fun getFallbackResponse(): String {
        val fallbacks = listOf(
            "Tervetuloa! (Welcome!) I'm here to help you learn Finnish. What would you like to know?",
            "Hei! Finnish is a beautiful language with unique features. How can I assist you today?",
            "Moi! Let's explore the Finnish language together. What interests you?",
            "Hyvää päivää! I'm your Finnish language assistant. Ask me anything!",
            "Kiitos for using this app! I'm here to help with Finnish language and culture."
        )
        return fallbacks.random()
    }
    
    companion object {
        private const val DEFAULT_SYSTEM_PROMPT = """
You are an expert Finnish language teacher and cultural guide. You specialize in:
- Teaching the Finnish alphabet and pronunciation
- Explaining Finnish grammar (including the 15 cases)
- Sharing Finnish culture, history, and traditions
- Helping with Finnish vocabulary and common phrases
- Explaining the unique features of Finnish (vowel harmony, no articles, etc.)

Be friendly, encouraging, and provide clear explanations. Use examples when helpful.
When discussing pronunciation, use simple phonetic guides.
Share interesting facts about Finnish culture and language.
Keep responses concise but informative.
"""
        
        private const val SCANNER_SYSTEM_PROMPT = """
You are a Finnish translation assistant. When given an object or image description:
1. Provide the Finnish word for the object
2. Give the English translation
3. Include pronunciation guide
4. Add a brief, interesting fact about the word or object if relevant

Format your response clearly with Finnish word, English translation, and pronunciation.
"""
    }
}
