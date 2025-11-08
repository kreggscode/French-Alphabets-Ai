package com.kreggscode.frenchalphabets.data.model

data class AccentVariation(
    val letter: String,                  // é, è, ê, ë
    val accentType: AccentType,
    val ipa: String,                     // [e], [ɛ]
    val usage: String
)
