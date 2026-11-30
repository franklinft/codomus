# Contrato: encomendas

## Listar encomendas

`GET /v1/packages`

Retorna somente encomendas do tenant autorizado.

Headers obrigatórios:

```http
Authorization: Bearer <accessToken>
correlationId: <uuid>
flowId: <uuid>
channelId: web
```

Resposta:

```json
{
  "data": [
    {
      "id": "uuid",
      "residentId": "uuid",
      "recipientName": "Samara Lima",
      "apartment": "77",
      "address": "Avenida Napoleão Viana, 1200",
      "carrier": "Mercado Livre",
      "trackingCode": "ML123456",
      "status": "NOTIFIED",
      "receivedAt": "2026-11-27T16:00:00",
      "photoUrl": null
    }
  ]
}
```

## Registrar recebimento

`POST /v1/packages`

```json
{
  "residentId": "uuid",
  "recipientName": "Samara Lima",
  "apartment": "77",
  "address": "Avenida Napoleão Viana, 1200",
  "carrier": "Mercado Livre",
  "trackingCode": "ML123456",
  "photoUrl": "data:image/jpeg;base64,..."
}
```

O backend deve validar `residentId`, `apartment` e `tenantId`. A imagem é
evidência temporária; os dados estruturados devem permanecer após o expurgo.

Respostas HTTP:

- `201 Created`: encomenda registrada.
- `400 Bad Request`: morador inexistente, de outro tenant ou apartamento
  incompatível.
