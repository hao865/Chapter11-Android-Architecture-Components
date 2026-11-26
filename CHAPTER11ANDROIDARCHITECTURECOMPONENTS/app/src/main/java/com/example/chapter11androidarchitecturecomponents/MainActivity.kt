package com.example.chapter11androidarchitecturecomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.material3.MaterialTheme

import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory


class MainActivity : ComponentActivity() {

    // Hàm khởi tạo ứng dụng
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // Khởi tạo cơ sở dữ liệu Room
        val database = NoteDatabase.getDatabase(this)

        // Khởi tạo Repository
        val repository = NoteImplementation(
            database.noteDao()
        )

        // Tạo Factory để cung cấp Repository
        // và SavedStateHandle cho ViewModel
        val factory = viewModelFactory {

            initializer {

                NoteViewModel(
                    repository = repository,
                    savedStateHandle = createSavedStateHandle()
                )
            }
        }

        // Khởi tạo giao diện Compose
        setContent {

            MaterialTheme {

                // Lấy ViewModel do Android quản lý
                val noteViewModel: NoteViewModel =
                    viewModel(factory = factory)

                // Hiển thị giao diện Shopping Notes
                NoteApp(viewModel = noteViewModel)
            }
        }
    }
}