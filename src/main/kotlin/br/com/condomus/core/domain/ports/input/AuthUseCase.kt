package br.com.condomus.core.domain.ports.input

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply

interface AuthUseCase {
    fun login(loginRequestCommand: AuthRequestCommand): AuthReply
}