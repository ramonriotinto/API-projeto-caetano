package com.example.projetoC.features.institutions.entities

import com.example.projetoC.features.events.entities.EventsEntity
import com.example.projetoC.features.space.entities.SpaceEntity
import com.example.projetoC.features.users.entities.UserEntity
import jakarta.persistence.*
import kotlinx.serialization.Serializable

@Serializable
@Entity(name = "institutions")
data class InstitutionEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column
    var active: Boolean?,

    @Column(nullable = false, length = 200)
    var name: String?,

    @Column(nullable = false, length = 14)
    val cnpj: String,

    @Column
    var type: Boolean?,

    @Column(nullable = false, length = 150)
    var address: String?,

    @Column(length = 15)
    var telephone: String? = null,

    @Column(length = 150)
    var email: String?,

    @Column(nullable = false, updatable = false)
    var date: String? = null,

    @Column(length = 150)
    var website: String?,

    @Column(length = 2000)
    var linkImageLogo: String?,

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    var user: UserEntity? = null,

    @OneToMany(mappedBy = "institution", cascade = [CascadeType.ALL], orphanRemoval = true)
    var spaces: List<SpaceEntity> = mutableListOf(),

    @OneToMany(mappedBy = "institution", cascade = [CascadeType.ALL], orphanRemoval = true)
    var events: List<EventsEntity> = mutableListOf(),
) {
    fun breakRelationship() {
        this.user?.institution = null
        this.user = null
    }
}
