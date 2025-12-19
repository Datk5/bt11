package com.datute.baitap11.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.datute.baitap11.data.entity.Todo

@Dao
interface TodoDao {

    @Insert
    suspend fun insert(todo: Todo)

    @Update
    suspend fun update(todo: Todo)

    @Delete
    suspend fun delete(todo: Todo)

    @Query("SELECT * FROM todos WHERE userId = :userId ORDER BY id DESC")
    fun getTodos(userId: Int): LiveData<List<Todo>>
}
