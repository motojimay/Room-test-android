package com.yourcompany.roomtest

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourcompany.roomtest.repository.RoomTestRepository
import com.yourcompany.roomtest.storage.RoomTestEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class RoomTestViewModel(
    private val roomTestRepository: RoomTestRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    init {
        viewModelScope.launch {
            val roomTestCount = roomTestRepository.getRoomTestCount()
            roomTestRepository.getAllRoomTests().combine(roomTestCount) { roomTests, count ->
                UiState(roomTests = roomTests.map { it }, roomTestCount = count)
            }.collectLatest {
                _uiState.emit(it)
            }
        }
    }

    fun insertRoomTest(roomTestEntity: RoomTestEntity) {
        viewModelScope.launch {
            roomTestRepository.insertRoomTest(roomTestEntity)
        }
    }

    fun deleteRoomTest(roomTestEntity: RoomTestEntity) {
        viewModelScope.launch {
            roomTestRepository.deleteRoomTest(roomTestEntity)
        }
    }

    data class UiState(
        val roomTests: List<RoomTestEntity> = emptyList(),
        val roomTestCount: Int = 0
    )
}
