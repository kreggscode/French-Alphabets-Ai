package com.kreggscode.frenchalphabets.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kreggscode.frenchalphabets.data.model.FrenchWord
import com.kreggscode.frenchalphabets.data.model.WordCategory
import kotlinx.coroutines.flow.Flow

@Dao
interface FrenchWordDao {
    @Query("SELECT * FROM french_words")
    fun getAllWords(): Flow<List<FrenchWord>>

    @Query("SELECT * FROM french_words WHERE category = :category")
    fun getWordsByCategory(category: WordCategory): Flow<List<FrenchWord>>

    @Query("SELECT * FROM french_words WHERE french LIKE '%' || :query || '%' OR english LIKE '%' || :query || '%'")
    fun searchWords(query: String): Flow<List<FrenchWord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<FrenchWord>)

    @Query("SELECT COUNT(*) FROM french_words")
    suspend fun getCount(): Int
}
