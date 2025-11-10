package com.example.projetoC.features.auth.dto

import io.swagger.v3.oas.annotations.media.Schema
import kotlinx.serialization.Serializable

@Schema(description = "Resposta de login")
@Serializable
data class LoginResponse(
    @Schema(description = "Token JWT")
    val token: String,

    val type: String = "Bearer",

    @Schema(description = "Login do usuário")
    val login: String,

    @Schema(description = "Nome do usuário")
    val name: String?,

    @Schema(description = "ID do usuário")
    val id: Long?,
)
