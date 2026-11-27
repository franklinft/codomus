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

Durante o bootstrap local, a rota está pública. Em produção, deve exigir
permissão administrativa.

## Listar tenants

`GET /v1/tenants`

Header:

```http
Authorization: Bearer <accessToken>
```

Response:

```json
[
  {
    "id": "uuid",
    "name": "Residencial Milano 1"
  }
]
```
