# API reference

All endpoints except `POST /auth/login` and `GET /auth/role` need an `Authorization: Bearer <token>` header.
Request and response schemas, parameters and examples are in **Swagger UI** at `/swagger-ui.html` when the
application is running. List endpoints accept `page` and `size`, and most accept a `search` term and the
`fields` to search on.

## Authentication and profile (`/auth`)

| Method | Path | Allowed roles |
|---|---|---|
| `POST` | `/auth/login` | Public: returns a JWT |
| `GET` | `/auth/role` | Public |
| `PATCH` | `/auth/upload-profile` | Any signed-in user |
| `GET` | `/auth/hierarchy` | Any signed-in user |

## Owner (`/owner`)

| Method | Path | Allowed roles |
|---|---|---|
| `POST` | `/owner/facility-manager` | Owner |
| `PATCH` | `/owner/facility-manager/{id}` | Owner |
| `DELETE` | `/owner/facility-manager/{id}` | Owner |
| `GET` | `/owner/facility-manager` | Owner |
| `GET` | `/owner/facility-manager/available` | Owner |
| `POST` | `/owner/facility` | Owner |
| `PATCH` | `/owner/facility/{id}` | Owner |
| `DELETE` | `/owner/facility/{id}` | Owner |
| `GET` | `/owner/facility` | Owner |
| `POST` | `/owner/tool` | Owner |
| `GET` | `/owner/tool` | Owner |
| `PATCH` | `/owner/tool/{id}` | Owner |
| `DELETE` | `/owner/tool/{id}` | Owner |
| `GET` | `/owner/top-demanded-tools` | Owner |
| `GET` | `/owner/most-broken-tools` | Owner |
| `GET` | `/owner/top-priced-tools` | Owner |
| `GET` | `/owner/employees` | Owner |
| `GET` | `/owner/facility/{facilityId}/workplaces` | Owner |

## Facility Manager (`/facility-manager`)

| Method | Path | Allowed roles |
|---|---|---|
| `POST` | `/facility-manager/workplace-manager` | Owner, Facility Manager |
| `PATCH` | `/facility-manager/workplace-manager/{id}` | Owner, Facility Manager |
| `DELETE` | `/facility-manager/workplace-manager/{id}` | Owner, Facility Manager |
| `GET` | `/facility-manager/workplace-manager` | Owner, Facility Manager |
| `GET` | `/facility-manager/workplace-manager/available` | Owner, Facility Manager |
| `POST` | `/facility-manager/workplace` | Owner, Facility Manager |
| `PATCH` | `/facility-manager/workplace/{id}` | Owner, Facility Manager |
| `DELETE` | `/facility-manager/workplace/{id}` | Owner, Facility Manager |
| `GET` | `/facility-manager/workplace` | Owner, Facility Manager |
| `GET` | `/facility-manager/tool-cribs` | Owner, Facility Manager |
| `GET` | `/facility-manager/tool-cribs/{toolCribId}/inventory` | Owner, Facility Manager |
| `GET` | `/facility-manager/tool` | Owner, Facility Manager |
| `POST` | `/facility-manager/tools` | Owner, Facility Manager |
| `GET` | `/facility-manager/tool-logs` | Owner, Facility Manager |

## Workplace Manager (`/workplace-manager`)

| Method | Path | Allowed roles |
|---|---|---|
| `POST` | `/workplace-manager/worker` | Owner, Facility Manager, Workplace Manager |
| `PATCH` | `/workplace-manager/worker/{id}` | Owner, Facility Manager, Workplace Manager |
| `DELETE` | `/workplace-manager/worker/{id}` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/worker` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/worker/available` | Owner, Facility Manager, Workplace Manager |
| `POST` | `/workplace-manager/workstation` | Owner, Facility Manager, Workplace Manager |
| `PATCH` | `/workplace-manager/workstation/{id}` | Owner, Facility Manager, Workplace Manager |
| `DELETE` | `/workplace-manager/workstation/{id}` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/workstation` | Owner, Facility Manager, Workplace Manager |
| `POST` | `/workplace-manager/tool-crib-manager` | Owner, Facility Manager, Workplace Manager |
| `PATCH` | `/workplace-manager/tool-crib-manager/{id}` | Owner, Facility Manager, Workplace Manager |
| `DELETE` | `/workplace-manager/tool-crib-manager/{id}` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/tool-crib-manager` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/special-tool-requests` | Owner, Facility Manager, Workplace Manager |
| `PATCH` | `/workplace-manager/tool-request-item/{id}/decision` | Owner, Facility Manager, Workplace Manager |
| `GET` | `/workplace-manager/inventory` | Owner, Facility Manager, Workplace Manager |

## Tool Crib Manager (`/tool-crib-manager`)

| Method | Path | Allowed roles |
|---|---|---|
| `GET` | `/tool-crib-manager/all-requests` | Tool Crib Manager |
| `PATCH` | `/tool-crib-manager/tool-request-item/{Id}/decision` | Tool Crib Manager |
| `PUT` | `/tool-crib-manager/returns` | Tool Crib Manager |
| `GET` | `/tool-crib-manager/inventory` | Tool Crib Manager |
| `GET` | `/tool-crib-manager/unreturned-tools/workers` | Tool Crib Manager |
| `GET` | `/tool-crib-manager/worker/{id}` | Tool Crib Manager |

## Worker (`/worker`)

| Method | Path | Allowed roles |
|---|---|---|
| `GET` | `/worker/inventory` | Owner, Facility Manager, Workplace Manager, Worker |
| `POST` | `/worker/request-tools` | Worker |
| `GET` | `/worker/my-requests` | Worker |
