package com.example.projetoC.features.users.service

import com.example.projetoC.features.users.dto.CreateUserRequest
import com.example.projetoC.features.users.dto.UpdateUserRequest
import com.example.projetoC.features.users.dto.UserCreateResponse
import com.example.projetoC.features.users.dto.UserResponse
import com.example.projetoC.features.users.entities.UserEntity

interface IUserService {
    fun createUser(createUserRequest: CreateUserRequest): UserCreateResponse
    fun findByLogin(login: String): UserEntity?
    fun authenticateUser(login: String, password: String): UserEntity
    fun findAllUsers(currentUserLogin: String): List<UserResponse>
    fun findUserById(currentUserLogin: String, id: Long): UserResponse
    fun updateUser(currentUserLogin: String, id: Long, updateRequest: UpdateUserRequest): UserResponse
    fun deleteUser(currentUserLogin: String, id: Long)
    fun getCurrentUser(login: String): UserEntity
}