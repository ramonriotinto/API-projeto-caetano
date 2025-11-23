package com.example.projetoC.features.space.controller

import com.example.projetoC.features.space.dto.CreateSpaceRequest
import com.example.projetoC.features.space.dto.SpaceResponse
import com.example.projetoC.features.space.dto.UpdateSpaceRequest
import com.example.projetoC.features.space.service.ISpaceService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.security.core.Authentication

@RestController
@RequestMapping("/spaces")
class SpaceController(
    private val spaceService: ISpaceService
) {

    @Operation(
        summary = "Criar espaço",
        description = "Cria um novo espaço em uma instituição",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "Espaço criado com sucesso"
            ),
            ApiResponse(
                responseCode = "400",
                description = "Dados inválidos ou nome já existe na instituição"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            )
        ]
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createSpace(
        @RequestBody createSpaceRequest: CreateSpaceRequest,
        authentication: Authentication
    ): SpaceResponse {
        return spaceService.createSpace(createSpaceRequest, authentication.name)
    }

    @Operation(
        summary = "Listar todos os espaços",
        description = "Retorna todos os espaços (apenas administradores)",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de espaços retornada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas administradores"
            )
        ]
    )
    @GetMapping
    fun getAllSpaces(authentication: Authentication): List<SpaceResponse> {
        return spaceService.findAllSpaces(authentication.name)
    }

    @Operation(
        summary = "Buscar espaço por ID",
        description = "Retorna um espaço específico pelo ID",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Espaço encontrado"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Espaço não encontrado"
            )
        ]
    )
    @GetMapping("/{id}")
    fun getSpaceById(
        @PathVariable id: Long,
        authentication: Authentication
    ): SpaceResponse {
        return spaceService.findSpaceById(authentication.name, id)
    }

    @Operation(
        summary = "Listar espaços por instituição",
        description = "Retorna todos os espaços de uma instituição específica",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de espaços retornada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            )
        ]
    )
    @GetMapping("/institution/{institutionId}")
    fun getSpacesByInstitution(
        @PathVariable institutionId: Long,
        authentication: Authentication
    ): List<SpaceResponse> {
        return spaceService.findSpacesByInstitution(authentication.name, institutionId)
    }

    @Operation(
        summary = "Atualizar espaço",
        description = "Atualiza os dados de um espaço",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Espaço atualizado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Espaço não encontrado"
            )
        ]
    )
    @PutMapping("/{id}")
    fun updateSpace(
        @PathVariable id: Long,
        @RequestBody updateRequest: UpdateSpaceRequest,
        authentication: Authentication
    ): SpaceResponse {
        return spaceService.updateSpace(authentication.name, id, updateRequest)
    }

    @Operation(
        summary = "Deletar espaço",
        description = "Deleta um espaço",
        responses = [
            ApiResponse(
                responseCode = "204",
                description = "Espaço deletado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Espaço não encontrado"
            )
        ]
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteSpace(
        @PathVariable id: Long,
        authentication: Authentication
    ) {
        spaceService.deleteSpace(authentication.name, id)
    }
}