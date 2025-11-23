package com.example.projetoC.features.space.service

import com.example.projetoC.features.institutions.repository.InstitutionRepository
import com.example.projetoC.features.space.dto.CreateSpaceRequest
import com.example.projetoC.features.space.dto.SpaceResponse
import com.example.projetoC.features.space.dto.UpdateSpaceRequest
import com.example.projetoC.features.space.entities.SpaceEntity
import com.example.projetoC.features.space.repository.SpaceRepository
import com.example.projetoC.features.users.exceptions.AccessDeniedException
import com.example.projetoC.features.users.exceptions.SpaceNotFoundException
import com.example.projetoC.features.users.service.IUserService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Service
class SpaceServiceImpl(
    private val spaceRepository: SpaceRepository,
    private val institutionRepository: InstitutionRepository,
    private val userService: IUserService
) : ISpaceService {

    override fun createSpace(createSpaceRequest: CreateSpaceRequest, currentUserLogin: String): SpaceResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val institution = institutionRepository.findById(createSpaceRequest.institutionId)
            .orElseThrow { IllegalArgumentException("Instituição não encontrada") }

        // Verifica se o usuário tem permissão para adicionar espaços nesta instituição
        if (institution.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você não tem permissão para adicionar espaços a esta instituição")
        }

        // Verifica se já existe um espaço com o mesmo nome na mesma instituição
        if (spaceRepository.existsByNameAndInstitutionId(createSpaceRequest.name, createSpaceRequest.institutionId)) {
            throw IllegalArgumentException("Já existe um espaço com este nome nesta instituição")
        }

        val space = SpaceEntity(
            name = createSpaceRequest.name,
            capacity = createSpaceRequest.capacity,
            location = createSpaceRequest.location,
            spaceType = createSpaceRequest.spaceType,
            status = createSpaceRequest.status ?: "AVAILABLE",
            accessibility = createSpaceRequest.accessibility,
            createDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
            institution = institution
        )

        val savedSpace = spaceRepository.save(space)
        return savedSpace.toResponse()
    }

    override fun findAllSpaces(currentUserLogin: String): List<SpaceResponse> {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        if (!currentUser.superUser) {
            throw AccessDeniedException("Apenas administradores podem listar todos os espaços")
        }

        return spaceRepository.findAll().map { it.toResponse() }
    }

    override fun findSpaceById(currentUserLogin: String, id: Long): SpaceResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val space = spaceRepository.findById(id)
            .orElseThrow { SpaceNotFoundException("Espaço não encontrado") }

        // Verifica se o usuário tem permissão para visualizar este espaço
        if (space.institution?.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode visualizar espaços da sua própria instituição")
        }

        return space.toResponse()
    }

    override fun updateSpace(currentUserLogin: String, id: Long, updateRequest: UpdateSpaceRequest): SpaceResponse {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val existingSpace = spaceRepository.findById(id)
            .orElseThrow { SpaceNotFoundException("Espaço não encontrado") }

        // Verifica se o usuário tem permissão para atualizar este espaço
        if (existingSpace.institution?.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode atualizar espaços da sua própria instituição")
        }

        // Verifica se o novo nome já existe na mesma instituição (se o nome foi alterado)
        updateRequest.name?.let { newName ->
            if (newName != existingSpace.name &&
                spaceRepository.existsByNameAndInstitutionId(newName, existingSpace.institution!!.id!!)) {
                throw IllegalArgumentException("Já existe um espaço com este nome nesta instituição")
            }
        }

        val updatedSpace = spaceRepository.save(
            SpaceEntity(
                id = existingSpace.id,
                name = updateRequest.name ?: existingSpace.name,
                capacity = updateRequest.capacity ?: existingSpace.capacity,
                location = updateRequest.location ?: existingSpace.location,
                spaceType = updateRequest.spaceType ?: existingSpace.spaceType,
                status = updateRequest.status ?: existingSpace.status,
                accessibility = updateRequest.accessibility ?: existingSpace.accessibility,
                createDate = existingSpace.createDate, /** mantendo a data original */
                institution = existingSpace.institution /** mantendo a mesma instituição */
            )
        )

        return updatedSpace.toResponse()
    }

    @Transactional
    override fun deleteSpace(currentUserLogin: String, id: Long) {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val space = spaceRepository.findById(id)
            .orElseThrow { SpaceNotFoundException("Espaço não encontrado") }

        // Verifica se o usuário tem permissão para deletar este espaço
        if (space.institution?.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode deletar espaços da sua própria instituição")
        }

        spaceRepository.deleteById(id)
    }

    override fun findSpacesByInstitution(currentUserLogin: String, institutionId: Long): List<SpaceResponse> {
        val currentUser = userService.findByLogin(currentUserLogin)
            ?: throw IllegalArgumentException("Usuário não encontrado")

        val institution = institutionRepository.findById(institutionId)
            .orElseThrow { IllegalArgumentException("Instituição não encontrada") }

        // Verifica se o usuário tem permissão para visualizar espaços desta instituição
        if (institution.user?.id != currentUser.id && !currentUser.superUser) {
            throw AccessDeniedException("Você só pode visualizar espaços da sua própria instituição")
        }

        return spaceRepository.findByInstitutionId(institutionId).map { it.toResponse() }
    }

    private fun SpaceEntity.toResponse(): SpaceResponse {
        return SpaceResponse(
            id = this.id,
            name = this.name,
            capacity = this.capacity,
            location = this.location,
            spaceType = this.spaceType,
            status = this.status,
            createDate = this.createDate,
            accessibility = this.accessibility,
            institutionId = this.institution?.id
        )
    }
}