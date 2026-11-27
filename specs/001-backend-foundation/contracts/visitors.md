# Contrato: convites de visitantes

## Criar convite

`POST /v1/visitor-invitations`

```json
{
  "visitorName": "Visitante",
  "visitorType": "Convidado",
  "additionalInfo": "Informação opcional",
  "authorizationMode": "arrival"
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
