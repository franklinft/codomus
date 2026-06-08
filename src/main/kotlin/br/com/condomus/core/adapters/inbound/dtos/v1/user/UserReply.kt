package br.com.condomus.core.adapters.inbound.dtos.v1.user

import br.com.condomus.core.domain.entities.account.UserModel

data class UserReply(
    val email: String,
    val password: String
) {
    companion object {
        fun fromModel(userModel: UserModel) = UserReply(
            email = userModel.email,
            password = userModel.password
        )
    }
}
