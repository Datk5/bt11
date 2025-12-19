package com.datute.baitap11.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.datute.baitap11.data.AppDatabase
import com.datute.baitap11.data.entity.Todo
import com.datute.baitap11.repository.TodoRepository
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = TodoRepository(AppDatabase.getInstance(application).todoDao())

    fun todos(userId: Int): LiveData<List<Todo>> = repo.getTodos(userId)

    fun add(title: String, userId: Int) {
        viewModelScope.launch { repo.add(title.trim(), userId) }
    }

    fun toggleCompleted(todo: Todo, checked: Boolean) {
        viewModelScope.launch { repo.update(todo.copy(completed = checked)) }
    }

    fun edit(todo: Todo, newTitle: String) {
        viewModelScope.launch { repo.update(todo.copy(title = newTitle.trim())) }
    }

    fun delete(todo: Todo) {
        viewModelScope.launch { repo.delete(todo) }
    }
}
