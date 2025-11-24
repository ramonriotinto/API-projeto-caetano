package com.example.projetoC.features.events.service

import com.example.projetoC.features.users.exceptions.AccessDeniedException
import com.example.projetoC.features.events.dto.CreateEventRequest
import com.example.projetoC.features.events.dto.EventResponse
import com.example.projetoC.features.events.dto.UpdateEventRequest
import com.example.projetoC.features.events.entities.EventsEntity
import com.example.projetoC.features.events.exceptions.EventNotFoundException
import com.example.projetoC.features.events.repository.EventRepository
import com.example.projetoC.features.institutions.repository.InstitutionRepository
import com.example.projetoC.features.users.service.IUserService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class EventServiceImpl(
    private val eventRepository: EventRepository,
    private val institutionRepository: InstitutionRepository,
    private val userService: IUserService
) : IEventService {

    override fun createEvent(createEventRequest: CreateEventRequest, currentUserLogin: String): EventResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val institution = institutionRepository.findById(createEventRequest.institutionId)
            .orElseThrow { IllegalArgumentException("Instituição não encontrada") }

        if (institution.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para criar eventos para esta instituição")
        }

        val event = EventsEntity(
            date = createEventRequest.date,
            time = createEventRequest.time,
            address = createEventRequest.address,
            telephone = createEventRequest.telephone,
            institution = institution
        )

        val savedEvent = eventRepository.save(event)

        return savedEvent.toResponse()
    }

    override fun findAllEvents(currentUserLogin: String): List<EventResponse> {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        return eventRepository.findAll().map { it.toResponse() }
    }

    override fun findEventById(currentUserLogin: String, id: Long): EventResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val event = eventRepository.findById(id)
            .orElseThrow { EventNotFoundException("Evento não encontrado") }

        return event.toResponse()
    }

    override fun updateEvent(currentUserLogin: String, id: Long, updateRequest: UpdateEventRequest): EventResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val existingEvent = eventRepository.findById(id)
            .orElseThrow { EventNotFoundException("Evento não encontrado") }

        if (existingEvent.institution?.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para atualizar este evento")
        }

        val updatedEvent = eventRepository.save(
            EventsEntity(
                id = existingEvent.id,
                date = updateRequest.date ?: existingEvent.date,
                time = updateRequest.time ?: existingEvent.time,
                address = updateRequest.address ?: existingEvent.address,
                telephone = updateRequest.telephone ?: existingEvent.telephone,
                institution = existingEvent.institution
            )
        )

        return updatedEvent.toResponse()
    }

    @Transactional
    override fun deleteEvent(currentUserLogin: String, id: Long) {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val event = eventRepository.findById(id)
            .orElseThrow { EventNotFoundException("Evento não encontrado") }

        if (event.institution?.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para deletar este evento")
        }

        eventRepository.deleteById(id)
    }

    private fun EventsEntity.toResponse(): EventResponse {
        return EventResponse(
            id = this.id,
            date = this.date,
            time = this.time,
            address = this.address,
            telephone = this.telephone,
            institutionId = this.institution?.id
        )
    }
}