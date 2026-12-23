# Services

Backend modules for the after-sales showcase. Each owner service keeps its own schema. The gateway has no database. Runtime processes do not auto-migrate or create accounts.

## Modules

| Module | Role |
| --- | --- |
| `trust` | Shared TLS, chain configuration, and dedicated-instance helpers |
| `identity` | Authentication, sessions, capabilities |
| `asset` | Companies, membership, models, devices |
| `ticket` | Tickets, private files, lifecycle actions |
| `gateway` | Public HTTP entry |
| `approval` | Parts and fee approvals |
| `stock` | Warehouses, inbound, execution |
| `finance` | Quotes, money ledger, reviews |
| `notification` | Durable message delivery |
| `ai` | Isolated AI helpers |

## Portable build

Use Java 21 and Maven from `PATH`:

```sh
mvn --batch-mode --no-transfer-progress -f services/pom.xml -DskipTests package
```

Database-backed services expect a dedicated MySQL instance on `127.0.0.1:3307`. Set `IAS_MYSQL_DATADIR` to that instance data directory. JDBC credentials come from the process environment (`SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`) and must not be committed.

Ticket private files use `IAS_TICKET_PRIVATE_ROOT`. If unset, the service uses the ignored local directory `runtime/private-files/ticket`.

Role TLS and peer configuration is loaded from `IAS_CHAIN_CONFIG`, which should point at a private file outside the repository. Optional local launch helpers live in `ops/local` and read `IAS_CHAIN_DIRECTORY`, `IAS_MYSQL_CREDENTIALS_CONFIG`, and related environment variables listed in `.env.example`.

## Tests

Portable unit checks are defined in `.github/workflows/identity-build.yml`. Dedicated MySQL, browser, and multi-process integration suites are excluded from that workflow and require a prepared local environment.
