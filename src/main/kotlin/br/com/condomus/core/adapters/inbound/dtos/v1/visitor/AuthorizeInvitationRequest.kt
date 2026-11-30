package br.com.condomus.core.adapters.inbound.dtos.v1.visitor

data class AuthorizeInvitationRequest(
    val invitationId: String,
    val authorized: Boolean
)
