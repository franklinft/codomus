package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.ResidentEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ResidentJpaRepository : JpaRepository<ResidentEntity, String> {
    fun findAllByTenantId(tenantId: String): List<ResidentEntity>
}
