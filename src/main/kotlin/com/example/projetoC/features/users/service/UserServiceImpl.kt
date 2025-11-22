package com.example.projetoC.features.users.service

import com.example.projetoC.features.users.exceptions.AccessDeniedException
import com.example.projetoC.features.users.exceptions.UserNotFoundException
import com.example.projetoC.features.users.dto.CreateUserRequest
import com.example.projetoC.features.users.dto.UpdateUserRequest
import com.example.projetoC.features.users.dto.UserCreateResponse
import com.example.projetoC.features.users.dto.UserResponse
import com.example.projetoC.features.users.entities.UserEntity
import com.example.projetoC.features.users.exceptions.AuthenticationException
import com.example.projetoC.features.users.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import java.lang.IllegalArgumentException

@Service
class UserServiceImpl(
    private val repository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : IUserService {

    override fun createUser(createUserRequest: CreateUserRequest): UserCreateResponse {
        if (repository.existsByLogin(createUserRequest.login)) {
            throw IllegalArgumentException("Login already exists")
        }

        val user = UserEntity(
            name = createUserRequest.name,
            login = createUserRequest.login,
            password = passwordEncoder.encode(createUserRequest.password),
            email = createUserRequest.email,
            linkImage = createUserRequest.linkImage,
            telephone = createUserRequest.telephone,
            active = true,
            superUser = false,
        )

        val savedUser = repository.save(user)

        return UserCreateResponse(
            id = savedUser.id,
            name = savedUser.name,
            login = savedUser.login,
            active = savedUser.active,
            email = savedUser.email,
            linkImage = savedUser.linkImage,
            telephone = savedUser.telephone
        )
    }

    override fun findByLogin(login: String): UserEntity? {
        return repository.findByLogin(login).orElse(null)
    }

    override fun authenticateUser(login: String, password: String): UserEntity {
        val user = findByLogin(login)
            ?: throw AuthenticationException("Login ou senha inválidos")

        if (user.active != true) {
            throw AuthenticationException("Usuário inativo")
        }

        if (!user.checkPassword(password, passwordEncoder)) {
            throw AuthenticationException("Login ou senha inválidos")
        }

        if (user.login.isNullOrBlank()) {
            throw AuthenticationException("Dados do usuário inconsistentes")
        }

        return user
    }

    override fun findAllUsers(currentUserLogin: String): List<UserResponse> {
        val currentUser = getCurrentUser(currentUserLogin)

        if (!currentUser.superUser) {
            throw AccessDeniedException("Apenas super usuários podem listar todos os usuários")
        }

        return repository.findAll().map { user ->
            UserResponse(
                id = user.id,
                name = user.name,
                login = user.login,
                active = user.active,
                email = user.email,
                linkImage = user.linkImage,
                telephone = user.telephone,
            )
        }
    }

    override fun findUserById(currentUserLogin: String, id: Long): UserResponse {
        val currentUser = getCurrentUser(currentUserLogin)
        val targetUser = repository.findById(id)
            .orElseThrow { UserNotFoundException("Usuário não encontrado") }

        if (currentUser.id != targetUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para acessar este usuário")
        }

        return targetUser.toResponse()
    }

    override fun updateUser(currentUserLogin: String, id: Long, updateRequest: UpdateUserRequest): UserResponse {
        val currentUser = getCurrentUser(currentUserLogin)
        val targetUser = repository.findById(id)
            .orElseThrow { UserNotFoundException("Usuário não encontrado") }

        if (currentUser.id != targetUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para atualizar este usuário")
        }

        val updatedUser = repository.save(
            UserEntity(
                id = targetUser.id,
                name = updateRequest.name ?: targetUser.name,
                login = targetUser.login,
                password = targetUser.password,
                active = if (currentUser.superUser) updateRequest.active ?: targetUser.active else targetUser.active,
                email = updateRequest.email ?: targetUser.email,
                linkImage = updateRequest.linkImage ?: targetUser.linkImage,
                telephone = updateRequest.telephone ?: targetUser.telephone,
                superUser = targetUser.superUser
            )
        )

        return updatedUser.toResponse()
    }

    override fun deleteUser(currentUserLogin: String, id: Long) {
        val currentUser = getCurrentUser(currentUserLogin)

        if (!currentUser.superUser) {
            throw AccessDeniedException("Apenas super usuários podem deletar usuários")
        }

        if (currentUser.id == id) {
            throw AccessDeniedException("Você não pode deletar sua própria conta")
        }

        if (!repository.existsById(id)) {
            throw UserNotFoundException("Usuário não encontrado")
        }

        repository.deleteById(id)
    }

    override fun getCurrentUser(login: String): UserEntity {
        val user = findByLogin(login)
        if (user == null) {
            throw UserNotFoundException("Usuário autenticado não encontrado")
        }
        return user
    }

    private fun UserEntity.toResponse(): UserResponse {
        return UserResponse(
            id = this.id,
            name = this.name,
            login = this.login,
            active = this.active,
            email = this.email,
            linkImage = this.linkImage,
            telephone = this.telephone,
        )
    }

}
