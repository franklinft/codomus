package br.com.condomus.core.adapters.outbound

import br.com.condomus.core.domain.entities.account.UserModel
import br.com.condomus.core.domain.entities.tenant.TenantModel
import br.com.condomus.core.domain.ports.input.tenant.TenantRequestCommand
import br.com.condomus.core.domain.ports.input.tenant.TenantSchemaService
import br.com.condomus.core.domain.ports.output.tenant.TenantRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.springframework.web.server.ResponseStatusException

class TenantUseCaseImplTest {
    private val tenants = mutableListOf(
        TenantModel(
            id = "tenant-1",
            name = "Condomínio 1",
            schemaName = "tenant_11111111",
            active = true,
            createdAt = java.time.LocalDateTime.now()
        )
    )
    private val useCase = TenantUseCaseImpl(
        tenantRepository = InMemoryTenantRepository(tenants),
        tenantSchemaService = NoOpTenantSchemaService()
    )

    @Test
    fun `admin can list and create tenants globally`() {
        val admin = UserModel(
            email = "admin@example.com",
            password = "unused",
            role = "ADMIN"
        )

        assertEquals(1, useCase.findAll(admin).size)
        assertEquals(
            "Novo condomínio",
            useCase.create(TenantRequestCommand("Novo condomínio"), admin).name
        )
    }

    @Test
    fun `non admin cannot list or create tenants globally`() {
        val concierge = UserModel(
            email = "concierge@example.com",
            password = "unused",
            role = "CONCIERGE"
        )

        assertFailsWith<ResponseStatusException> { useCase.findAll(concierge) }
        assertFailsWith<ResponseStatusException> {
            useCase.create(TenantRequestCommand("Bloqueado"), concierge)
        }
    }

    private class InMemoryTenantRepository(
        private val tenants: MutableList<TenantModel>
    ) : TenantRepository {
        override fun save(tenant: TenantModel): TenantModel {
            tenants += tenant
            return tenant
        }

        override fun findById(id: String): TenantModel? =
            tenants.firstOrNull { it.id == id }

        override fun findAll(): List<TenantModel> = tenants.toList()
    }

    private class NoOpTenantSchemaService : TenantSchemaService {
        override fun create(schemaName: String, tenantId: String) = Unit
    }
}
