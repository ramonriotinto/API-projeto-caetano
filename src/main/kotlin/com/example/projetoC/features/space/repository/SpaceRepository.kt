package com.example.projetoC.features.space.repository

import com.example.projetoC.features.space.entities.SpaceEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface SpaceRepository : JpaRepository<SpaceEntity, Long> {
    fun findByInstitutionId(institutionId: Long): List<SpaceEntity>

    fun existsByNameAndInstitutionId(name: String, institutionId: Long): Boolean

    fun findByIdAndInstitutionId(id: Long, institutionId: Long): Optional<SpaceEntity>

}