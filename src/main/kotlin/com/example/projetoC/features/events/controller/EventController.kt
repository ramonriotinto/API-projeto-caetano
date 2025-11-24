package com.example.projetoC.features.events.controller

import com.example.projetoC.features.events.dto.CreateEventRequest
import com.example.projetoC.features.events.dto.EventResponse
import com.example.projetoC.features.events.dto.UpdateEventRequest
import com.example.projetoC.features.events.service.IEventService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import org.springframework.http.HttpStatus
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/events")
class EventController(
    private val eventService: IEventService
) {

    @Operation(
        summary = "Criar evento",
        description = "Cria um novo evento",
        responses = [
            ApiResponse(
                responseCode = "201",
                description = "Evento criado com sucesso"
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
                description = "Instituição não encontrada"
            )
        ]
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createEvent(
        @RequestBody createEventRequest: CreateEventRequest,
        authentication: Authentication
    ): EventResponse {
        return eventService.createEvent(createEventRequest, authentication.name)
    }

    @Operation(
        summary = "Listar todos os eventos",
        description = "Retorna todos os eventos (apenas administradores)",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Lista de eventos retornada com sucesso"
            ),
        ]
    )
    @GetMapping
    fun getAllEvents(authentication: Authentication): List<EventResponse> {
        return eventService.findAllEvents(authentication.name)
    }

    @Operation(
        summary = "Buscar evento por ID",
        description = "Retorna um evento específico pelo ID (apenas dono da instituição ou administradores)",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Evento encontrado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Evento não encontrada"
            )
        ]
    )
    @GetMapping("/{id}")
    fun getEventById(
        @PathVariable id: Long,
        authentication: Authentication
    ): EventResponse {
        return eventService.findEventById(authentication.name, id)
    }

    @Operation(
        summary = "Atualizar evento",
        description = "Atualiza os dados de um evento",
        responses = [
            ApiResponse(
                responseCode = "200",
                description = "Evento atualizado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Evento não encontrada"
            )
        ]
    )
    @PutMapping("/{id}")
    fun updateEvent(
        @PathVariable id: Long,
        @RequestBody updateRequest: UpdateEventRequest,
        authentication: Authentication
    ): EventResponse {
        return eventService.updateEvent(authentication.name, id, updateRequest)
    }

    @Operation(
        summary = "Deletar evento",
        description = "Deleta um evento",
        responses = [
            ApiResponse(
                responseCode = "204",
                description = "Evento deletado com sucesso"
            ),
            ApiResponse(
                responseCode = "403",
                description = "Acesso negado - apenas administradores ou dono da instituição"
            ),
            ApiResponse(
                responseCode = "404",
                description = "Evento não encontrada"
            )
        ]
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteEvent(
        @PathVariable id: Long,
        authentication: Authentication
    ) {
        eventService.deleteEvent(authentication.name, id)
    }
}