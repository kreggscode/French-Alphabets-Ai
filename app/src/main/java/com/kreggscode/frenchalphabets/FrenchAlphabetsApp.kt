package com.kreggscode.frenchalphabets

import android.app.Application
import com.kreggscode.frenchalphabets.data.local.FrenchAlphabetsDatabase
import com.kreggscode.frenchalphabets.data.repository.AIRepository
import com.kreggscode.frenchalphabets.data.repository.FrenchDataRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FrenchAlphabetsApp : Application() {
    private val database by lazy { FrenchAlphabetsDatabase.getDatabase(this) }
    val frenchDataRepository by lazy {
        FrenchDataRepository(
            database.frenchLetterDao(),
            database.frenchAccentMarkDao(),
            database.frenchWordDao()
        )
    }
    val aiRepository by lazy { AIRepository(database.chatMessageDao()) }

    override fun onCreate() {
        super.onCreate()
        // Initialize database with pre-populated data
        CoroutineScope(Dispatchers.IO).launch {
            frenchDataRepository.initializeData()
        }
    }
}
