package br.com.condomus.core.domain.ports.input.auth

data class AuthRequestCommand(
    val email: String,
    val password: String
)