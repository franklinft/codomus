package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.VisitorInvitationEntity
import br.com.condomus.core.domain.entities.visitor.VisitorInvitationStatus
import org.springframework.data.jpa.repository.JpaRepository

interface VisitorInvitationJpaRepository :
    JpaRepository<VisitorInvitationEntity, String> {
    fun findByQrCodeTokenHash(qrCodeTokenHash: String): VisitorInvitationEntity?
    fun findAllByTenantId(tenantId: String): List<VisitorInvitationEntity>
    fun findAllByTenantIdAndStatus(
        tenantId: String,
        status: VisitorInvitationStatus
    ): List<VisitorInvitationEntity>
}
