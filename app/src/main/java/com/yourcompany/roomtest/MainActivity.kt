package com.yourcompany.roomtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.yourcompany.roomtest.repository.RoomTestRepositoryImpl
import com.yourcompany.roomtest.storage.RoomTestEntity
import com.yourcompany.roomtest.storage.RoomTestDatabase
import com.yourcompany.roomtest.ui.theme.RoomTestApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val roomTestDatabase =
            Room.databaseBuilder(applicationContext, RoomTestDatabase::class.java, "room_test_db").build()
        val repository = RoomTestRepositoryImpl(roomTestDatabase.roomTestDao())
        setContent {
            RoomTestApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel =
                        viewModel<RoomTestViewModel>(factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                return RoomTestViewModel(repository) as T
                            }
                        })
                    RoomTest(viewModel, Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RoomTest(viewModel: RoomTestViewModel, modifier: Modifier = Modifier) {
    RoomTestScreen(
        uiState = viewModel.uiState.collectAsState().value,
        onSaveRoomTest = {
            viewModel.insertRoomTest(it)
        },
        onDeleteRoomTest = {
            viewModel.deleteRoomTest(it)
        },
        modifier = modifier
    )
}

@Composable
fun RoomTestScreen(
    uiState: RoomTestViewModel.UiState,
    onSaveRoomTest: (RoomTestEntity) -> Unit,
    onDeleteRoomTest: (RoomTestEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    // Green color scheme
    val primaryGreen = Color(0xFF4CAF50)
    val lightGreen = Color(0xFF81C784)
    val deleteRed = Color(0xFFEF5350)
    val textFieldBackground = Color(0xFFE8F5E9)
    
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            var roomTestText by remember {
                mutableStateOf("")
            }
            // Row layout for input field and Save button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextField(
                    value = roomTestText,
                    onValueChange = {
                        roomTestText = it
                    },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Enter text...") },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = textFieldBackground,
                        unfocusedContainerColor = textFieldBackground,
                        focusedIndicatorColor = primaryGreen,
                        unfocusedIndicatorColor = lightGreen
                    ),
                    shape = MaterialTheme.shapes.medium
                )
                Button(
                    onClick = {
                        if (roomTestText.isNotEmpty()) {
                            onSaveRoomTest(RoomTestEntity(roomTest = roomTestText))
                            roomTestText = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primaryGreen
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(text = "Save", color = Color.White)
                }
            }
        }
        items(uiState.roomTests.size) { index ->
            // Card with saved text and Delete button
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = lightGreen.copy(alpha = 0.3f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = uiState.roomTests[index].roomTest,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF2E7D32)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onDeleteRoomTest(uiState.roomTests[index])
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = deleteRed
                        ),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(text = "Delete", color = Color.White)
                    }
                }
            }
        }
    }
}
