package com.example.projetoC.features.space.dto

data class SpaceResponse(
    val id: Long?,
    val name: String?,
    val capacity: Int?,
    val location: String?,
    val spaceType: String?,
    val status: String?,
    val createDate: String?,
    val accessibility: Boolean?,
    val institutionId: Long?
)
