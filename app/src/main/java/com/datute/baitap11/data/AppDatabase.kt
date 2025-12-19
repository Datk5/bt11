package com.datute.baitap11.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.datute.baitap11.data.dao.TodoDao
import com.datute.baitap11.data.dao.UserDao
import com.datute.baitap11.data.entity.Todo
import com.datute.baitap11.data.entity.User

@Database(entities = [User::class, Todo::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun todoDao(): TodoDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "todo_db"
                )
                .fallbackToDestructiveMigration() // Thêm dòng này để tự động xóa và tạo lại CSDL khi có thay đổi
                .build().also { INSTANCE = it }
            }
    }
}
