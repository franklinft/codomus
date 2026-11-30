package br.com.condomus.usecases

import br.com.condomus.core.domain.entities.resident.ResidentModel
import br.com.condomus.core.domain.ports.input.resident.ResidentUseCase
import br.com.condomus.core.domain.ports.output.resident.ResidentRepository
import org.springframework.stereotype.Service

@Service
class ResidentUseCaseImpl(
    private val residentRepository: ResidentRepository
) : ResidentUseCase {
    override fun findAllByTenantId(tenantId: String): List<ResidentModel> =
        residentRepository.findAllByTenantId(tenantId)
}
