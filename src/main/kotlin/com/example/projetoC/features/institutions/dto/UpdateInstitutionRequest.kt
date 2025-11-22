package com.example.projetoC.features.institutions.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdateInstitutionRequest(
    val name: String? = null,
    val type: Boolean? = null,
    val address: String? = null,
    val telephone: String? = null,
    val email: String? = null,
    val website: String? = null,
    val linkImageLogo: String? = null,
    val active: Boolean? = null
)
