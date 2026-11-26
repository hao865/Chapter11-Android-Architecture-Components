package com.example.chapter11androidarchitecturecomponents

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.asLiveData

import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Định nghĩa trạng thái của giao diện
data class NoteUiState(
    val notes: List<Note> = emptyList()
) {

    // Tính tổng số ghi chú
    val total: Int
        get() = notes.size
}


// ViewModel quản lý dữ liệu và logic ứng dụng
class NoteViewModel(
    private val repository: NoteRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    // 1. STATEFLOW
    // Theo dõi danh sách ghi chú từ Room
    val uiState: StateFlow<NoteUiState> =
        repository.getAllNotes()
            .map { notes ->
                NoteUiState(notes)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = NoteUiState()
            )


    // 2. LIVEDATA
    // Theo dõi tổng số ghi chú từ UiState
    val totalNotes: LiveData<Int> =
        uiState.map { state ->
            state.total
        }.asLiveData()


    // 3. SAVEDSTATEHANDLE
    // Lưu trạng thái nội dung đang nhập
    val inputText: StateFlow<String> =
        savedStateHandle.getStateFlow(
            "input_text",
            ""
        )


    // Hàm cập nhật nội dung ô nhập
    fun updateInput(text: String) {

        savedStateHandle["input_text"] = text
    }


    // 4. COROUTINES
    // Hàm thêm ghi chú vào cơ sở dữ liệu
    fun addNote() {

        val content = inputText.value.trim()

        // Kiểm tra nội dung rỗng
        if (content.isEmpty()) {
            return
        }

        // Thực hiện lưu dữ liệu bằng Coroutine
        viewModelScope.launch {

            repository.insertNote(
                Note(content = content)
            )

            // Xóa ô nhập sau khi lưu thành công
            if (inputText.value.trim() == content) {
                savedStateHandle["input_text"] = ""
            }
        }
    }


    // Hàm xóa ghi chú khỏi cơ sở dữ liệu
    fun deleteNote(note: Note) {

        viewModelScope.launch {

            repository.deleteNote(note)
        }
    }
}