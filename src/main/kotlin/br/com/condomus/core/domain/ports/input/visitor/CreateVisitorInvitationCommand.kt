package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorAuthorizationMode

data class CreateVisitorInvitationCommand(
    val name: String,
    val visitorType: String,
    val additionalInfo: String?,
    val authorizationMode: VisitorAuthorizationMode
)
