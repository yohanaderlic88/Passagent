package com.secure.passagent.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.secure.passagent.data.model.PasswordItem

@Database(
    entities = [PasswordItem::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class PasswordDatabase : RoomDatabase() {
    abstract fun passwordDao(): PasswordDao
}