package br.com.condomus.core.domain.ports.input.auth

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply

interface AuthUseCase {
    fun login(loginRequestCommand: AuthRequestCommand): AuthReply
    fun refresh(refreshTokenCommand: RefreshTokenCommand): AuthReply
}