package br.com.condomus.core.domain.ports.input.auth

data class RefreshTokenCommand(
    val refreshToken: String
)
