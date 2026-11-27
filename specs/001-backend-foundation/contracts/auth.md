# Contrato: autenticação

## Gerar token

`POST /v1/auth/token`

```json
{
  "email": "usuario@exemplo.com",
  "password": "senha"
}
```

Response esperada:

```json
{
  "accessToken": "jwt",
  "expiresIn": 120,
  "refreshToken": "jwt"
}
```

O contrato final deve incluir o contexto autorizado:

```json
{
  "personId": "uuid",
  "accountId": "id",
  "tenantId": "uuid",
  "accountStatus": "ACTIVE"
}
```

## Renovar token

`POST /v1/auth/refresh`

```json
{
  "refreshToken": "jwt"
}
```

Credenciais inválidas, token inválido e conta inativa devem retornar erro
sem revelar qual informação falhou.
