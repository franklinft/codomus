package br.com.condomus.usecases

import br.com.condomus.core.domain.entities.visitor.VisitorAuthorizationMode
import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel
import br.com.condomus.core.domain.entities.visitor.VisitorInvitationStatus
import br.com.condomus.core.domain.ports.input.visitor.CreateVisitorInvitationCommand
import br.com.condomus.core.domain.ports.input.visitor.CreatedVisitorInvitation
import br.com.condomus.core.domain.ports.input.visitor.VisitorInvitationCommandHandler
import br.com.condomus.core.domain.ports.input.visitor.VisitorValidationOutcome
import br.com.condomus.core.domain.ports.output.resident.ResidentRepository
import br.com.condomus.core.domain.ports.output.visitor.VisitorInvitationRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.UUID

@Service
class VisitorInvitationCommandHandlerImpl(
    private val invitationRepository: VisitorInvitationRepository,
    private val residentRepository: ResidentRepository
) : VisitorInvitationCommandHandler {
    private val businessZone = ZoneId.of("America/Sao_Paulo")

    override fun create(
        tenantId: String,
        personId: String,
        command: CreateVisitorInvitationCommand,
        publicOrigin: String
    ): CreatedVisitorInvitation {
        val resident = residentRepository.findAllByTenantId(tenantId).firstOrNull()
        val token = UUID.randomUUID().toString()
        val now = LocalDateTime.now(businessZone)

        val invitation = invitationRepository.save(
            VisitorInvitationModel(
                tenantId = tenantId,
                personId = personId,
                residentId = resident?.id,
                name = command.name,
                visitorType = command.visitorType,
                additionalInfo = command.additionalInfo,
                authorizationMode = command.authorizationMode,
                apartment = resident?.apartment ?: "101",
                block = resident?.block ?: "A",
                createdAt = now,
                expiresAt = now.plusDays(1),
                status = VisitorInvitationStatus.PENDING,
                qrCodeTokenHash = hash(token),
                publicUrl = "$publicOrigin/visitor-access?token=$token",
                residentAuthorized =
                    if (command.authorizationMode == VisitorAuthorizationMode.PREAUTHORIZED) {
                        true
                    } else {
                        null
                    }
            )
        )

        return CreatedVisitorInvitation(invitation, token)
    }

    override fun revoke(
        tenantId: String,
        personId: String,
        invitationId: String
    ): VisitorInvitationModel {
        val invitation = findOwnedInvitation(tenantId, personId, invitationId)

        if (
            invitation.status != VisitorInvitationStatus.PENDING &&
            invitation.status != VisitorInvitationStatus.AWAITING_CONFIRMATION
        ) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "Convite não pode ser revogado"
            )
        }

        return invitationRepository.save(
            invitation.copy(status = VisitorInvitationStatus.REVOKED)
        )
    }

    override fun authorize(
        tenantId: String,
        personId: String,
        invitationId: String,
        authorized: Boolean
    ): VisitorInvitationModel {
        val invitation = findOwnedInvitation(tenantId, personId, invitationId)

        if (invitation.status != VisitorInvitationStatus.AWAITING_CONFIRMATION) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "Convite não aguarda autorização"
            )
        }

        return invitationRepository.save(
            invitation.copy(
                status = if (authorized) {
                    VisitorInvitationStatus.PENDING
                } else {
                    VisitorInvitationStatus.DENIED
                },
                residentAuthorized = authorized,
                authorizedAt = LocalDateTime.now(businessZone)
            )
        )
    }

    override fun validate(
        token: String,
        validatedAt: LocalDateTime
    ): VisitorValidationOutcome {
        val invitation = findByToken(token)
            ?: return VisitorValidationOutcome(
                valid = false,
                message = "Convite não encontrado.",
                invitation = null
            )

        if (invitation.expiresAt.isBefore(validatedAt)) {
            val expired = invitationRepository.save(
                invitation.copy(status = VisitorInvitationStatus.EXPIRED)
            )
            return VisitorValidationOutcome(
                valid = false,
                message = "Convite expirado.",
                invitation = expired
            )
        }

        if (invitation.status != VisitorInvitationStatus.PENDING) {
            return VisitorValidationOutcome(
                valid = false,
                message = "Convite não está disponível para validação.",
                invitation = invitation
            )
        }

        if (
            invitation.authorizationMode == VisitorAuthorizationMode.ARRIVAL &&
            invitation.residentAuthorized != true
        ) {
            val awaiting = invitationRepository.save(
                invitation.copy(
                    status = VisitorInvitationStatus.AWAITING_CONFIRMATION,
                    arrivalRequestedAt = validatedAt
                )
            )
            return VisitorValidationOutcome(
                valid = false,
                message = "Aguardando confirmação do morador.",
                invitation = awaiting,
                requiresResidentConfirmation = true
            )
        }

        val validated = invitationRepository.save(
            invitation.copy(
                status = VisitorInvitationStatus.VALIDATED,
                validatedAt = validatedAt
            )
        )

        return VisitorValidationOutcome(
            valid = true,
            message = "Acesso autorizado pelo morador. Entrada validada.",
            invitation = validated
        )
    }

    private fun findOwnedInvitation(
        tenantId: String,
        personId: String,
        invitationId: String
    ): VisitorInvitationModel {
        val invitation = invitationRepository.findById(invitationId)
            ?: throw ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Convite não encontrado"
            )

        if (
            invitation.tenantId != tenantId ||
            invitation.personId != personId
        ) {
            throw ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Convite não pertence ao contexto do usuário"
            )
        }

        return invitation
    }

    private fun findByToken(token: String): VisitorInvitationModel? =
        invitationRepository.findByTokenHash(hash(token))

    private fun hash(value: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(value.toByteArray(StandardCharsets.UTF_8))
            .joinToString("") { "%02x".format(it) }
}
