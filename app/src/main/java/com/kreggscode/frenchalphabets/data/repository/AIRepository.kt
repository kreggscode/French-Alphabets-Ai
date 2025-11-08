package com.kreggscode.frenchalphabets.data.repository

import com.kreggscode.frenchalphabets.data.local.ChatMessageDao
import com.kreggscode.frenchalphabets.data.model.ChatMessage
import com.kreggscode.frenchalphabets.data.remote.ChatRequest
import com.kreggscode.frenchalphabets.data.remote.Message
import com.kreggscode.frenchalphabets.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class AIRepository(private val chatMessageDao: ChatMessageDao) {
    val allMessages: Flow<List<ChatMessage>> = chatMessageDao.getAllMessages()

    suspend fun sendMessage(userMessage: String): Result<String> {
        return try {
            // Save user message
            chatMessageDao.insertMessage(
                ChatMessage(role = "user", content = userMessage)
            )

            // Prepare AI request with temperature = 1.0
            val request = ChatRequest(
                model = "openai",
                messages = listOf(
                    Message(role = "system", content = "You are a helpful French language teacher. Provide detailed, creative, and engaging explanations about French language, alphabet, accents, pronunciation, and vocabulary. Always include IPA pronunciation when relevant."),
                    Message(role = "user", content = userMessage)
                ),
                temperature = 1.0f,  // CRITICAL: Temperature set to 1.0 as required
                max_tokens = 1000
            )

            // Get AI response
            val response = RetrofitInstance.api.getChatCompletion(request)
            val aiMessage = response.choices.firstOrNull()?.message?.content 
                ?: "Sorry, I couldn't generate a response."

            // Save AI response
            chatMessageDao.insertMessage(
                ChatMessage(role = "assistant", content = aiMessage)
            )

            Result.success(aiMessage)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getContextualAIResponse(context: String, query: String): Result<String> {
        return try {
            val fullQuery = "$context\n\n$query"
            val request = ChatRequest(
                model = "openai",
                messages = listOf(
                    Message(role = "system", content = "You are a French language expert. Provide detailed explanations with examples, IPA pronunciation, and cultural context."),
                    Message(role = "user", content = fullQuery)
                ),
                temperature = 1.0f,  // CRITICAL: Temperature = 1.0
                max_tokens = 800
            )

            val response = RetrofitInstance.api.getChatCompletion(request)
            val aiMessage = response.choices.firstOrNull()?.message?.content 
                ?: "Sorry, I couldn't generate a response."

            Result.success(aiMessage)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun clearChatHistory() {
        chatMessageDao.deleteAllMessages()
    }
}
