package com.yourcompany.roomtest.storage

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RoomTestDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoomTest(roomTestEntity: RoomTestEntity)

    @Query("SELECT * FROM room_tests")
    fun loadRoomTests(): Flow<List<RoomTestEntity>>

    @Query("SELECT count(*) FROM room_tests")
    fun loadRoomTestCount(): Flow<Int>

    @Delete
    suspend fun deleteRoomTest(roomTestEntity: RoomTestEntity)
}
