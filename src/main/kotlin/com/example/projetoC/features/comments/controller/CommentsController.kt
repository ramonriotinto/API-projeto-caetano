package com.example.projetoC.features.comments.controller

import com.example.projetoC.features.comments.dto.CommentsResponse
import com.example.projetoC.features.comments.dto.CreateCommentsRequest
import com.example.projetoC.features.comments.dto.UpdateCommentsRequest
import com.example.projetoC.features.comments.service.ICommentsService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/comments")
class CommentsController(
    private val commentService: ICommentsService
) {

    @Operation(
        summary = "Criar comentário",
        description = "Cria um novo comentário",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "Comentário criado com sucesso"
            ),
            ApiResponse(
                responseCode = "400",
                description = "Dados inválidos"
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
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createComment(
        @RequestBody createCommentRequest: CreateCommentsRequest,
        authentication: Authentication
    ): CommentsResponse {
        return commentService.createComment(createCommentRequest, authentication.name)
    }

    @Operation(
        summary = "Listar todos os comentários",
        description = "Retorna todos os comentários",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de comentários retornada com sucesso"
            ),
        ]
    )
    @GetMapping
    fun getAllComments(): List<CommentsResponse> {
        return commentService.findAllComments()
    }

    @Operation(
        summary = "Buscar comentário por ID",
        description = "Retorna um comentário específico pelo ID",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Comentário encontrado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Comentário não encontrado"
            )
        ]
    )
    @GetMapping("/{id}")
    fun getCommentById(
        @PathVariable id: Long,
        authentication: Authentication
    ): CommentsResponse {
        return commentService.findCommentById(authentication.name, id)
    }

    @Operation(
        summary = "Atualizar comentário",
        description = "Atualiza os dados de um comentário",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Comentário atualizado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Comentário não encontrado"
            )
        ]
    )
    @PutMapping("/{id}")
    fun updateComment(
        @PathVariable id: Long,
        @RequestBody updateRequest: UpdateCommentsRequest,
        authentication: Authentication
    ): CommentsResponse {
        return commentService.updateComment(authentication.name, id, updateRequest)
    }

    @Operation(
        summary = "Deletar comentário",
        description = "Deleta um comentário",
        responses = [
            ApiResponse(
                responseCode = "204",
                description = "Comentário deletado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas dono do comentário ou administradores"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Comentário não encontrado"
            )
        ]
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteComment(
        @PathVariable id: Long,
        authentication: Authentication
    ) {
        commentService.deleteComment(authentication.name, id)
    }

    @Operation(
        summary = "Listar comentários por usuário",
        description = "Retorna todos os comentários de um usuário específico",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de comentários retornada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            )
        ]
    )
    @GetMapping("/user/{userId}")
    fun getCommentsByUser(
        @PathVariable userId: Long,
        authentication: Authentication
    ): List<CommentsResponse> {
        return commentService.findCommentsByUser(authentication.name, userId)
    }
}