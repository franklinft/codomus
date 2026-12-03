package br.com.condomus.core.domain.ports.input.tenant

interface TenantSchemaService {
    fun create(
        schemaName: String,
        tenantId: String
    )
}