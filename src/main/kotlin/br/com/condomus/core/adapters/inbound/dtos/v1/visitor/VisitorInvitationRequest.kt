package br.com.condomus.core.adapters.inbound.dtos.v1.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorAuthorizationMode

data class VisitorInvitationRequest(
    val name: String,
    val visitorType: String,
    val additionalInfo: String? = null,
    val authorizationMode: VisitorAuthorizationMode = VisitorAuthorizationMode.ARRIVAL
)
