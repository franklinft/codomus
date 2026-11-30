package br.com.condomus.core.adapters.inbound.dtos.v1.visitor

data class SyncValidationsReply(
    val synchronizedIds: List<String>,
    val rejectedIds: List<String>
)
