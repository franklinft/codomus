package br.com.condomus.core.adapters.inbound.dtos.v1.packageinfo

import br.com.condomus.core.domain.entities.packageinfo.PackageStatus
import java.time.LocalDateTime

data class PackageReply(
    val id: String,
    val residentId: String?,
    val recipientName: String,
    val apartment: String,
    val address: String?,
    val carrier: String?,
    val trackingCode: String?,
    val status: PackageStatus,
    val receivedAt: LocalDateTime,
    val photoUrl: String?
)
