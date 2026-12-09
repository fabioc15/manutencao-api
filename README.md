# API de Chamados de Manutenção

API REST em Java 17 + Spring Boot + PostgreSQL + Spring Data JPA.

## Configuração

Crie no PostgreSQL um banco chamado `manutencao` e configure, se necessário:

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/manutencao"
$env:DB_USER = "postgres"
$env:DB_PASSWORD = "SUA_SENHA"
```

Execute:

```powershell
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

- `POST /categorias`
- `GET /categorias`
- `POST /chamados`
- `GET /chamados`
- `GET /chamados/{id}`
- `PUT /chamados/{id}`
- `DELETE /chamados/{id}`

As tabelas são criadas automaticamente pelo Flyway. Não há autenticação.
