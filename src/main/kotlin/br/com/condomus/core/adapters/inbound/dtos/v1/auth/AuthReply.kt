package br.com.condomus.core.adapters.inbound.dtos.v1.auth

data class AuthReply(
    val accessToken: String,
    val expiresIn: Long,
    val refreshToken: String,
    val personId: String,
    val accountId: Long,
    val tenantId: String,
    val tenantActive: Boolean
)
