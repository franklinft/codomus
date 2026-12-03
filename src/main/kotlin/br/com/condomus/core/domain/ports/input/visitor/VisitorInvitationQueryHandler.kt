package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel

interface VisitorInvitationQueryHandler {
    fun findAllByTenantIdAndPersonId(
        tenantId: String,
        personId: String
    ): List<VisitorInvitationModel>

    fun findAllByTenantId(tenantId: String): List<VisitorInvitationModel>

    fun findPendingAuthorizations(
        tenantId: String,
        personId: String
    ): List<VisitorInvitationModel>

    fun findPublic(token: String): PublicVisitorInvitationView?
}
