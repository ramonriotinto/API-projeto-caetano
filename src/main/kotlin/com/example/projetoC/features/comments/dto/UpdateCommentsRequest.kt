package com.example.projetoC.features.comments.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdateCommentsRequest(
    val description: String?
)
