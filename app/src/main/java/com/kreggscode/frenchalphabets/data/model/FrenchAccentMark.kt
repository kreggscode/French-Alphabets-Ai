package com.kreggscode.frenchalphabets.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "french_accent_marks")
data class FrenchAccentMark(
    @PrimaryKey
    val name: String,                    // L'Accent Aigu
    val englishName: String,             // Acute Accent
    val symbol: String,                  // ´
    val vowels: String,                  // "é" (stored as comma-separated)
    val purpose: String,
    val affectsPronunciation: Boolean,
    val historicalContext: String?,      // For circumflex
    val rules: String,
    val commonMistakes: String
)
