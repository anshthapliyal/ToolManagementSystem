# Architecture

The Tool Management System is a single Spring Boot application exposing a stateless REST API, backed by
PostgreSQL, with Amazon S3 for images and SMTP for e-mail.

```mermaid
flowchart LR
    Client["Client / Swagger UI"] -- "HTTPS + JWT" --> API["Spring Boot API"]
    API --> DB[("PostgreSQL")]
    API --> S3[("Amazon S3<br/>tool images, profile photos")]
    API -- "async" --> SMTP["SMTP server"]
```

## Layers

| Layer | Package | Responsibility |
|---|---|---|
| Controllers | `controller` | One controller per role (`OwnerController`, `FacilityManagerController`, `WorkplaceManagerController`, `ToolCribManagerController`, `WorkerController`) plus `CommonController` for authentication. Each endpoint declares its allowed roles with `@PreAuthorize`. |
| Services | `service`, `service/impl` | Business rules: hierarchy management, request approval, returns, inventory logging, reports. |
| Specifications | `specification` | Composable JPA `Specification`s for search, filters and access scoping (for example, "workplaces belonging to this facility manager"). |
| Repositories | `repository` | Spring Data JPA repositories. |
| Security | `security`, `config/SecurityConfig` | JWT parsing and validation, stateless session, BCrypt password encoding. |

## Domain model

```mermaid
erDiagram
    FACILITY ||--o{ WORKPLACE : contains
    FACILITY }o--|| USER : "managed by (facility manager)"
    WORKPLACE ||--|| TOOL_CRIB : has
    WORKPLACE ||--o{ WORKSTATION : contains
    WORKPLACE }o--|| USER : "managed by (workplace manager)"
    WORKSTATION ||--o| USER : "assigned to (worker)"
    TOOL_CRIB ||--o{ TOOL_INVENTORY : stocks
    TOOL ||--o{ TOOL_INVENTORY : "stocked as"
    TOOL_CRIB ||--o{ TOOL_INVENTORY_LOG : "stock assignments recorded in"
    USER ||--o{ TOOL_REQUEST : "raises (worker)"
    TOOL_REQUEST ||--|{ TOOL_REQUEST_ITEM : contains
    TOOL ||--o{ TOOL_REQUEST_ITEM : "requested in"
    USER }o--o{ ROLE : has
```

- A **tool** has a category (`NORMAL` or `SPECIAL`), a perishable flag, a price and an image.
- **Tool inventory** is the stock of one tool in one tool crib. Each stock assignment (who added how many
  of which tool to which crib, and when) is recorded in the **tool inventory log**.
- A **tool request** groups several **request items**, each with its own approval status and return status.

## Tool request lifecycle

```mermaid
stateDiagram-v2
    [*] --> PENDING: worker requests tools
    PENDING --> APPROVED: approver accepts
    PENDING --> REJECTED: approver rejects
    APPROVED --> ReturnPending: non-perishable
    APPROVED --> UNRETURNABLE: perishable
    ReturnPending --> RETURNED: crib manager records return
```

1. A worker submits a request for several tools from their workplace's crib. Each item is checked against
   the available quantity.
2. Each item is routed by category: **normal** items to the tool crib manager, **special** items to the
   workplace manager.
3. On approval, stock is deducted and the item's return status is set: `PENDING` with a return date for
   non-perishable tools, `UNRETURNABLE` for perishable ones.
4. The tool crib manager records the return: the returned quantity, any broken quantity, and a fine
   calculated from the tool's fine amount for each day late and each broken unit.
5. The worker receives an e-mail: a return confirmation, or a summary of outstanding tools and fines.

## Security

- `POST /auth/login` issues a JWT (valid for 24 hours by default) for valid credentials. Passwords are
  stored as BCrypt hashes.
- `JwtAuthenticationFilter` validates the token on every request and loads the user's roles. Sessions are
  stateless and CSRF protection is disabled, as appropriate for a token-based API.
- Every business endpoint declares its allowed roles with `@PreAuthorize`. Higher roles can perform some
  actions of the roles below them (for example, an owner can manage workers).
- Services also scope data by the caller (a facility manager only sees their own facility's workplaces),
  using JPA Specifications.
- Secrets (database, JWT, SMTP, AWS) come from environment variables; see [configuration](configuration.md).
