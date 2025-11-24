package com.example.projetoC.features.events.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateEventRequest(
    val date: String,
    val time: String?,
    val address: String,
    val telephone: String?,
    val institutionId: Long
)
