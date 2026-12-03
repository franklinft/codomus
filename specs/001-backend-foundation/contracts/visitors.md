# Contrato: convites de visitantes

## Criar convite

`POST /v1/visitor-invitations`

```json
{
  "name": "Visitante",
  "visitorType": "Convidado",
  "additionalInfo": "Informação opcional",
  "authorizationMode": "arrival"
}
```

Resposta:

```json
{
  "data": {
    "id": "uuid",
    "name": "Visitante",
    "visitorType": "Convidado",
    "authorizationMode": "arrival",
    "status": "pending",
    "qrCodeToken": "token",
    "publicUrl": "http://localhost:3000/visitor-access?token=token",
    "expiresAt": "2026-11-28T16:00:00"
  }
}
```

## Revogar convite

`POST /v1/visitor-invitations/revoke`

```json
{
  "invitationId": "uuid"
}
```

## Validar QR Code

`POST /v1/visitor-invitations/validate`

```json
{
  "token": "token-do-qr",
  "validationId": "uuid",
  "validatedAt": "2026-11-26T20:00:00Z"
}
```

## Autorizar chegada

`POST /v1/visitor-invitations/authorize`

```json
{
  "invitationId": "uuid",
  "authorized": true
}
```

## Pendências

`GET /v1/visitor-invitations/pending-authorizations`

## Convite público

`GET /v1/visitor-invitations/public?token=<token>`

Esse endpoint não exige autenticação e retorna somente os dados públicos do
convite. O token não é armazenado em texto puro; o backend persiste somente o
hash SHA-256.

## Listar convites

`GET /v1/visitor-invitations`

Exige Bearer token. Moradores recebem seus próprios convites; usuários
`CONCIERGE` e `ADMIN` recebem todos os convites do tenant autenticado.

## Sincronização offline

`POST /v1/visitor-invitations/sync`

Recebe validações pendentes e retorna `synchronizedIds` e `rejectedIds`.
