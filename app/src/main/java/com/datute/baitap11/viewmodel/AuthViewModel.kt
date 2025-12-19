package com.datute.baitap11.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.datute.baitap11.data.AppDatabase
import com.datute.baitap11.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = AuthRepository(AppDatabase.getInstance(application).userDao())

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    private val _loginUserId = MutableLiveData<Int>()
    val loginUserId: LiveData<Int> = _loginUserId

    fun register(email: String, password: String) {
        viewModelScope.launch {
            val res = repo.register(email.trim(), password)
            _message.value = if (res.isSuccess) "Đăng ký thành công" else (res.exceptionOrNull()?.message ?: "Đăng ký thất bại")
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repo.login(email.trim(), password)
            if (user != null) {
                _loginUserId.value = user.id
            } else {
                _message.value = "Sai email hoặc mật khẩu"
            }
        }
    }
}
