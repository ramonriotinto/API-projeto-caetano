package com.example.projetoC.features.auth.dto

import io.swagger.v3.oas.annotations.media.Schema
import kotlinx.serialization.Serializable

@Schema(description = "Requisição de login")
@Serializable
data class LoginRequest(
    @Schema(description = "Login do usuário", example = "usuario123")
    val login: String,

    @Schema(description = "Senha do usuário", example = "senha123")
    val password: String
)
