package com.example.projetoC.features.institutions.repository

import com.example.projetoC.features.institutions.entities.InstitutionEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Repository
interface InstitutionRepository : JpaRepository<InstitutionEntity, Long>, JpaSpecificationExecutor<InstitutionEntity> {
    fun findByCnpj(cnpj: String): Optional<InstitutionEntity>

    fun existsByCnpj(cnpj: String): Boolean

    fun findByUserId(userId: Long): Optional<InstitutionEntity>

    fun existsByUserId(userId: Long): Boolean

    @Modifying
    @Transactional
    @Query("DELETE FROM institutions WHERE id = :id", nativeQuery = true)
    fun hardDeleteById(@Param("id") id: Long)
}