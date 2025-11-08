package com.kreggscode.frenchalphabets.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "french_words")
data class FrenchWord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val french: String,                  // été
    val ipa: String,                     // [ete]
    val english: String,                 // summer
    val gender: Gender?,                 // MASCULINE or FEMININE
    val plural: String?,
    val accentMarks: String,             // "é" (comma-separated if multiple)
    val category: WordCategory,
    val exampleSentenceFrench: String?,
    val exampleSentenceEnglish: String?,
    val exampleSentenceIpa: String?
)
