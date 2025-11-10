package com.example.projetoC.features.users.repository

import com.example.projetoC.features.users.entities.UserEntity
import java.util.Optional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<UserEntity, Long>, JpaSpecificationExecutor<UserEntity> {
    fun findByLogin(login: String): Optional<UserEntity>
    fun existsByLogin(login: String): Boolean
}