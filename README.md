# Tool Management System

A Spring Boot REST API for managing tools across a multi-level organisation: facilities, workplaces, tool
cribs and workstations. It handles the full tool lifecycle (catalogue, inventory, requests, approvals,
issue and return) with role-based access for five roles, from the owner down to individual workers.

> Built as a training project during my internship at **Coditas** (2025) and shared with permission.

## Features

- **Five-level role hierarchy:** Owner → Facility Manager → Workplace Manager → Tool Crib Manager → Worker,
  each with its own endpoints, enforced with Spring Security method security (`@PreAuthorize`).
- **Organisation structure:** facilities contain workplaces; each workplace has a tool crib and
  workstations; each worker is assigned one workstation.
- **Tool requests and approvals:** workers request several tools at once, checked against available stock.
  Normal tools are approved by the tool crib manager, special tools by the workplace manager, item by item.
- **Returns and fines:** perishable tools are consumed; non-perishable tools are returned to the crib, with
  returned and broken quantities recorded and fines calculated for late or broken returns.
- **Inventory:** stock is managed per tool crib, and every stock assignment is written to an inventory log.
- **Reports:** most-demanded, most-broken and highest-priced tools, plus employee and hierarchy views.
- **Search, filtering and pagination** on list endpoints, built with JPA Specifications.
- **Stateless JWT authentication** with BCrypt-hashed passwords.
- **Image uploads** (tool images, profile photos) to Amazon S3.
- **E-mail notifications** (new-account credentials, return confirmations and fine notices) sent
  asynchronously over SMTP.
- **API documentation** with Swagger UI (springdoc-openapi).

## Tech stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.4 (Web, Data JPA, Security, Validation, Mail) |
| Security | Spring Security, JWT (jjwt), BCrypt |
| Database | PostgreSQL, Hibernate |
| Storage | Amazon S3 (AWS SDK v2) |
| Docs | springdoc-openapi (Swagger UI) |
| Build and run | Maven, Docker |

## Getting started

### Prerequisites

- Java 17+
- PostgreSQL 14+
- An SMTP account (for example Gmail with an app password) and an S3 bucket, for e-mail and image upload

### Run locally

```bash
git clone https://github.com/anshthapliyal/ToolManagementSystem.git
cd ToolManagementSystem

# 1. Create a database
createdb tool_management

# 2. Configure environment variables (see docs/configuration.md)
cp .env.example .env        # then fill in the values

# 3. Start the API on http://localhost:8080
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

The schema is created automatically on first start (`spring.jpa.hibernate.ddl-auto=update`).
Swagger UI is then available at **http://localhost:8080/swagger-ui.html**.

### Run with Docker

```bash
docker build -t tool-management-system .
docker run --env-file .env -p 8080:8080 tool-management-system
```

## Documentation

| Document | Contents |
|---|---|
| [Requirements](docs/requirements.md) | The problem statement, roles and tool-handling rules |
| [Architecture](docs/architecture.md) | Domain model, request lifecycle, security and project structure |
| [API reference](docs/api.md) | Endpoints by role |
| [Configuration](docs/configuration.md) | Environment variables |
| [Security](SECURITY.md) | Security practices |

## Project structure

```
src/main/java/com/anshthapliyal/tool/management/system
├── config/          Security, Swagger and ModelMapper configuration
├── constant/        Roles and status enums
├── controller/      REST controllers, one per role
├── dto/             Request and response objects
├── entity/          JPA entities
├── exception/       Custom exceptions and global handler
├── repository/      Spring Data JPA repositories
├── security/        JWT filter, helper and entry point
├── service/         Business logic (interfaces + impl/)
└── specification/   JPA Specifications for search and filtering
```
