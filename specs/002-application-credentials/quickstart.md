# Quickstart conceitual

## Token de usuário

```bash
curl --request POST \
  --url http://localhost:8080/v1/auth/token \
  --header 'Content-Type: application/json' \
  --data '{
    "grantType": "client_and_user",
    "clientId": "app-client-id",
    "clientSecret": "secret-from-secret-manager",
    "email": "usuario@exemplo.com",
    "password": "senha",
    "scope": "visitor:read package:write"
  }'
```

## Token de aplicação

```bash
curl --request POST \
  --url http://localhost:8080/v1/auth/token \
  --header 'Content-Type: application/json' \
  --data '{
    "grantType": "client_credentials",
    "clientId": "app-client-id",
    "clientSecret": "secret-from-secret-manager",
    "scope": "package:read"
  }'
```

Os exemplos são contratos futuros. O fluxo só deve ser habilitado após o
adapter de secrets e as migrations de aplicações estarem implementados.
