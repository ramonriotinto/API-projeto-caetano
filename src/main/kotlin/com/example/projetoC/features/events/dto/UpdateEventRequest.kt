package com.example.projetoC.features.events.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdateEventRequest(
    val date: String? = null,
    val time: String? = null,
    val address: String? = null,
    val telephone: String? = null
)
