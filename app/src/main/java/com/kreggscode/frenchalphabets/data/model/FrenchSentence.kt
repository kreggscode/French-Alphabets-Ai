package com.kreggscode.frenchalphabets.data.model

data class FrenchSentence(
    val french: String,
    val ipa: String,
    val english: String,
    val literal: String?,                // Literal translation if different
    val context: String,
    val formality: Formality
)
