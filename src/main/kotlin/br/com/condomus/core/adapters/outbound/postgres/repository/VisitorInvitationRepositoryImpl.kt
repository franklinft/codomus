package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.VisitorInvitationEntity
import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel
import br.com.condomus.core.domain.entities.visitor.VisitorInvitationStatus
import br.com.condomus.core.domain.ports.output.visitor.VisitorInvitationRepository
import org.springframework.stereotype.Repository

@Repository
class VisitorInvitationRepositoryImpl(
    private val repository: VisitorInvitationJpaRepository
) : VisitorInvitationRepository {
    override fun save(
        invitation: VisitorInvitationModel
    ): VisitorInvitationModel =
        repository.save(
            VisitorInvitationEntity(
                id = invitation.id ?: java.util.UUID.randomUUID().toString(),
                tenantId = invitation.tenantId,
                residentId = invitation.residentId,
                visitorName = invitation.visitorName,
                visitorType = invitation.visitorType,
                additionalInfo = invitation.additionalInfo,
                authorizationMode = invitation.authorizationMode,
                apartment = invitation.apartment,
                block = invitation.block,
                createdAt = invitation.createdAt,
                expiresAt = invitation.expiresAt,
                status = invitation.status,
                qrCodeTokenHash = invitation.qrCodeTokenHash,
                publicUrl = invitation.publicUrl,
                residentAuthorized = invitation.residentAuthorized,
                arrivalRequestedAt = invitation.arrivalRequestedAt,
                authorizedAt = invitation.authorizedAt,
                validatedAt = invitation.validatedAt
            )
        ).toModel()

    override fun findById(id: String): VisitorInvitationModel? =
        repository.findById(id).orElse(null)?.toModel()

    override fun findByTokenHash(tokenHash: String): VisitorInvitationModel? =
        repository.findByQrCodeTokenHash(tokenHash)?.toModel()

    override fun findAllByTenantId(tenantId: String): List<VisitorInvitationModel> =
        repository.findAllByTenantId(tenantId).map { it.toModel() }

    override fun findPendingAuthorizations(
        tenantId: String
    ): List<VisitorInvitationModel> =
        repository.findAllByTenantIdAndStatus(
            tenantId,
            VisitorInvitationStatus.AWAITING_CONFIRMATION
        ).map { it.toModel() }

    private fun VisitorInvitationEntity.toModel() =
        VisitorInvitationModel(
            id = id,
            tenantId = tenantId,
            residentId = residentId,
            visitorName = visitorName,
            visitorType = visitorType,
            additionalInfo = additionalInfo,
            authorizationMode = authorizationMode,
            apartment = apartment,
            block = block,
            createdAt = createdAt,
            expiresAt = expiresAt,
            status = status,
            qrCodeTokenHash = qrCodeTokenHash,
            publicUrl = publicUrl,
            residentAuthorized = residentAuthorized,
            arrivalRequestedAt = arrivalRequestedAt,
            authorizedAt = authorizedAt,
            validatedAt = validatedAt
        )
}
