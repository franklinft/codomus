package br.com.condomus.core.adapters.inbound.dtos.v1.resident

data class ResidentReply(
    val id: String,
    val name: String,
    val apartment: String,
    val address: String,
    val block: String?
)
