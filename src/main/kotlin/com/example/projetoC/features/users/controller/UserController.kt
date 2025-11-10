package com.example.projetoC.features.users.controller

import com.example.projetoC.features.users.dto.CreateUserRequest
import com.example.projetoC.features.users.dto.UpdateUserRequest
import com.example.projetoC.features.users.dto.UserCreateResponse
import com.example.projetoC.features.users.dto.UserResponse
import com.example.projetoC.features.users.service.IUserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
class UserController (
    private val userService: IUserService
) {

    @Operation(
        summary = "Criar usuário",
        description = "Cria um novo usuário (endpoint público - não requer autenticação)",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "Usuário criado com sucesso",
                content = [Content(schema = Schema(implementation = UserCreateResponse::class))]
            ),
            ApiResponse(
                responseCode = "400",
                description = "Dados inválidos ou login já existe"
            )
        ]
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createUser(@RequestBody createUserRequest: CreateUserRequest): UserCreateResponse {
        return userService.createUser(createUserRequest)
    }

    @Operation(
        summary = "Listar todos os usuários",
        description = "Retorna todos os usuários (apenas para super usuários)",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de usuários retornada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas super usuários"
            )
        ]
    )
    @GetMapping
    fun getAllUsers(authentication: Authentication): List<UserResponse> {
        return userService.findAllUsers(authentication.name)
    }

    @Operation(
        summary = "Buscar usuário por ID",
        description = "Retorna um usuário específico pelo ID",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Usuário encontrado"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - usuário só pode ver seus próprios dados"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Usuário não encontrado"
            )
        ]
    )
    @GetMapping("/{id}")
    fun getUserById(@PathVariable id: Long, authentication: Authentication): UserResponse {
        return userService.findUserById(authentication.name, id)
    }

    @Operation(
        summary = "Atualizar usuário",
        description = "Atualiza os dados de um usuário",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Usuário atualizado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Usuário não encontrado"
            )
        ]
    )
    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id: Long,
        @RequestBody updateRequest: UpdateUserRequest,
        authentication: Authentication
    ): UserResponse {
        return userService.updateUser(authentication.name, id, updateRequest)
    }

    @Operation(
        summary = "Deletar usuário",
        description = "Deleta um usuário (apenas para super usuários)",
        responses = [
            ApiResponse(
                responseCode = "204",
                description = "Usuário deletado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas super usuários"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Usuário não encontrado"
            )
        ]
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteUser(@PathVariable id: Long, authentication: Authentication) {
        userService.deleteUser(authentication.name, id)
    }

}