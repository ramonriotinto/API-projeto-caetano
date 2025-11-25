package com.example.projetoC.features.comments.entities

import com.example.projetoC.features.users.entities.UserEntity
import jakarta.persistence.*
import kotlinx.serialization.Serializable

@Serializable
@Entity(name = "comments")
data class CommentsEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column()
    var description: String?,

    @Column(nullable = false, updatable = false)
    var date: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: UserEntity? = null
)
