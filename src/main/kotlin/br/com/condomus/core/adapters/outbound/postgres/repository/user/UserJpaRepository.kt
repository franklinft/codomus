package br.com.condomus.core.adapters.outbound.postgres.repository.user

import br.com.condomus.core.adapters.outbound.postgres.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository

interface UserJpaRepository : JpaRepository<UserEntity, String> {
    fun findUserByEmail(email: String): UserEntity?
    fun findByIdAndAccountId(id: String, accountId: Long): UserEntity?
    fun findAllByTenantId(tenantId: String): List<UserEntity>
    fun findByTenantIdAndId(tenantId: String, id: String): UserEntity?
}