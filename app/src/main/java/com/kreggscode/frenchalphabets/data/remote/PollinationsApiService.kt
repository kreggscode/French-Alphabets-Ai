package com.kreggscode.frenchalphabets.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface PollinationsApiService {
    @GET("{prompt}")
    suspend fun getSimpleText(
        @Path("prompt", encoded = true) prompt: String,
        @Query("model") model: String = "openai",
        @Query("temperature") temperature: Float = 1.0f,
        @Query("seed") seed: Int? = null
    ): String

    @POST("openai")
    suspend fun getChatCompletion(
        @Body request: ChatRequest
    ): ChatResponse
}

data class ChatRequest(
    val model: String = "openai",
    val messages: List<Message>,
    val temperature: Float = 1.0f,
    val max_tokens: Int = 1000,
    val stream: Boolean = false
)

data class Message(
    val role: String,
    val content: String
)

data class ChatResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: Message,
    val finish_reason: String?
)
