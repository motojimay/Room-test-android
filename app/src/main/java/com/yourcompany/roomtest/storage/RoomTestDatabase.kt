package com.yourcompany.roomtest.storage

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [RoomTestEntity::class],
    version = 1
)
abstract class RoomTestDatabase : RoomDatabase() {
    abstract fun roomTestDao(): RoomTestDao
}