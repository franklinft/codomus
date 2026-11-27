package br.com.condomus.core.adapters.outbound.postgres.mapper

import br.com.condomus.core.adapters.outbound.postgres.entity.AccountEntity
import br.com.condomus.core.domain.entities.account.AccountModel
import org.springframework.stereotype.Component

@Component
class AccountEntityMapper {

    fun toDomain(entity: AccountEntity): AccountModel {
        return AccountModel(
            id = entity.id,
            name = entity.name,
            status = entity.status
        )
    }

    fun toPersistence(model: AccountModel): AccountEntity {
        return AccountEntity(
            id = model.id,
            name = model.name,
            status = model.status
        )
    }
}