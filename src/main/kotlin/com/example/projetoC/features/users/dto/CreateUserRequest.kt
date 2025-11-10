package com.example.projetoC.features.users.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Requisição para criar usuário")
data class CreateUserRequest(
    @Schema(description = "Nome do usuário")
    val name: String,

    @Schema(description = "Login do usuário")
    val login: String,

    @Schema(description = "Senha do usuário")
    val password: String,

    @Schema(description = "Email do usuário")
    val email: String? = null,

    @Schema(description = "Link para imagem do perfil do usuário")
    val linkImage: String? = null,

    @Schema(description = "Número de contato do usuário")
    val telephone: String? = null
)
