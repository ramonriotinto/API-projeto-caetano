package com.example.projetoC.features.institutions.service

import com.example.projetoC.features.institutions.dto.CreateInstitutionRequest
import com.example.projetoC.features.institutions.dto.InstitutionResponse
import com.example.projetoC.features.institutions.dto.UpdateInstitutionRequest

interface IInstitutionService {
    fun createInstitution(createInstitutionRequest: CreateInstitutionRequest, currentUserLogin: String): InstitutionResponse

    fun findAllInstitutions(currentUserLogin: String): List<InstitutionResponse>

    fun findInstitutionById(currentUserLogin: String, id: Long): InstitutionResponse

    fun findInstitutionByCurrentUser(currentUserLogin: String): InstitutionResponse

    fun updateInstitution(currentUserLogin: String, id: Long, updateRequest: UpdateInstitutionRequest): InstitutionResponse

    fun deleteInstitution(currentUserLogin: String, id: Long)
}