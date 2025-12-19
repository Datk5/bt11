package com.datute.baitap11.repository

import com.datute.baitap11.data.dao.UserDao
import com.datute.baitap11.data.entity.User

class UserRepository(private val dao: UserDao) {

    suspend fun register(user: User) {
        dao.insert(user)
    }

    suspend fun login(email: String, password: String): User? {
        return dao.login(email, password)
    }
}
