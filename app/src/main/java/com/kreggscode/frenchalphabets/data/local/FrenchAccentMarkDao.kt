package com.kreggscode.frenchalphabets.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kreggscode.frenchalphabets.data.model.FrenchAccentMark
import kotlinx.coroutines.flow.Flow

@Dao
interface FrenchAccentMarkDao {
    @Query("SELECT * FROM french_accent_marks")
    fun getAllAccentMarks(): Flow<List<FrenchAccentMark>>

    @Query("SELECT * FROM french_accent_marks WHERE name = :name")
    suspend fun getAccentMarkByName(name: String): FrenchAccentMark?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(accentMarks: List<FrenchAccentMark>)

    @Query("SELECT COUNT(*) FROM french_accent_marks")
    suspend fun getCount(): Int
}
