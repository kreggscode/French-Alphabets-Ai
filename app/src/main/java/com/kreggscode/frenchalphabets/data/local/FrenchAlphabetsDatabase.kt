package com.kreggscode.frenchalphabets.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.kreggscode.frenchalphabets.data.model.ChatMessage
import com.kreggscode.frenchalphabets.data.model.FrenchAccentMark
import com.kreggscode.frenchalphabets.data.model.FrenchLetter
import com.kreggscode.frenchalphabets.data.model.FrenchWord

@Database(
    entities = [FrenchLetter::class, FrenchAccentMark::class, FrenchWord::class, ChatMessage::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FrenchAlphabetsDatabase : RoomDatabase() {
    abstract fun frenchLetterDao(): FrenchLetterDao
    abstract fun frenchAccentMarkDao(): FrenchAccentMarkDao
    abstract fun frenchWordDao(): FrenchWordDao
    abstract fun chatMessageDao(): ChatMessageDao

    companion object {
        @Volatile
        private var INSTANCE: FrenchAlphabetsDatabase? = null

        fun getDatabase(context: Context): FrenchAlphabetsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FrenchAlphabetsDatabase::class.java,
                    "french_alphabets_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
