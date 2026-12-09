# Configuration

All secrets and environment-specific values are read from environment variables. For local development,
copy `.env.example` to `.env` in the project root; the application loads it at start-up (via
`dotenv-java`) and `.env` is git-ignored.

| Variable | Required | Description |
|---|---|---|
| `DB_URL` | Yes | JDBC URL, e.g. `jdbc:postgresql://localhost:5432/tool_management` |
| `DB_USERNAME` | Yes | Database user |
| `DB_PASSWORD` | Yes | Database password |
| `JWT_SECRET` | Yes | Secret used to sign JWTs. Use a long random value (at least 64 characters for HS512). |
| `MAIL_USERNAME` | Yes | SMTP account used to send e-mails |
| `MAIL_PASSWORD` | Yes | SMTP password (for Gmail, an app password) |
| `AWS_ACCESS_KEY` | Yes | Access key for the S3 bucket |
| `AWS_SECRET_KEY` | Yes | Secret key for the S3 bucket |

Other settings in `src/main/resources/application.properties`:

| Property | Default | Notes |
|---|---|---|
| `jwt.token.validity` | `86400000` | Token lifetime in milliseconds (24 hours) |
| `spring.mail.host` / `port` | `smtp.gmail.com` / `587` | Change for another SMTP provider |
| `aws.region` | `ap-south-1` | Region of the S3 bucket |
| `aws.s3.bucket-name` | `tool-management-system` | Change to your bucket |
| `spring.jpa.hibernate.ddl-auto` | `update` | Creates and updates the schema automatically |

SQL and Spring Security logging are set to `DEBUG`/`TRACE` for development. Lower them before running
anywhere shared, because bind-parameter logging prints request values.
