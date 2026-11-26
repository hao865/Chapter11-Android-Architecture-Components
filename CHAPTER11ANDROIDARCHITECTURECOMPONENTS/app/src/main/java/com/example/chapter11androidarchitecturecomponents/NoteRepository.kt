package com.example.chapter11androidarchitecturecomponents

import kotlinx.coroutines.flow.Flow

// Định nghĩa các chức năng của Repository
interface NoteRepository {

    // Hàm lấy danh sách ghi chú
    fun getAllNotes(): Flow<List<Note>>

    // Hàm thêm ghi chú
    suspend fun insertNote(note: Note)

    // Hàm xóa ghi chú
    suspend fun deleteNote(note: Note)
}


// Triển khai Repository thông qua DAO
class NoteImplementation(
    private val noteDao: NoteDao
) : NoteRepository {

    // Hàm lấy danh sách ghi chú từ DAO
    override fun getAllNotes(): Flow<List<Note>> {
        return noteDao.getAllNotes()
    }

    // Hàm chuyển yêu cầu thêm ghi chú đến DAO
    override suspend fun insertNote(note: Note) {
        noteDao.insertNote(note)
    }

    // Hàm chuyển yêu cầu xóa ghi chú đến DAO
    override suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(note)
    }
}