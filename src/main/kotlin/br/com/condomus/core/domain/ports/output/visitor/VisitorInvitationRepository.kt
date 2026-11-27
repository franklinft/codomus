package br.com.condomus.core.domain.ports.output.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel

interface VisitorInvitationRepository {
    fun save(invitation: VisitorInvitationModel): VisitorInvitationModel
    fun findById(id: String): VisitorInvitationModel?
    fun findByTokenHash(tokenHash: String): VisitorInvitationModel?
    fun findAllByTenantId(tenantId: String): List<VisitorInvitationModel>
    fun findPendingAuthorizations(tenantId: String): List<VisitorInvitationModel>
}
