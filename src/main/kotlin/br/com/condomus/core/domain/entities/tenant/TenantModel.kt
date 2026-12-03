package br.com.condomus.core.domain.entities.tenant

import java.time.LocalDateTime

data class TenantModel(
    val id: String,
    val name: String,
    val cnpj: String?,
    val host: String?,
    val schemaName: String,
    val active: Boolean,
    val createdAt: LocalDateTime
)