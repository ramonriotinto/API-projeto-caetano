package com.example.projetoC.features.users.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Resposta de criação do usuário")
data class UserCreateResponse(
    @Schema(description = "ID do usuário")
    val id: Long?,

    @Schema(description = "Nome do usuário")
    val name: String?,

    @Schema(description = "Login do usuário")
    val login: String?,

    @Schema(description = "Usuário ativo(true) ou não ativo(false)")
    val active: Boolean?,

    @Schema(description = "Email do usuário")
    val email: String?,

    @Schema(description = "Link para imagem do perfil do usuário")
    val linkImage: String?,

    @Schema(description = "Contato do usuário")
    val telephone: String?
)
