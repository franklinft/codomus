package br.com.condomus.core.domain.ports.input.packageinfo

import br.com.condomus.core.domain.entities.packageinfo.PackageModel

interface PackageUseCase {
    fun findAllByTenantId(tenantId: String): List<PackageModel>
    fun create(tenantId: String, command: PackageRequestCommand): PackageModel
}
