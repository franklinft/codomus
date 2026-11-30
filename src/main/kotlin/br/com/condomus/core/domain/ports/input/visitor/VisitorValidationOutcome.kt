package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel

data class VisitorValidationOutcome(
    val valid: Boolean,
    val message: String,
    val invitation: VisitorInvitationModel?,
    val requiresResidentConfirmation: Boolean = false
)
