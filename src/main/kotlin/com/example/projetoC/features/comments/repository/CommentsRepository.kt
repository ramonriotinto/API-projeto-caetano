package com.example.projetoC.features.comments.repository

import com.example.projetoC.features.comments.entities.CommentsEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CommentsRepository : JpaRepository<CommentsEntity, Long> {
    fun findByUserId(userId: Long): List<CommentsEntity>
}