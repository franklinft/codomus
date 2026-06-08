package br.com.condomus.core.domain.ports.output

import br.com.condomus.core.domain.entities.account.UserModel

interface JwtTokenUseCase {
    fun generate(user: UserModel): String
//    fun validate(token: String): Boolean
//    fun extractSubject(token: String): String
}