package com.example.projetoC.features.space.entities

import com.example.projetoC.features.institutions.entities.InstitutionEntity
import jakarta.persistence.*
import kotlinx.serialization.Serializable

@Serializable
@Entity(name = "spaces")
data class SpaceEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, length = 90)
    var name: String?,

    @Column()
    var capacity: Int?,

    @Column()
    var location: String?,

    @Column()
    var spaceType: String?,

    @Column()
    var status: String?,

    @Column(nullable = false, updatable = false)
    var createDate: String? = null,

    @Column()
    var accessibility: Boolean?,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id")
    var institution: InstitutionEntity? = null
)
