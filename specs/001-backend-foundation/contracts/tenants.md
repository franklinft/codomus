# Contrato: tenants

## Criar tenant

`POST /v1/tenants`

Request:

```json
{
  "name": "Residencial Milano 1"
}
```

Response `201 Created`:

```json
{
  "id": "uuid",
  "name": "Residencial Milano 1"
}
```

A rota exige autenticação e a permissão global `ALL`, derivada do papel
`ADMIN`. A criação não fica limitada ao tenant associado ao token.

## Listar tenants

`GET /v1/tenants`

Header:

```http
Authorization: Bearer <accessToken>
```

A consulta exige autenticação e a permissão global `ALL`, derivada do papel
`ADMIN`, e retorna todos os tenants ativos ou inativos disponíveis no
catálogo.

Response:

```json
[
  {
    "id": "uuid",
    "name": "Residencial Milano 1"
  }
]
```
