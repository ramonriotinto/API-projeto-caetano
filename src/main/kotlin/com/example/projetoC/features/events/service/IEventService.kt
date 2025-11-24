package com.example.projetoC.features.events.service

import com.example.projetoC.features.events.dto.CreateEventRequest
import com.example.projetoC.features.events.dto.EventResponse
import com.example.projetoC.features.events.dto.UpdateEventRequest

interface IEventService {
    fun createEvent(createEventRequest: CreateEventRequest, currentUserLogin: String): EventResponse

    fun findAllEvents(currentUserLogin: String): List<EventResponse>

    fun findEventById(currentUserLogin: String, id: Long): EventResponse

    fun updateEvent(currentUserLogin: String, id: Long, updateRequest: UpdateEventRequest): EventResponse

    fun deleteEvent(currentUserLogin: String, id: Long)
}