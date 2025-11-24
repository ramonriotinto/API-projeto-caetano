package com.example.projetoC.features.events.repository

import com.example.projetoC.features.events.entities.EventsEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface EventRepository : JpaRepository<EventsEntity, Long> {
}