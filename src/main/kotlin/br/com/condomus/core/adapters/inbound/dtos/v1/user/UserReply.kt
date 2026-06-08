package br.com.condomus.core.adapters.inbound.dtos.v1.user

import br.com.condomus.core.adapters.inbound.dtos.v1.auth.AuthReply

data class UserReply(
    val email: String,
    val password: String
) {
    companion object {
        fun fromModel(tokenReply: AuthReply) = AuthReply(
            accessToken = tokenReply.accessToken,
            expiresIn = tokenReply.expiresIn
        )
    }
}
