package com.kreggscode.frenchalphabets.data.model

data class NasalSound(
    val spelling: String,                // "an", "en", "on", "un"
    val ipa: String,                     // [ɑ̃], [ɔ̃], [ɛ̃], [œ̃]
    val explanation: String
)
