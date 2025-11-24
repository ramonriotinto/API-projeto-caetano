package com.example.projetoC.features.events.entities

import com.example.projetoC.features.institutions.entities.InstitutionEntity
import jakarta.persistence.*
import kotlinx.serialization.Serializable

@Serializable
@Entity(name = "events")
data class EventsEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, updatable = false)
    var date: String? = null,

    @Column(length = 15)
    var time: String?,

    @Column(nullable = false, length = 150)
    var address: String?,

    @Column(length = 15)
    var telephone: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id", nullable = false)
    var institution: InstitutionEntity? = null
)
