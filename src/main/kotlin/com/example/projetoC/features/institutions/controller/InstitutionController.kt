package com.example.projetoC.features.institutions.controller

import com.example.projetoC.features.institutions.dto.CreateInstitutionRequest
import com.example.projetoC.features.institutions.dto.InstitutionResponse
import com.example.projetoC.features.institutions.dto.UpdateInstitutionRequest
import com.example.projetoC.features.institutions.service.IInstitutionService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/institutions")
class InstitutionController(
    private val institutionService: IInstitutionService
) {

    @Operation(
        summary = "Criar instituição",
        description = "Cria uma nova instituição",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "Instituição criada com sucesso"
            ),
            ApiResponse(
                responseCode = "400",
                description = "Dados inválidos ou CNPJ já existe"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas administradores"
            )
        ]
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createInstitution(
        @RequestBody createInstitutionRequest: CreateInstitutionRequest,
        authentication: Authentication
    ): InstitutionResponse {
        return institutionService.createInstitution(createInstitutionRequest, authentication.name)
    }

    @Operation(
        summary = "Listar todas as instituições",
        description = "Retorna todas as instituições",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de instituições retornada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas administradores"
            )
        ]
    )
    @GetMapping
    fun getAllInstitutions(authentication: Authentication): List<InstitutionResponse> {
        return institutionService.findAllInstitutions(authentication.name)
    }

    @Operation(
        summary = "Buscar instituição por ID",
        description = "Retorna uma instituição específica pelo ID (apenas dono ou administradores)",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Instituição encontrada"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Instituição não encontrada"
            )
        ]
    )
    @GetMapping("/{id}")
    fun getInstitutionById(
        @PathVariable id: Long,
        authentication: Authentication
    ): InstitutionResponse {
        return institutionService.findInstitutionById(authentication.name, id)
    }

    @Operation(
        summary = "Atualizar instituição",
        description = "Atualiza os dados de uma instituição",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Instituição atualizada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Instituição não encontrada"
            )
        ]
    )
    @PutMapping("/{id}")
    fun updateInstitution(
        @PathVariable id: Long,
        @RequestBody updateRequest: UpdateInstitutionRequest,
        authentication: Authentication
    ): InstitutionResponse {
        return institutionService.updateInstitution(authentication.name, id, updateRequest)
    }

    @Operation(
        summary = "Deletar instituição",
        description = "Deleta uma instituição",
        responses = [
            ApiResponse(
                responseCode = "204",
                description = "Instituição deletada com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas administradores"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Instituição não encontrada"
            )
        ]
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteInstitution(
        @PathVariable id: Long,
        authentication: Authentication
    ) {
        institutionService.deleteInstitution(authentication.name, id)
    }
}