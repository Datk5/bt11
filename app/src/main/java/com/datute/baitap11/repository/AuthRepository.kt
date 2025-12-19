package com.datute.baitap11.repository

import com.datute.baitap11.data.dao.UserDao
import com.datute.baitap11.data.entity.User

class AuthRepository(private val userDao: UserDao) {

    suspend fun register(email: String, password: String): Result<Unit> {
        val existed = userDao.findByEmail(email)
        if (existed != null) return Result.failure(IllegalStateException("Email đã tồn tại"))
        userDao.insert(User(email = email, password = password))
        return Result.success(Unit)
    }

    suspend fun login(email: String, password: String): User? {
        return userDao.login(email, password)
    }
}
