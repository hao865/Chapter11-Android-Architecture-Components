package com.example.chapter11androidarchitecturecomponents

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Khai báo cơ sở dữ liệu Room
@Database(
    entities = [Note::class],
    version = 1,
    exportSchema = false
)
abstract class NoteDatabase : RoomDatabase() {

    // Hàm cung cấp đối tượng DAO
    abstract fun noteDao(): NoteDao

    companion object {

        // Lưu đối tượng cơ sở dữ liệu duy nhất
        @Volatile
        private var INSTANCE: NoteDatabase? = null

        // Hàm khởi tạo hoặc lấy cơ sở dữ liệu đã tồn tại
        fun getDatabase(context: Context): NoteDatabase {

            return INSTANCE ?: synchronized(this) {

                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "shopping_database"
                ).build().also {

                    // Lưu lại đối tượng vừa tạo
                    INSTANCE = it
                }
            }
        }
    }
}