# Quickstart local

## Pré-requisitos

- Docker Desktop em execução.
- JDK 23.
- Gradle Wrapper disponível.

## Iniciar banco e aplicação com Docker Compose

```bash
cd /Users/franklinfarias/Documents/arquitetura-de-software/codomus
docker compose up --build
```

O backend ficará disponível em `http://localhost:8080` e o PostgreSQL em
`localhost:5432`. As credenciais do Compose são somente para desenvolvimento.
O health check fica disponível em `http://localhost:8080/actuator/health`.

Convites autenticados são vinculados ao `personId` presente no token JWT e
listados, revogados e autorizados somente dentro do par `tenantId`/`personId`.

Para validar a autorização de plataforma, autentique um usuário `ADMIN` e
confirme que seu perfil retorna `permissions: ["ALL"]`. Esse usuário pode
executar `GET /v1/tenants` e `POST /v1/tenants` para qualquer tenant. Um
usuário não administrativo deve receber `403` nessas duas rotas e continuar
recebendo apenas suas permissões granulares.
A migration `V2__scope_visitor_invitations_to_person.sql` remove convites
anteriores antes de adicionar essa regra de ownership.

Quando a criação é feita sem o header `Origin`, a URL pública usa
`APP_PUBLIC_ORIGIN`. Em produção, esse valor deve ser
`https://www.condommus.com.br`.

Datas de convites são criadas e validadas no fuso `America/Sao_Paulo`.

Para iniciar somente o banco e executar a aplicação pelo Gradle:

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
## Alternar mocks e backend

O mock server permanece disponível para desenvolvimento isolado do frontend.

Para usar os mocks:

```env
NEXT_PUBLIC_USE_MOCKS=true
```

Para usar o backend local:

```env
NEXT_PUBLIC_USE_MOCKS=false
NEXT_PUBLIC_API_URL=http://localhost:8080
```

Depois de alterar variáveis `NEXT_PUBLIC_*`, reinicie o Next.js.
