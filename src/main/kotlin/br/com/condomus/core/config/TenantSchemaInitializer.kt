package br.com.condomus.core.config

import br.com.condomus.core.adapters.outbound.TenantSchemaServiceImpl
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component
class TenantSchemaInitializer(
    private val tenantRepository: TenantRepository,
    private val tenantSchemaService: TenantSchemaServiceImpl
) {

    @EventListener(ApplicationReadyEvent::class)
    fun initializeTenantSchemas() {
        tenantRepository.findAll()
            .filter { it.active }
            .forEach {
                tenantSchemaService.create(
                    schemaName = it.schemaName,
                    tenantId = it.id
                )
            }
    }
}
