# Quickstart local

## Pré-requisitos

- Docker Desktop em execução.
- JDK 23.
- Gradle Wrapper disponível.

## Iniciar banco e aplicação

```bash
cd /Users/franklinfarias/Documents/arquitetura-de-software/codomus
./devtools/start-local.sh
```

## Criar tenant

```bash
curl --request POST \
  --url http://localhost:8080/v1/tenants \
  --header 'Content-Type: application/json' \
  --data '{"name":"Residencial Milano 1"}'
```

## Listar tenants

```bash
curl --request GET \
  --url http://localhost:8080/v1/tenants \
  --header 'Authorization: Bearer SEU_ACCESS_TOKEN'
```

## Autenticar

```bash
curl --request POST \
  --url http://localhost:8080/v1/auth/token \
  --header 'Content-Type: application/json' \
  --data '{"email":"usuario@exemplo.com","password":"senha"}'
```

## Validar build

```bash
./gradlew clean build
```
