# 🤖 AI Code Review Assistant

### Intelligent Code Review, Bug Detection & Automated Test Generation using Java, Spring Boot and Generative AI

[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?logo=postgresql)](https://www.postgresql.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)](https://maven.apache.org/)
[![OpenAI](https://img.shields.io/badge/GenAI-OpenAI-412991?logo=openai)](https://platform.openai.com/)

An AI-powered code review platform built with **Java 21, Spring Boot, PostgreSQL and Large Language Models (LLMs)**. It analyzes source code, identifies potential bugs, suggests optimizations, explains complex code and generates unit tests.

The application also integrates with GitHub to analyze pull request changes and provides an extensible foundation for building an intelligent code review automation platform.

---

## 📌 Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Architecture](#-architecture)
- [Technology Stack](#-technology-stack)
- [How It Works](#-how-it-works)
- [API Documentation](#-api-documentation)
- [Sample API Request](#-sample-api-request)
- [Database Design](#-database-design)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Environment Configuration](#-environment-configuration)
- [Running the Application](#-running-the-application)
- [Testing](#-testing)
- [GitHub Integration](#-github-integration)
- [Security Considerations](#-security-considerations)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)

---

## 🚀 Overview

Code reviews are an essential part of software development, but manual reviews can be time-consuming and may overlook potential issues.

The AI Code Review Assistant uses Generative AI to automate parts of the code review process.

Developers can submit source code through REST APIs and receive structured feedback, including:

- Potential bugs and logical errors.
- Code quality and maintainability issues.
- Security and performance concerns.
- Suggested code improvements.
- Optimized code suggestions.
- Automatically generated unit tests.
- Natural-language code explanations.

The application also supports GitHub pull request analysis by retrieving changed-file patches and submitting them for AI-powered review.

### 🎯 Project Goals

- Build a production-oriented Java backend application.
- Integrate external LLM APIs using Spring Boot.
- Design RESTful APIs with structured responses.
- Persist code review history using PostgreSQL.
- Implement retrieval-based contextual knowledge support.
- Integrate with the GitHub REST API.
- Build a foundation for automated AI-powered code reviews.

---

## ✨ Key Features

### 1. AI-Powered Code Review

Submit source code and receive an AI-generated review.

The review can identify:

- Bugs and logical errors.
- Null pointer risks.
- Exception-handling problems.
- Performance bottlenecks.
- Code smells.
- Security vulnerabilities.
- Maintainability issues.

### 2. Intelligent Code Explanation

Understand complex code using natural-language explanations.

Useful for:
- Understanding unfamiliar codebases.
- Learning existing implementations.
- Explaining business logic.
- Identifying important code paths.

### 3. Automated Unit Test Generation

Generate unit test suggestions for submitted source code.

The AI can suggest:
- Positive test cases.
- Negative test cases.
- Boundary-value scenarios.
- Exception-handling scenarios.

### 4. GitHub Pull Request Analysis

Integrate with GitHub to retrieve pull request changes and submit changed-file patches for AI analysis.

Current implementation analyzes PR changes but does not automatically publish review comments.

### 5. Knowledge-Based Context Retrieval

The application includes a PostgreSQL-backed knowledge retrieval component.

It retrieves relevant stored knowledge using lexical full-text search and provides contextual information to the review process.

This provides a foundation for future Retrieval-Augmented Generation (RAG) enhancements.

### 6. Review History

Store previous review results in PostgreSQL.

This allows developers to retrieve previously generated reviews through the API.

### 7. REST API Exception Handling

Centralized exception handling provides structured error responses for:

- Invalid requests.
- Validation errors.
- External AI provider failures.
- Unexpected application errors.

---

## 🏗 Architecture

### High-Level Architecture

```mermaid
flowchart TB
    DEV[Developer / Client]
    GH[GitHub Pull Request]

    subgraph APP["Spring Boot Application"]
        API[REST Controllers]
        RS[Review Service]
        GS[GitHub Service]
        KS[Knowledge Service]
        LC[LLM Client]
        EH[Exception Handler]
    end

    subgraph EXT["External Services"]
        LLM[OpenAI API]
        GAPI[GitHub REST API]
    end

    subgraph DB["PostgreSQL Database"]
        KH[(Knowledge Documents)]
        RH[(Review History)]
    end

    DEV --> API
    GH --> GS
    API --> RS
    GS --> GAPI
    GS --> RS
    RS --> KS
    KS --> KH
    RS --> LC
    LC --> LLM
    RS --> RH
    API --> EH
```

### Component Responsibilities

| Component | Responsibility |
|---|---|
| ReviewController | Exposes code review, explanation and test generation APIs |
| GithubController | Handles GitHub pull request analysis requests |
| ReviewService | Coordinates review operations |
| GithubService | Retrieves GitHub pull request information and patches |
| KnowledgeService | Retrieves relevant knowledge from PostgreSQL |
| LlmClient | Communicates with the external LLM API |
| ApiExceptionHandler | Centralized exception handling |
| PostgreSQL | Stores review history and knowledge documents |

### Code Review Sequence Diagram

```mermaid
sequenceDiagram
    actor Developer
    participant API as Review Controller
    participant Service as Review Service
    participant Knowledge as Knowledge Service
    participant DB as PostgreSQL
    participant LLM as OpenAI API

    Developer->>API: Submit source code
    API->>Service: reviewCode(request)
    Service->>Knowledge: Retrieve relevant context
    Knowledge->>DB: Search knowledge documents
    DB-->>Knowledge: Matching documents
    Knowledge-->>Service: Context
    Service->>LLM: Send review prompt and code
    LLM-->>Service: AI-generated review
    Service->>DB: Save review result
    DB-->>Service: Saved review
    Service-->>API: Review result
    API-->>Developer: JSON response
```

---

## 🛠 Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot 3.4.5 | Backend application framework |
| Spring Web | REST API development |
| Spring Validation | Request validation |
| Spring JDBC | Database access |
| PostgreSQL 16 | Relational database |
| OpenAI API | Generative AI integration |
| RestClient | External HTTP communication |
| Maven | Dependency management and build |
| Docker Compose | Local PostgreSQL environment |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies |

---

## ⚙ How It Works

### Step 1: Submit Source Code

A developer sends source code through the REST API.

### Step 2: Request Processing

The Spring Boot controller validates and forwards the request to the review service.

### Step 3: Knowledge Retrieval

The knowledge service retrieves relevant contextual information from PostgreSQL.

### Step 4: AI Analysis

The LLM client sends the source code and review instructions to the configured AI provider.

### Step 5: Structured Response

The AI-generated response is processed into structured review findings.

### Step 6: Persistence

The review result is stored in PostgreSQL.

### Step 7: Return Results

The application returns the review findings and suggestions as a JSON response.

---

## 🔌 API Documentation

Base URL:

```text
http://localhost:8080
```

### 1. Analyze Source Code

**Endpoint**

```http
POST /api/v1/reviews/code
```

Analyzes source code and returns AI-generated review findings.

**Request Body**

```json
{
  "language": "java",
  "fileName": "Calculator.java",
  "code": "public class Calculator { public int divide(int a, int b) { return a / b; } }"
}
```

**Expected Response Structure**

```json
{
  "id": 1,
  "summary": "The code performs integer division but does not handle division by zero.",
  "findings": [
    {
      "severity": "HIGH",
      "title": "Potential division by zero",
      "description": "The method does not validate the divisor.",
      "suggestion": "Check whether b is zero before performing division."
    }
  ],
  "optimizedCode": "public class Calculator { ... }",
  "generatedTests": "Suggested unit tests...",
  "explanation": "The method divides two integers..."
}
```

*Note: This is an illustrative response structure. Actual fields and response values depend on the implemented DTOs and AI output.*

### 2. Explain Source Code

**Endpoint**

```http
POST /api/v1/reviews/explain
```

Explains submitted code using natural language.

### 3. Generate Unit Tests

**Endpoint**

```http
POST /api/v1/reviews/tests
```

Generates suggested unit tests for submitted code.

### 4. Analyze GitHub Pull Request

**Endpoint**

```http
POST /api/v1/github/pull-requests/analyze
```

Retrieves pull request changes from GitHub and submits the patches for AI analysis.

### 5. Retrieve Review History

**Endpoint**

```http
GET /api/v1/reviews/{id}
```

Retrieves a previously saved review by its ID.

### 6. Health Check

**Endpoint**

```http
GET /actuator/health
```

Checks application health.

---

## 🧪 Sample API Request

### PowerShell Example

```powershell
$body = @{
    language = "java"
    fileName = "Calculator.java"
    code = @"
public class Calculator {

    public int divide(int a, int b) {
        return a / b;
    }

    public int add(int a, int b) {
        return a + b;
    }
}
"@
}

$jsonBody = $body | ConvertTo-Json -Depth 10

Invoke-RestMethod `
    -Uri "http://localhost:8080/api/v1/reviews/code" `
    -Method POST `
    -ContentType "application/json" `
    -Body $jsonBody
```

### Expected AI Analysis

The AI should consider:

- Division by zero.
- Input validation.
- Appropriate exception handling.
- Code quality improvements.
- Suggested unit tests.

---

## 🗄 Database Design

The application uses PostgreSQL for persistent storage.

### Review History

Stores previously generated code review results.

### Knowledge Documents

Stores contextual knowledge used by the retrieval component.

### Conceptual Database Relationship

```mermaid
erDiagram
    REVIEW_HISTORY {
        BIGINT id PK
        TEXT review_data
        TIMESTAMP created_at
    }

    KNOWLEDGE_DOCUMENT {
        BIGINT id PK
        TEXT content
        TEXT metadata
    }
```

*The diagram is conceptual; refer to `src/main/resources/schema.sql` for the actual database schema.*

---

## 📁 Project Structure

```text
ai-code-review-assistant/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── code/
│   │   │           └── review/
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               ├── dto/
│   │   │               ├── service/
│   │   │               └── AiCodeReviewApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.yml
│   │       └── schema.sql
│   │
│   └── test/
│
├── docker-compose.yml
├── pom.xml
├── .env.example
├── .gitignore
└── README.md
```

*Package paths above describe the intended organization; keep the actual package names in your repository.*

---

## 🚀 Getting Started

### Prerequisites

Install the following:

- Java JDK 21
- Maven 3.9+
- Docker Desktop
- Git
- IntelliJ IDEA (recommended)
- OpenAI API key or another compatible LLM provider

### 1. Clone the Repository

```bash
git clone https://github.com/Anshika-Vaish/ai-code-review-assistant.git
```

```bash
cd ai-code-review-assistant
```

### 2. Configure Environment Variables

Create a local `.env` file or configure environment variables through your IDE or shell.

Use `.env.example` as a template.

### 3. Start PostgreSQL

```bash
docker compose up -d
```

### 4. Configure Environment Variables

```text
LLM_BASE_URL=https://api.openai.com/v1
LLM_API_KEY=your_api_key
LLM_MODEL=gpt-4o-mini
GITHUB_TOKEN=your_github_token
```

Ensure the variables are available to the Spring Boot process. Spring Boot does not automatically load a plain `.env` file.

### 5. Build the Project

```bash
mvn clean install
```

### 6. Run the Application

```bash
mvn spring-boot:run
```

### 7. Verify Application Health

Open:

```text
http://localhost:8080/actuator/health
```

Expected:

```json
{
  "status": "UP"
}
```

---

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

Run the complete verification lifecycle:

```bash
mvn clean verify
```

Recommended test coverage:

- ReviewService unit tests.
- LlmClient tests with mocked HTTP responses.
- GithubService tests with mocked GitHub responses.
- Controller tests.
- Exception handler tests.
- Database integration tests.

External API calls should be mocked in automated tests to avoid unnecessary API costs.

---

## 🔗 GitHub Integration

The application integrates with GitHub to retrieve pull request information.

Current capabilities:

- Fetch pull request details.
- Retrieve changed-file patches.
- Submit changed code for AI review.
- Return review findings to the API caller.

Current limitation:

- Automated posting of review comments to GitHub is not implemented.

---

## 🔐 Security Considerations

- Store API keys in environment variables.
- Never commit `.env` files.
- Keep `.env.example` free of real credentials.
- Never expose GitHub personal access tokens.
- Avoid logging Authorization headers.
- Validate incoming API requests.
- Apply authentication and authorization before production deployment.
- Configure rate limits and request-size limits.
- Sanitize sensitive source code before sending it to external AI providers.

---

## 🚧 Future Enhancements

This project is designed to evolve into a more complete AI-powered developer platform.

| Enhancement | Description |
|---|---|
| Vector RAG | Integrate pgvector and semantic code retrieval |
| GitHub Webhooks | Automatically trigger reviews on pull requests |
| Automated PR Comments | Publish review findings as GitHub comments |
| Spring Security | Add JWT authentication and authorization |
| Async Processing | Use Kafka or RabbitMQ for review jobs |
| Redis | Cache repeated requests and improve performance |
| Observability | Add Prometheus, Grafana and distributed tracing |
| CI/CD | Add automated testing and deployment pipelines |
| Multi-language Support | Expand analysis beyond Java |
| Review Dashboard | Build a frontend for review history and analytics |

---

## 👩‍💻 Author

**Anshika Vaish**

GitHub: [Anshika-Vaish](https://github.com/Anshika-Vaish)

Project Repository: [AI Code Review Assistant](https://github.com/Anshika-Vaish/ai-code-review-assistant)

---

## ⭐ Support

If you find this project interesting, consider giving the repository a star!

**Built with Java, Spring Boot, PostgreSQL and Generative AI.**
