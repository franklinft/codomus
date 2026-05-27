package br.com.condomus.core.adapters.outbound.postgres.repository

import br.com.condomus.core.adapters.outbound.postgres.entity.AccountEntity
import br.com.condomus.core.domain.entities.account.AccountModel
import org.springframework.stereotype.Repository

@Repository
class AccountRepositoryImpl(
    private val accountJpaRepository: AccountJpaRepository
) : AccountRepository {

    override fun save(accountModel: AccountModel) {

        val entity = AccountEntity(
            name = accountModel.name,
            status = accountModel.status
        )

        accountJpaRepository.save(entity)
    }

    override fun getList(): List<AccountModel> {
        val entities = accountJpaRepository.findAll()
        return entities.map { entity ->
            AccountModel(
                name = entity.name,
                status = entity.status
            )
        }
    }
}