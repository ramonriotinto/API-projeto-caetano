package com.example.projetoC.features.users.entities

import com.example.projetoC.features.comments.entities.CommentsEntity
import com.example.projetoC.features.institutions.entities.InstitutionEntity
import jakarta.persistence.*
import kotlinx.serialization.Serializable
import org.springframework.security.crypto.password.PasswordEncoder

@Serializable
@Entity(name = "users")
data class UserEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false, length = 90)
    var name: String?,

    @Column(nullable = false, length = 50, unique = true)
    val login: String,

    @Column(nullable = false, length = 100)
    val password: String,

    @Column
    var active: Boolean?,

    @Column(length = 100)
    var email: String?,

    @Column(length = 100)
    var linkImage: String?,

    @Column(length = 15)
    var telephone: String? = null,

    @Column()
    val superUser: Boolean,

    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
    var institution: InstitutionEntity? = null,

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = [CascadeType.ALL])
    var comments: List<CommentsEntity> = mutableListOf()
) {
    fun checkPassword(rawPassword: String, passwordEncoder: PasswordEncoder): Boolean {
        return passwordEncoder.matches(rawPassword, this.password)
    }
}
