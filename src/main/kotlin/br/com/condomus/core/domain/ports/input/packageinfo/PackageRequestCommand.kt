package br.com.condomus.core.domain.ports.input.packageinfo

data class PackageRequestCommand(
    val residentId: String?,
    val recipientName: String,
    val apartment: String,
    val address: String?,
    val carrier: String?,
    val trackingCode: String?,
    val photoUrl: String?
)
