# API REST de Biblioteca

API para cadastro e controle de empréstimos de livros, desenvolvida com **Quarkus, JPA/Hibernate ORM, PostgreSQL 17 e Docker**.

## Como executar

Pré-requisitos: Docker, Docker Compose, Java e Maven.

1. Inicie o PostgreSQL 17:
   ```bash
   docker compose up -d
   ```

2. O PostgreSQL usa o banco `quarkusdb`, usuário e senha `quarkus`, na porta **5433** do host. Confira a conexão em `src/main/resources/application.properties`:
   ```properties
   quarkus.datasource.db-kind=postgresql
   quarkus.datasource.username=quarkus
   quarkus.datasource.password=quarkus
   quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5433/quarkusdb
   quarkus.hibernate-orm.schema-management.strategy=update
   ```
   
3. Inicie a aplicação:
   ```bash
   mvn quarkus:dev
   ```

API: `http://localhost:8080` | Swagger UI: `http://localhost:8080/q/swagger-ui`

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/livros` | Cadastrar livro (201) |
| GET | `/livros` | Listar livros |
| GET | `/livros?autor=nome` | Filtrar por autor |
| GET | `/livros/disponiveis` | Listar livros disponíveis |
| GET | `/livros/{id}` | Consultar livro por ID |
| PUT | `/livros/{id}` | Atualizar livro |
| DELETE | `/livros/{id}` | Excluir livro disponível (204) |
| PATCH | `/livros/{id}/emprestar` | Emprestar livro |
| PATCH | `/livros/{id}/devolver` | Devolver livro |

ISBN duplicado, empréstimo indevido, devolução indevida ou exclusão de livro emprestado retornam **409**. Livro inexistente retorna **404**.

## Exemplos com curl

**Cadastrar livro:**

```bash
curl -i -X POST http://localhost:8080/livros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Dom Casmurro","autor":"Machado de Assis","isbn":"9788535914849","anoPublicacao":1899}'
```

O cadastro retorna **201** e o livro com `id` e `disponivel: true`. Anote o `id` retornado no cadastro. Nos exemplos seguintes, substitua `1` pelo ID criado.

**Emprestar livro:**

```bash
curl -i -X PATCH http://localhost:8080/livros/1/emprestar
```

**Devolver livro:**

```bash
curl -i -X PATCH http://localhost:8080/livros/1/devolver
```

As duas operações retornam o livro atualizado, com `disponivel: false` após emprestar e `true` após devolver.

> O banco usa a porta `5433` no host e `5432` dentro do contêiner. A atualização automática do esquema é indicada somente para desenvolvimento.


[INFO] 
[INFO] --- failsafe:3.5.6:integration-test (default) @ rest-service ---
[INFO] 
[INFO] --- quarkus:3.40.1.2:native-image-agent (default-native-image-agent) @ rest-service ---
[INFO] 
[INFO] --- quarkus:3.40.1.2:build-enhanced-artifact (default-build-enhanced-artifact) @ rest-service ---
[INFO] 
[INFO] --- failsafe:3.5.6:verify (default) @ rest-service ---
[INFO] No tests to run.
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  35.468 s
[INFO] Finished at: 2026-12-30T11:44:09Z
[INFO] ------------------------------------------------------------------------


--
Tests paused

[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  08:06 min
[INFO] Finished at: 2026-12-30T11:52:40Z
[INFO] ------------------------------------------------------------------------