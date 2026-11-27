# Contrato: encomendas

## Listar encomendas

`GET /v1/packages`

Retorna somente encomendas do tenant autorizado.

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
