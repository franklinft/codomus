package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel
import java.time.LocalDateTime

interface VisitorInvitationCommandHandler {
    fun create(
        tenantId: String,
        personId: String,
        command: CreateVisitorInvitationCommand,
        publicOrigin: String
    ): CreatedVisitorInvitation

    fun revoke(
        tenantId: String,
        personId: String,
        invitationId: String
    ): VisitorInvitationModel

    fun authorize(
        tenantId: String,
        personId: String,
        invitationId: String,
        authorized: Boolean
    ): VisitorInvitationModel

    fun validate(
        token: String,
        validatedAt: LocalDateTime
    ): VisitorValidationOutcome
}
