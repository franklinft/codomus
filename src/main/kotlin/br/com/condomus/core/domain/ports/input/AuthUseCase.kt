package br.com.condomus.core.domain.ports.input

import br.com.condomus.core.domain.entities.account.UserModel

interface AuthUseCase {
    fun login(
        email: String,
        correlationId: String,
        flowId: String
    ): UserModel
}