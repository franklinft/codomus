package org.example.br.com.condomus.core.domain.ports.input

data class AccountRequestCommand(
    val name: String,
    val document: String,
    val street: String,
    val city: String,
    val state: String,
    val planName: String,
    val maxUnits: Int
)