package com.kreggscode.frenchalphabets.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "french_letters")
data class FrenchLetter(
    @PrimaryKey
    val uppercase: String,               // E
    val lowercase: String,               // e
    val ipa: String,                     // [ə], [e], [ɛ]
    val englishApproximation: String,
    val position: Int,                   // 1-26
    val pronunciationNotes: String
)
