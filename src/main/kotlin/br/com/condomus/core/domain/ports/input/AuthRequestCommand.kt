package br.com.condomus.core.domain.ports.input

data class AuthRequestCommand(
    val email: String,
    val password: String
)