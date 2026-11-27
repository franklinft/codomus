package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.AccountEntity
import br.com.condomus.core.domain.entities.account.AccountModel
import org.springframework.stereotype.Repository

@Repository
class AccountRepositoryImpl(
    private val accountJpaRepository: AccountJpaRepository
) : AccountRepository {

    override fun save(accountModel: AccountModel): AccountModel {
        val entity = accountJpaRepository.save(
            AccountEntity(
                id = accountModel.id,
                name = accountModel.name,
                status = accountModel.status
            )
        )

        return AccountModel(
            id = entity.id,
            name = entity.name,
            status = entity.status
        )
    }

    override fun getList(): List<AccountModel> {
        val entities = accountJpaRepository.findAll()
        return entities.map { entity ->
            AccountModel(
                id = entity.id,
                name = entity.name,
                status = entity.status
            )
        }
    }
}