package com.example.projetoC.features.institutions.dto

import kotlinx.serialization.Serializable

@Serializable
data class InstitutionResponse(
    val id: Long?,
    val active: Boolean?,
    val name: String?,
    val cnpj: String,
    val type: Boolean?,
    val address: String?,
    val telephone: String?,
    val email: String?,
    val date: String?,
    val website: String?,
    val linkImageLogo: String?,
    val userId: Long?,
)
