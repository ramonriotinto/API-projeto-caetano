package com.example.projetoC.features.space.service

import com.example.projetoC.features.space.dto.CreateSpaceRequest
import com.example.projetoC.features.space.dto.SpaceResponse
import com.example.projetoC.features.space.dto.UpdateSpaceRequest

interface ISpaceService {
    fun createSpace(createSpaceRequest: CreateSpaceRequest, currentUserLogin: String): SpaceResponse

    fun findAllSpaces(currentUserLogin: String): List<SpaceResponse>

    fun findSpaceById(currentUserLogin: String, id: Long): SpaceResponse

    fun updateSpace(currentUserLogin: String, id: Long, updateRequest: UpdateSpaceRequest): SpaceResponse

    fun deleteSpace(currentUserLogin: String, id: Long)

    fun findSpacesByInstitution(currentUserLogin: String, institutionId: Long): List<SpaceResponse>

}