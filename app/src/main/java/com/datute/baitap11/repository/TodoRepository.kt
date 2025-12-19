package com.datute.baitap11.repository

import androidx.lifecycle.LiveData
import com.datute.baitap11.data.dao.TodoDao
import com.datute.baitap11.data.entity.Todo

class TodoRepository(private val todoDao: TodoDao) {

    fun getTodos(userId: Int): LiveData<List<Todo>> = todoDao.getTodos(userId)

    suspend fun add(title: String, userId: Int) {
        todoDao.insert(Todo(title = title, userId = userId))
    }

    suspend fun update(todo: Todo) {
        todoDao.update(todo)
    }

    suspend fun delete(todo: Todo) {
        todoDao.delete(todo)
    }
}
