package com.example.projetoC.features.institutions.service

import com.example.projetoC.features.users.exceptions.AccessDeniedException
import com.example.projetoC.features.institutions.dto.CreateInstitutionRequest
import com.example.projetoC.features.institutions.dto.InstitutionResponse
import com.example.projetoC.features.institutions.dto.UpdateInstitutionRequest
import com.example.projetoC.features.institutions.entities.InstitutionEntity
import com.example.projetoC.features.institutions.exceptions.InstitutionNotFoundException
import com.example.projetoC.features.institutions.repository.InstitutionRepository
import com.example.projetoC.features.users.exceptions.UserNotFoundException
import com.example.projetoC.features.users.service.IUserService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Service
class InstitutionServiceImpl (
    private val repository: InstitutionRepository,
    private val userService: IUserService
) : IInstitutionService {

    override fun createInstitution(createInstitutionRequest: CreateInstitutionRequest, currentUserLogin: String): InstitutionResponse {
        val currentUser = userService.getCurrentUser(currentUserLogin)
        val targetUser = userService.findUserById(currentUserLogin, createInstitutionRequest.userId)

        if (currentUser.id != targetUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para atualizar este usuário")
        }

        if (repository.existsByCnpj(createInstitutionRequest.cnpj)) {
            throw IllegalArgumentException("CNPJ já cadastrado")
        }

        if (repository.existsByUserId(createInstitutionRequest.userId)) {
            throw IllegalArgumentException("Usuário já possui instituição")
        }

        val institution = InstitutionEntity(
            name = createInstitutionRequest.name,
            cnpj = createInstitutionRequest.cnpj,
            type = createInstitutionRequest.type,
            address = createInstitutionRequest.address,
            telephone = createInstitutionRequest.telephone,
            email = createInstitutionRequest.email,
            website = createInstitutionRequest.website,
            linkImageLogo = createInstitutionRequest.linkImageLogo,
            active = true,
            date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
            user = currentUser
        )

        val savedInstitution = repository.save(institution)

        return savedInstitution.toResponse()
    }

    override fun findAllInstitutions(currentUserLogin: String): List<InstitutionResponse> {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        if (!currentUser.superUser) {
            throw AccessDeniedException("Apenas administradores podem listar todas as instituições")
        }

        return repository.findAll().map { it.toResponse() }
    }

    override fun findInstitutionById(currentUserLogin: String, id: Long): InstitutionResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("User not found")

        val institution = repository.findById(id)
            .orElseThrow { InstitutionNotFoundException("Institution not found") }

        if (institution.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode visualizar sua própria instituição")
        }

        return institution.toResponse()
    }

    override fun updateInstitution(currentUserLogin: String, id: Long, updateRequest: UpdateInstitutionRequest): InstitutionResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("User not found")

        val existingInstitution = repository.findById(id)
            .orElseThrow { InstitutionNotFoundException("Institution not found") }

        if (existingInstitution.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode atualizar sua própria instituição")
        }

        val updatedInstitution = repository.save(
            InstitutionEntity(
                id = existingInstitution.id,
                name = updateRequest.name ?: existingInstitution.name,
                cnpj = existingInstitution.cnpj, // CNPJ não pode ser alterado
                type = updateRequest.type ?: existingInstitution.type,
                address = updateRequest.address ?: existingInstitution.address,
                telephone = updateRequest.telephone ?: existingInstitution.telephone,
                email = updateRequest.email ?: existingInstitution.email,
                website = updateRequest.website ?: existingInstitution.website,
                linkImageLogo = updateRequest.linkImageLogo ?: existingInstitution.linkImageLogo,
                active = updateRequest.active ?: existingInstitution.active,
                date = existingInstitution.date, // Mantém a data original
                user = existingInstitution.user
            )
        )

        return updatedInstitution.toResponse()
    }

    @Transactional
    override fun deleteInstitution(currentUserLogin: String, id: Long) {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("User not found")

        if (!currentUser.superUser) {
            throw AccessDeniedException("Apenas administradores podem deletar instituições")
        }

        if (!repository.existsById(id)) {
            throw InstitutionNotFoundException("Instituição não encontrada com ID: $id")
        }

        repository.hardDeleteById(id)
    }

    override fun findInstitutionByCurrentUser(currentUserLogin: String): InstitutionResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("User not found")

        val institution = repository.findByUserId(currentUser.id!!)
            .orElseThrow { InstitutionNotFoundException("Institution not found for current user") }

        return institution.toResponse()
    }

    private fun InstitutionEntity.toResponse(): InstitutionResponse {
        return InstitutionResponse(
            id = this.id,
            active = this.active,
            name = this.name,
            cnpj = this.cnpj,
            type = this.type,
            address = this.address,
            telephone = this.telephone,
            email = this.email,
            date = this.date,
            website = this.website,
            linkImageLogo = this.linkImageLogo,
            userId = this.user?.id
        )
    }
}