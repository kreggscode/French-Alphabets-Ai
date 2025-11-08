package com.kreggscode.frenchalphabets.data.local

import androidx.room.TypeConverter
import com.kreggscode.frenchalphabets.data.model.Gender
import com.kreggscode.frenchalphabets.data.model.WordCategory

class Converters {
    @TypeConverter
    fun fromGender(gender: Gender?): String? {
        return gender?.name
    }

    @TypeConverter
    fun toGender(value: String?): Gender? {
        return value?.let { Gender.valueOf(it) }
    }

    @TypeConverter
    fun fromWordCategory(category: WordCategory): String {
        return category.name
    }

    @TypeConverter
    fun toWordCategory(value: String): WordCategory {
        return WordCategory.valueOf(value)
    }
}
