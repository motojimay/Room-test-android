package com.yourcompany.roomtest.repository

import com.yourcompany.roomtest.storage.RoomTestEntity
import com.yourcompany.roomtest.storage.RoomTestDao
import kotlinx.coroutines.flow.Flow

class RoomTestRepositoryImpl(private val roomTestDao: RoomTestDao) : RoomTestRepository {
    override suspend fun insertRoomTest(roomTestEntity: RoomTestEntity): Unit {
       return roomTestDao.insertRoomTest(roomTestEntity)
    }

    override fun getAllRoomTests(): Flow<List<RoomTestEntity>> {
        return roomTestDao.loadRoomTests()
    }

    override fun getRoomTestCount(): Flow<Int> {
        return roomTestDao.loadRoomTestCount()
    }

    override suspend fun deleteRoomTest(roomTestEntity: RoomTestEntity) {
        return roomTestDao.deleteRoomTest(roomTestEntity)
    }
}
