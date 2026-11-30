package br.com.condomus.core.domain.ports.input.visitor

import br.com.condomus.core.domain.entities.visitor.VisitorInvitationModel

data class CreatedVisitorInvitation(
    val invitation: VisitorInvitationModel,
    val qrCodeToken: String
)
