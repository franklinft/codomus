# Contrato: tenants

## Criar tenant

`POST /v1/tenants`

Request:

```json
{
  "name": "Residencial Milano 1",
  "cnpj": "12345678000190",
  "host": "milano1.condommus.com.br"
}
```

Response `201 Created`:

```json
{
  "id": "uuid",
  "name": "Residencial Milano 1",
  "cnpj": "12345678000190",
  "host": "milano1.condommus.com.br",
  "active": true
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
    "name": "Residencial Milano 1",
    "cnpj": "12345678000190",
    "host": "milano1.condommus.com.br",
    "active": true
  }
]
```

`cnpj` é obrigatório, deve ser normalizado para somente dígitos e único. O
`host` é obrigatório, completo, válido e único. Colisões devem retornar erro
explícito de conflito; o frontend não deve deduzir essa regra a partir de
status HTTP genérico.

## Atualizar status

`PUT /v1/tenants/status`

Header obrigatório:

```text
tenantId: tenant-1
```

Request:

```json
{
  "active": false
}
```

A operação exige permissão global `ALL` e retorna o tenant atualizado. Tenant
inexistente retorna `404`; usuários sem permissão global retornam `403`.
