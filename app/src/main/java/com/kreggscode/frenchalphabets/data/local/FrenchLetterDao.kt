package com.kreggscode.frenchalphabets.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kreggscode.frenchalphabets.data.model.FrenchLetter
import kotlinx.coroutines.flow.Flow

@Dao
interface FrenchLetterDao {
    @Query("SELECT * FROM french_letters ORDER BY position ASC")
    fun getAllLetters(): Flow<List<FrenchLetter>>

    @Query("SELECT * FROM french_letters WHERE uppercase = :letter")
    suspend fun getLetterByUppercase(letter: String): FrenchLetter?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(letters: List<FrenchLetter>)

    @Query("SELECT COUNT(*) FROM french_letters")
    suspend fun getCount(): Int
}
