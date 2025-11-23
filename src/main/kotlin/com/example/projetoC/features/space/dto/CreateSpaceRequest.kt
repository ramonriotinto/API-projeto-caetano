package com.example.projetoC.features.space.dto

data class CreateSpaceRequest(
    val name: String,
    val capacity: Int?,
    val location: String?,
    val spaceType: String?,
    val status: String?,
    val accessibility: Boolean?,
    val institutionId: Long
)
