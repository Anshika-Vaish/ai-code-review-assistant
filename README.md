# AI Code Review and Bug Detection Assistant

Java 21 + Spring Boot + LLM + GitHub + PostgreSQL retrieval backend.

## Capabilities
- Review Java source for likely bugs, security issues, performance and maintainability.
- Generate structured findings with severity, evidence and recommendations.
- Explain source code and generate JUnit 5 / Mockito tests.
- Fetch changed-file patches from GitHub pull requests and analyze them.
- Retrieve Java guidelines from PostgreSQL full-text search and add them to prompts.
- Persist review history; validate requests; expose Actuator health.

## Run
1. Install Java 21, Maven 3.9+ and Docker.
2. Copy `.env.example` to `.env`; set your LLM and GitHub credentials. Spring does not auto-load `.env`; export variables in your shell or IDE.
3. `docker compose up -d`
4. `mvn spring-boot:run`
5. `http://localhost:8080/actuator/health`

## API
`POST /api/v1/reviews/code`
```json
{"language":"java","fileName":"OrderService.java","code":"public class OrderService { }"}
```
`POST /api/v1/reviews/explain` and `POST /api/v1/reviews/tests` accept the same request.

`POST /api/v1/github/pull-requests/analyze`
```json
{"owner":"octocat","repo":"hello-world","pullNumber":1}
```
Requires GitHub token read access to the repository and pull requests. The endpoint reads PR patches; it does not publish comments or modify the PR.

`GET /api/v1/reviews/{id}` retrieves saved review output.

## RAG
Knowledge snippets live in `knowledge_document`. Retrieval uses PostgreSQL full-text search (`websearch_to_tsquery`) rather than vector embeddings. This is a lightweight lexical RAG foundation; pgvector and embedding-based retrieval are a logical next upgrade.

## Configuration
`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `LLM_BASE_URL`, `LLM_API_KEY`, `LLM_MODEL`, `GITHUB_TOKEN`, `SERVER_PORT`.

## Before production
Add authentication/authorization, rate limits, request size limits, secret manager, webhook signature validation, async PR jobs, retries, observability, Testcontainers and strict output schema validation. Treat repository text as untrusted prompt input. Never automatically execute generated code. Verify all AI findings manually.
