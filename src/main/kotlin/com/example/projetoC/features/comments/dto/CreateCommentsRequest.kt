package com.example.projetoC.features.comments.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateCommentsRequest(
    val description: String
)
