package br.com.condomus.core.adapters.inbound.dtos.v1.tenant


data class TenantReply(
    val id: String,
    val name: String,
    val cnpj: String?,
    val host: String?,
    val active: Boolean
)