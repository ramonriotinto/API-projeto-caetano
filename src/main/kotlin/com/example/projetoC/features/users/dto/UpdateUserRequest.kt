package com.example.projetoC.features.users.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Requisição de atualização do usuário")
data class UpdateUserRequest(
    @Schema(description = "Nome do usuário")
    val name: String?,

    @Schema(description = "Email do usuário")
    val email: String?,

    @Schema(description = "Link para imagem do perfil do usuário")
    val linkImage: String?,

    @Schema(description = "Número de contato do usuário")
    val telephone: String?,

    @Schema(description = "Usuário ativo(true) ou não ativo(false)")
    val active: Boolean?
)
