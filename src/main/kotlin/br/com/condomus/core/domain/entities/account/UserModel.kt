package br.com.condomus.core.domain.entities.account

import java.util.*

data class UserModel(
    val email: String,
    val password: String,
    val tenantId: UUID? = null
)