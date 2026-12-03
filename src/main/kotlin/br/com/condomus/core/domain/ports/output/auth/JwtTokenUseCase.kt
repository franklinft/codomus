package br.com.condomus.core.domain.ports.output.auth

import br.com.condomus.core.domain.entities.account.UserModel

interface JwtTokenUseCase {
    fun generate(user: UserModel): String
    fun generateRefreshToken(user: UserModel): String
    fun validate(token: String): Boolean
    fun isRefreshToken(token: String): Boolean
    fun extractSubject(token: String): String
    fun extractPersonId(token: String): String
    fun extractAccountId(token: String): Long
    fun extractTenantId(token: String): String
}