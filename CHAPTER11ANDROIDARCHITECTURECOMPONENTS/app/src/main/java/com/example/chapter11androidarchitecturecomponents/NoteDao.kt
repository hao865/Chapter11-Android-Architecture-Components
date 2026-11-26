package com.example.chapter11androidarchitecturecomponents

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Insert
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    // Hàm lấy toàn bộ ghi chú và theo dõi thay đổi bằng Flow
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): Flow<List<Note>>

    // Hàm thêm ghi chú vào cơ sở dữ liệu
    @Insert
    suspend fun insertNote(note: Note)

    // Hàm xóa ghi chú khỏi cơ sở dữ liệu
    @Delete
    suspend fun deleteNote(note: Note)
}