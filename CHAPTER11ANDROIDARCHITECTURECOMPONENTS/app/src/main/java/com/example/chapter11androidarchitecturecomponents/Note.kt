package com.example.chapter11androidarchitecturecomponents

import androidx.room.Entity
import androidx.room.PrimaryKey

// Định nghĩa bảng notes trong cơ sở dữ liệu Room
@Entity(tableName = "notes")
data class Note(

    // Khóa chính tự động tăng
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Nội dung ghi chú
    val content: String
)