package com.example.projetoC.features.institutions.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateInstitutionRequest(
    val name: String,
    val cnpj: String,
    val type: Boolean?,
    val address: String,
    val telephone: String? = null,
    val email: String?,
    val website: String? = null,
    val linkImageLogo: String? = null,
    val userId: Long,
)
