package com.example.projetoC.features.comments.dto

import kotlinx.serialization.Serializable

@Serializable
data class CommentsResponse(
    val id: Long?,
    val description: String?,
    val date: String?,
    val userId: Long?,
    val userName: String?
)
