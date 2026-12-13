package com.wajahatnaeem.flashernova.common.types.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.wajahatnaeem.flashernova.common.types.room.updates.Update
import com.wajahatnaeem.flashernova.common.types.room.updates.UpdateDao

@Database(entities = [Update::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun updateDao(): UpdateDao
}
