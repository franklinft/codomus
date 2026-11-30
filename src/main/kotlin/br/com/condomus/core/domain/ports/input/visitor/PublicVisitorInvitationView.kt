package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationStatus
import java.time.LocalDateTime

data class PublicVisitorInvitationView(
    val name: String,
    val visitorType: String,
    val expiresAt: LocalDateTime,
    val status: VisitorInvitationStatus
)
