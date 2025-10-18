package com.yourcompany.roomtest.repository

import com.yourcompany.roomtest.storage.RoomTestEntity
import kotlinx.coroutines.flow.Flow

interface RoomTestRepository {
    suspend fun insertRoomTest(roomTestEntity: RoomTestEntity)
    fun getAllRoomTests(): Flow<List<RoomTestEntity>>
    fun getRoomTestCount(): Flow<Int>
    suspend fun deleteRoomTest(roomTestEntity: RoomTestEntity)
}
